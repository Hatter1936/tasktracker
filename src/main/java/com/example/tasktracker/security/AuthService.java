package com.example.tasktracker.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;

public class AuthService {

  private static final int TOKEN_BYTES = 24;

  private final SecureRandom secureRandom = new SecureRandom();
  private final String login;
  private final String password;

  public AuthService(String login, String password) {
    this.login = Objects.requireNonNull(login, "login");
    this.password = Objects.requireNonNull(password, "password");
  }

  public static AuthService fromEnvironment() {
    String login = System.getenv("TASKTRACKER_LOGIN");
    String password = System.getenv("TASKTRACKER_PASSWORD");
    if (login == null || password == null) {
      throw new IllegalStateException("Credentials are not configured");
    }
    return new AuthService(login, password);
  }

  public boolean authenticate(String candidateLogin, String candidatePassword) {
    if (candidateLogin == null || candidatePassword == null) {
      return false;
    }
    boolean loginMatches = MessageDigest.isEqual(
        login.getBytes(StandardCharsets.UTF_8),
        candidateLogin.getBytes(StandardCharsets.UTF_8));
    boolean passwordMatches = MessageDigest.isEqual(
        password.getBytes(StandardCharsets.UTF_8),
        candidatePassword.getBytes(StandardCharsets.UTF_8));
    return loginMatches && passwordMatches;
  }

  public String issueToken() {
    byte[] buffer = new byte[TOKEN_BYTES];
    secureRandom.nextBytes(buffer);
    return Base64.getUrlEncoder().withoutPadding().encodeToString(buffer);
  }
}