package com.acme.example;

import java.util.Optional;

public class Java8SpecificCode {

  public static Optional<JavaVersion> getJavaVersion() {
    /*
     * in this example, the interface java.security.acl.Acl was removed in Java 17:
     * the interface and what we do with it does not matter.
     */
    String ver = System.getProperty("java.version", "");
    if (ver.startsWith("1.")) {
      ver = ver.substring(2);
    }
    int index = ver.indexOf('.');
    if (index == -1) return Optional.empty();
    ver = "JAVA_" + ver.substring(0, index);

    try {
      return Optional.of(JavaVersion.valueOf(ver));
    } catch (IllegalArgumentException e) {
      return Optional.empty();
    }
  }

  public enum JavaVersion {
    JAVA_7,
    JAVA_8,
    JAVA_17,
    JAVA_21
  }
}
