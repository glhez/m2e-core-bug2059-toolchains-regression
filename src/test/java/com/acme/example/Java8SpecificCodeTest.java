package com.acme.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class Java8SpecificCodeTest {

  @Test
  void foobar() {
    assertEquals(
        Optional.of(Java8SpecificCode.JavaVersion.JAVA_8), Java8SpecificCode.getJavaVersion());
  }
}
