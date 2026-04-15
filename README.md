# IDEA-388388 Reproduction

Reproduces https://youtrack.jetbrains.com/issue/IDEA-388388 — JUnit 5 tests fail
to launch inside IntelliJ when the module uses JPMS (`module-info.java`).

## Setup

- JDK 21
- JUnit 5.12.2 (api + params compile-scope, engine test-scope)
- Single Maven module with `src/main/java/module-info.java` that `requires org.junit.jupiter.params`
- Surefire configured with `<useModulePath>false</useModulePath>` so Maven runs on classpath
- Plain + parameterized JUnit 5 tests in `src/test/java`

## Reproduce

1. Open the project in a failing IntelliJ build:
   - IntelliJ IDEA 2026.1 (Ultimate)
   - IntelliJ IDEA 2024.3.4 (Ultimate, Windows)
   - IntelliJ IDEA 2025.3.4 (Community, Windows)
2. Right-click `AppTest` → Run.
3. Observe the failure:

```
Exception in thread "main" java.lang.IllegalAccessError: class
org.junit.platform.engine.UniqueId (in unnamed module @0x...) cannot access
class org.junit.platform.commons.util.Preconditions (in module
org.junit.platform.commons) because module org.junit.platform.commons does not
export org.junit.platform.commons.util to unnamed module @0x...
    at org.junit.platform.engine.UniqueId.forEngine(UniqueId.java:68)
    at com.intellij.junit5.JUnit5IdeaTestRunner.<clinit>(JUnit5IdeaTestRunner.java:72)
    ...
```

## Passing environments

- IntelliJ IDEA 2025.1.7 (Ultimate, Linux)
- IntelliJ IDEA 2025.2.6.1 (Ultimate, Linux)
- `mvn test` on the command line (`useModulePath=false` puts everything on classpath)
