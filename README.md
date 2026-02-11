# Java Multithreading Practice

A hands-on repository to practice and understand **Java multithreading and concurrency** concepts through small, focused examples.

---

## 📌 Purpose

This repo is for learning and experimenting with:

- Core multithreading concepts  
- Java concurrency utilities  
- Thread pool usage  
- Asynchronous programming patterns  
- Common pitfalls and best practices  

It is structured as a practice space rather than a production library.

---

## 🧠 Topics Covered

### 1. Thread Basics
- Creating threads (`Thread`, `Runnable`)
- Thread lifecycle
- `sleep()`, `join()`, priorities

### 2. Synchronization
- `synchronized` methods/blocks  
- Intrinsic locks  
- Race conditions  
- Shared resource protection  

### 3. Executor Framework
- `ExecutorService`  
- Fixed vs cached thread pools  
- Task submission  
- Shutdown and lifecycle management  

### 4. Callable & Future
- `Callable` vs `Runnable`  
- `Future` and blocking `get()`  
- Exception handling in async tasks  
- `invokeAll()` usage  

### 5. ThreadPoolExecutor
- Core vs max pool size  
- Queues and backpressure  
- Rejection policies  

### 6. Concurrent Collections
- `ConcurrentHashMap`  
- Copy-on-write collections  
- Fail-fast vs fail-safe  

### 7. CompletableFuture
- Async pipelines  
- Chaining and combining tasks  
- Exception handling  

---

## ▶️ How to Run

### Prerequisites
- Java 8+  
- Any IDE or terminal  

### Compile
```bash
javac ClassName.java
