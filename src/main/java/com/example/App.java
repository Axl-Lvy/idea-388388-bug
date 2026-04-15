package com.example;

import org.junit.jupiter.api.Assertions;

public class App {

  /** Uses a JUnit type so the module really depends on JUnit at compile time. */
  public void assertGreeting(final String actual) {
    Assertions.assertEquals("hello", actual);
  }

  public String greet() {
    return "hello";
  }
}
