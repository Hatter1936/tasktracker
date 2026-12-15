package com.example.tasktracker.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты сервиса аутентификации.
 */
class AuthServiceTest {

  private final AuthService authService = new AuthService("admin", "s3cr3t");

  /**
   * Проверяет вход с верными данными.
   */
  @Test
  void shouldAuthenticateWithValidCredentials() {
    assertTrue(authService.authenticate("admin", "s3cr3t"));
  }

  /**
   * Проверяет отказ при неверном пароле.
   */
  @Test
  void shouldRejectWrongPassword() {
    assertFalse(authService.authenticate("admin", "wrong"));
  }

  /**
   * Проверяет уникальность выдаваемых токенов.
   */
  @Test
  void shouldIssueUniqueTokens() {
    assertNotEquals(authService.issueToken(), authService.issueToken());
    assertEquals(32, authService.issueToken().length());
  }
}