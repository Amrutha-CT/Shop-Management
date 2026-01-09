package com.iron.service;

public interface UserService {
    boolean updatePassword(String username, String oldPassword, String newPassword);
}