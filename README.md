# Spring Dependency Injection using @Autowired

This project shows how to use **Dependency Injection** in Spring using the `@Autowired` annotation.

## 📁 Project Structure

com.dcl.spring.DI
├── App.java // Main class to run the app
├── AppConfig.java // Configuration class for component scanning
├── Car.java // Car class where Engine is injected
└── Engine.java // Engine class marked as a component

## 💡 What It Shows

- `@Component` is used to mark classes as Spring beans.
- `@Autowired` is used to inject dependencies.
- Three types of injection are shown in `Car.java`:
  - ✅ Field Injection (used)
  - ❌ Setter Injection (commented)
  - ❌ Constructor Injection (commented)

## ⚙️ How It Works

1. Spring starts the application using `AnnotationConfigApplicationContext`.
2. It scans the package and creates objects of `Car` and `Engine`.
3. It injects the `Engine` into the `Car` using field injection.
4. The program prints both objects to the console.

## 🖨️ Sample Output
com.dcl.spring.DI.Car@3d4eac69
com.dcl.spring.DI.Engine@17d99928

(Note: Memory addresses will vary)

## ▶️ How to Run

1. Add Spring Core libraries (e.g., `spring-context`) to your project.
2. Run `App.java` as a Java application.
