package com.badminton.service.user.util;

import at.favre.lib.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码工具类
 * 提供密码加密和验证功能
 */
public class PasswordUtil {

    /**
     * BCrypt 加密器实例
     */
    private static final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();

    /**
     * 使用 BCrypt 加密密码
     *
     * @param password 原始密码
     * @return 加密后的密码
     */
    public static String encode(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("密码不能为空");
        }
        return bCryptPasswordEncoder.encode(password);
    }

    /**
     * 验证密码是否正确
     *
     * @param rawPassword     原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        if (rawPassword == null || encodedPassword == null) {
            return false;
        }
        return bCryptPasswordEncoder.matches(rawPassword, encodedPassword);
    }

    /**
     * 使用 Favre BCrypt 库加密密码（备选方案）
     *
     * @param password 原始密码
     * @return 加密后的密码
     */
    public static String encodeWithFavreBCrypt(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("密码不能为空");
        }
        return BCrypt.withDefaults().hashToString(12, password.toCharArray());
    }

    /**
     * 使用 Favre BCrypt 验证密码（备选方案）
     *
     * @param rawPassword     原始密码
     * @param encodedPassword 加密后的密码
     * @return 是否匹配
     */
    public static boolean matchesWithFavreBCrypt(String rawPassword, String encodedPassword) {
        if (rawPassword == null || encodedPassword == null) {
            return false;
        }
        BCrypt.Result result = BCrypt.verifyer().verify(rawPassword.toCharArray(), encodedPassword);
        return result.verified;
    }

    /**
     * 检查密码强度
     *
     * @param password 密码
     * @return 密码强度评分 (0-4)
     */
    public static int checkPasswordStrength(String password) {
        if (password == null || password.length() < 6) {
            return 0; // 弱密码
        }

        int strength = 0;
        
        // 长度检查
        if (password.length() >= 8) strength++;
        if (password.length() >= 12) strength++;
        
        // 字符类型检查
        if (password.matches(".*[a-z].*")) strength++; // 小写字母
        if (password.matches(".*[A-Z].*")) strength++; // 大写字母
        if (password.matches(".*\\d.*")) strength++;   // 数字
        if (password.matches(".*[^a-zA-Z0-9].*")) strength++; // 特殊字符
        
        return Math.min(strength, 4); // 最大为4
    }

    /**
     * 生成随机密码
     *
     * @param length 密码长度
     * @return 随机密码
     */
    public static String generateRandomPassword(int length) {
        if (length < 6) {
            length = 8; // 默认长度
        }
        
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*";
        StringBuilder password = new StringBuilder();
        
        // 确保包含各种字符类型
        password.append(chars.charAt((int) (Math.random() * 26))); // 大写字母
        password.append(chars.charAt(26 + (int) (Math.random() * 26))); // 小写字母
        password.append(chars.charAt(52 + (int) (Math.random() * 10))); // 数字
        password.append(chars.charAt(62 + (int) (Math.random() * 8))); // 特殊字符
        
        // 填充剩余长度
        for (int i = 4; i < length; i++) {
            password.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        
        // 打乱顺序
        return password.toString();
    }
}