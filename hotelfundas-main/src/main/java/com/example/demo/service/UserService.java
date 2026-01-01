package com.example.demo.service;

import com.example.demo.entity.common.User;
import com.example.demo.entity.common.UserRole;
import com.example.demo.entity.common.UserStatus;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Lazy
    @Autowired
    private UserService self; // proxy

    private static final int PAGE_SIZE = 10;

    // ----------------------------
    // Page 1 → Caffeine Cache
    // ----------------------------
    @Cacheable(
            value = "page1Cache",
            key = "'page1'",
            cacheManager = "caffeineCacheManager"
    )
    public Page<User> getPage1() {
        System.out.println("Fetching Page 1 from DATABASE...");
        Pageable pageable = PageRequest.of(0, PAGE_SIZE);
        return userRepository.findAll(pageable);
    }

    // ----------------------------
    // Page 2 & 3 → Redis Cache
    // Cache ONLY List<User>
    // ----------------------------
    @Cacheable(
            value = "page2Cache",
            key = "#page",
            cacheManager = "redisCacheManager"
    )
    public List<User> getPage2Or3FromCache(int page) {
        System.out.println("Fetching Page " + page + " from DATABASE...");
        Pageable pageable = PageRequest.of(page - 1, PAGE_SIZE);
        return userRepository.findAll(pageable).getContent();
    }

    // ----------------------------
    // No Cache (Page >= 4)
    // ----------------------------
    public Page<User> getPageFromDB(int page) {
        System.out.println("Fetching Page " + page + " from DATABASE (no cache)...");
        Pageable pageable = PageRequest.of(page - 1, PAGE_SIZE);
        return userRepository.findAll(pageable);
    }

    // ----------------------------
    // Request Router
    // ----------------------------
    public Page<User> getUsers(int page) {

        if (page == 1) {
            return self.getPage1(); // Caffeine
        }

        if (page == 2 || page == 3) {
            List<User> users = self.getPage2Or3FromCache(page);
            Pageable pageable = PageRequest.of(page - 1, PAGE_SIZE);
            return new PageImpl<>(users, pageable, users.size());
        }

        return getPageFromDB(page); // No cache
    }

    // ----------------------------
    // Dummy Data
    // ----------------------------
    public void create100Users() {
        for (int i = 1; i <= 100; i++) {
            User user = new User();
            user.setName("User " + i);
            user.setEmail("user" + i + "@example.com");
            user.setPassword("password123");
            user.setPhone("+91" + (9000000000L + i));
            user.setRole(UserRole.ADMIN);
            user.setStatus(UserStatus.ACTIVE);
            userRepository.save(user);
        }
        System.out.println("✅ 100 users created successfully!");
    }
}
