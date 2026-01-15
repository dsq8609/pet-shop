package com.example.jpetstore.service;

import com.example.jpetstore.dao.AccountDao;
import com.example.jpetstore.entity.Account;
import com.example.jpetstore.util.PasswordUtil;

public class AccountService {
    private final AccountDao accountDao = new AccountDao();

    public Account authenticate(String username, String passwordPlain) {
        Account a = accountDao.findByUsername(username);
        if (a == null) {
            return null;
        }
        String hash = PasswordUtil.sha256Hex(passwordPlain);
        if (!hash.equalsIgnoreCase(a.getPasswordHash())) {
            return null;
        }
        return a;
    }

    public void register(Account a, String passwordPlain) {
        if (a.getUsername() == null || a.getUsername().isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (passwordPlain == null || passwordPlain.isBlank()) {
            throw new IllegalArgumentException("密码不能为空");
        }
        if (accountDao.findByUsername(a.getUsername()) != null) {
            throw new IllegalStateException("用户名已存在");
        }
        a.setPasswordHash(PasswordUtil.sha256Hex(passwordPlain));
        accountDao.insert(a);
    }

    public void updateProfile(Account a) {
        accountDao.update(a);
    }

    public Account getByUsername(String username) {
        return accountDao.findByUsername(username);
    }

    public boolean usernameExists(String username) {
        return usernameExists(username, null);
    }

    public boolean usernameExists(String username, String excludeUsername) {
        if (username == null) {
            return false;
        }
        Account existing = accountDao.findByUsername(username);
        if (existing == null) {
            return false;
        }
        if (excludeUsername != null && excludeUsername.equalsIgnoreCase(existing.getUsername())) {
            return false;
        }
        return true;
    }

    public void changeUsername(String currentUsername, String newUsername) {
        if (newUsername == null || newUsername.isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (usernameExists(newUsername, currentUsername)) {
            throw new IllegalStateException("用户名已存在");
        }
        accountDao.updateUsername(currentUsername, newUsername);
    }
}
