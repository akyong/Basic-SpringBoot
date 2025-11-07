# 🧩 Spring Boot Injection & Component Scanning Overview

## 1️⃣ Constructor Injection (✅ Recommended)
Constructor Injection is the preferred way to inject dependencies in Spring Boot.  
It ensures **immutability**, **testability**, and makes dependencies **required by default**.

**Example:**
```java
@Service
public class UserService {
    private final EmailService emailService;

    public UserService(EmailService emailService) {
        this.emailService = emailService;
    }
}
```

### **✅Benefits:**
- Dependencies must be provided at object creation.
- Easier to test (use mock injection).
- Encourages clean architecture.

## 2️⃣ Setter Injection (⚙️ Optional / Dynamic)
Setter Injection allows changing or replacing a dependency after object creation.
Useful when the dependency is optional or needs to be changed at runtime.

Example:
```java
@Service
public class NotificationService {
    private EmailService emailService;

    @Autowired(required = false)
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }
}
```

### ✅ Use Case:
- Optional dependencies.
- Dynamic swapping (e.g., different microservice clients).
---

## 3️⃣ @Autowired Annotation

@Autowired tells Spring to inject a bean (managed object) automatically.
It can be used in constructor, setter, or field injection.

Example:
```java
@Autowired
private UserRepository userRepository;
```

### 🔹 Default behavior:
- required = true → Spring will throw an error if the bean is missing.
- You can make it optional using @Autowired(required = false).

---

## 4️⃣ Spring Boot Component Scanning

Spring Boot automatically scans and registers beans (classes annotated with @Component, @Service, @Repository, @Controller, @RestController)
inside the package where your main application class is located — and its subpackages.
Example:
```java
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

If your beans are outside the main package, use:
```java
@SpringBootApplication(scanBasePackages = {"com.example.demo", "com.other.package"})
```
---

## 🧠 Summary
| Injection Type        | Use Case                             | Can Change Runtime | Recommended  |
| --------------------- | ------------------------------------ | ------------------ | ------------ |
| Constructor Injection | Required dependencies                | ❌ No               | ✅ Yes        |
| Setter Injection      | Optional or replaceable dependencies | ✅ Yes              | ⚙️ Sometimes |
| Field Injection       | Quick and simple (less flexible)     | ⚠️ Not recommended | ❌ No         |


📘 Notes:
- Always prefer Constructor Injection for required dependencies.
- Use Setter Injection when flexibility or runtime replacement is needed.
- Ensure your components are within the Spring scan package to be detected automatically.