package org.example.userservice.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from user-service";
    }

    @GetMapping("/profile/{id}")
    public UserProfile getProfile(@PathVariable String id) {
        return new UserProfile(id, "User-" + id, "user-service");
    }

    @PostMapping("/create")
    public UserProfile createUser(@RequestBody CreateUserRequest req) {
        String id = "u-" + System.currentTimeMillis();
        return new UserProfile(id, req.getName(), "user-service");
    }

    // DTO: 用户信息
    public static class UserProfile {
        private String id;
        private String name;
        private String fromService;

        public UserProfile(String id, String name, String fromService) {
            this.id = id;
            this.name = name;
            this.fromService = fromService;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getFromService() {
            return fromService;
        }
    }

    // DTO: 创建用户请求
    public static class CreateUserRequest {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}