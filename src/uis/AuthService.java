package uis;

import java.util.Map;

public class AuthService {
    // Демонстрационные учётные записи
    private static final Map<String, String> PASSWORDS = Map.of("ivanova", "1234");

    public static Teacher login(String login, String password) {
        String expected = PASSWORDS.get(login);
        if (expected == null || !expected.equals(password)) {
            throw new IllegalArgumentException("Неверный логин или пароль");
        }
        return new Teacher("Иванова И.И.");
    }
}
