package com.janitri.automation;

import org.testng.annotations.DataProvider;

public class TestDataProvider {
    
    @DataProvider(name = "invalidCredentials")
    public static Object[][] getInvalidCredentials() {
        return new Object[][] {
            {"", ""}, // Empty fields
            {"invalid_user", ""}, // Only user ID
            {"", "invalid_password"}, // Only password
            {"invalid_user_123", "invalid_password_123"}, // Both invalid
            {"test@test.com", "short"}, // Invalid format
            {"very_long_username_that_exceeds_normal_length_limits", "password"}, // Long username
            {"user", "very_long_password_that_exceeds_normal_length_limits"} // Long password
        };
    }
    
    @DataProvider(name = "validFormatCredentials")
    public static Object[][] getValidFormatCredentials() {
        return new Object[][] {
            {"testuser", "TestPassword123"}, // Alphanumeric
            {"user@domain.com", "Password123!"}, // Email format with special chars
            {"user_name", "Pass_123"}, // Underscores
            {"user-name", "Pass-123"}, // Hyphens
            {"user123", "Password"}, // Numbers in username
            {"USER", "password"}, // Different cases
            {"123user", "pass123"} // Numbers at start
        };
    }
    
    @DataProvider(name = "edgeCaseCredentials")
    public static Object[][] getEdgeCaseCredentials() {
        return new Object[][] {
            {"a", "b"}, // Single characters
            {"a".repeat(100), "b".repeat(100)}, // Very long strings
            {"   user   ", "   pass   "}, // Leading/trailing spaces
            {"user\npass", "password"}, // Newline characters
            {"user\tpass", "password"}, // Tab characters
            {"user\rpass", "password"}, // Carriage return
            {"", "password"}, // Empty username
            {"username", ""} // Empty password
        };
    }
    
    @DataProvider(name = "specialCharacters")
    public static Object[][] getSpecialCharacters() {
        return new Object[][] {
            {"user!@#$%", "pass!@#$%"}, // Special characters
            {"user&*()", "pass&*()"}, // More special characters
            {"user[]{}", "pass[]{}"}, // Brackets
            {"user<>?", "pass<>?"}, // Angle brackets and question mark
            {"user|\\", "pass|\\"}, // Pipe and backslash
            {"user;:", "pass;:"}, // Semicolon and colon
            {"user'\"", "pass'\""}, // Quotes
            {"user`~", "pass`~"} // Backtick and tilde
        };
    }
    
    @DataProvider(name = "unicodeCredentials")
    public static Object[][] getUnicodeCredentials() {
        return new Object[][] {
            {"usér", "päss"}, // Accented characters
            {"用户", "密码"}, // Chinese characters
            {"ユーザー", "パスワード"}, // Japanese characters
            {"사용자", "비밀번호"}, // Korean characters
            {"пользователь", "пароль"}, // Cyrillic characters
            {"مستخدم", "كلمة المرور"}, // Arabic characters
            {"उपयोगकर्ता", "पासवर्ड"}, // Devanagari characters
            {"😀user", "😀pass"} // Emoji characters
        };
    }
    
    /**
     * Get random test data for dynamic testing
     */
    public static String getRandomUserId() {
        return "test_user_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }
    
    public static String getRandomPassword() {
        return "test_pass_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }
    
    /**
     * Get test data for specific test scenarios
     */
    public static Object[][] getTestDataForScenario(String scenario) {
        switch (scenario.toLowerCase()) {
            case "empty_fields":
                return new Object[][] {{"", ""}};
            case "invalid_format":
                return new Object[][] {{"invalid@user", "short"}};
            case "long_inputs":
                return new Object[][] {{"a".repeat(200), "b".repeat(200)}};
            case "special_chars":
                return new Object[][] {{"user!@#", "pass!@#"}};
            default:
                return new Object[][] {{"default_user", "default_pass"}};
        }
    }
}
