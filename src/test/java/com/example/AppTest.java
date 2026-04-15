package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

public class AppTest {

  @Test
  public void testGreet() {
    assertEquals("hello", new App().greet());
  }

  @ParameterizedTest
  @MethodSource("greetings")
  public void testAssertGreeting(final String value) {
    new App().assertGreeting(value);
  }

  private static Stream<String> greetings() {
    return Stream.of("hello");
  }
}
