package com.example.music.controller;

import com.example.music.dto.UserProfileRequest;
import com.example.music.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Update user profile
    @PutMapping("/profile")
    public ResponseEntity<String> updateProfile(@RequestBody UserProfileRequest request) {
        userService.updateProfile(request);
        return ResponseEntity.ok("Profile updated successfully");
    }

    // Change password
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestParam String oldPassword,
                                                 @RequestParam String newPassword) {
        userService.changePassword(oldPassword, newPassword);
        return ResponseEntity.ok("Password changed successfully");
    }

    // Change user role
    @PutMapping("/change-role")
    public ResponseEntity<String> changeRole(@RequestParam String newRole) {
        userService.changeRole(newRole);
        return ResponseEntity.ok("Role changed successfully");
    }

    // Delete a user by username
    @DeleteMapping("/{username}")
    public ResponseEntity<String> deleteUser(@PathVariable String username) {
        userService.deleteUser(username);
        return ResponseEntity.ok("User deleted successfully");
    }
}
