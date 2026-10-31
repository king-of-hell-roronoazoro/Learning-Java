# ☕ Learning Java

Welcome to my Java learning journey! This repository contains my solution attempts, practice problems, object-oriented programming (OOP) concepts, and mini-projects as I build my foundation in Java development.

<div align="center">

<img src="https://readme-typing-svg.demolab.com?font=JetBrains+Mono&weight=700&size=27&duration=3000&pause=1000&color=B072FF&center=true&vCenter=true&width=750&lines=Welcome+to+Learning+Java;Object-Oriented+Programming;Understanding+How+Java+Works;One+Concept+At+A+Time;Building+Strong+CS+Foundations" alt="Animated Java typing banner" />

<br/>

**A journey through Java, from fundamentals to deeper computer science concepts.**

*Write code. Understand the logic. Explore the JVM. Repeat.*

<br/>

<img src="https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
<img src="https://img.shields.io/badge/Focus-Core%20Java-B072FF?style=for-the-badge" />
<img src="https://img.shields.io/badge/Approach-Learning%20by%20Doing-00C853?style=for-the-badge" />
<img src="https://img.shields.io/badge/Status-Ongoing-007ACC?style=for-the-badge" />

<br/><br/>

[📂 Explore Repository](https://github.com/king-of-hell-roronoazoro/Learning-Java) • [🐛 Issues](https://github.com/king-of-hell-roronoazoro/Learning-Java/issues)

<br/>

<img src="https://skillicons.dev/icons?i=java,vscode,git,github" alt="Technology stack" />

</div>

---

## 🧬 01. About This Repository

Welcome to **Learning-Java**, my personal programming laboratory for understanding Java and developing strong software engineering fundamentals.

This repository documents my journey through Java programming, with a focus on understanding concepts through practical implementation rather than simply memorizing syntax.

Java is more than a programming language. Its ecosystem introduces some fascinating computer science concepts:

- Object-Oriented Programming and abstraction.
- Memory management and garbage collection.
- The Java Virtual Machine (JVM).
- Data structures and algorithms.
- Concurrency and multithreading.
- Platform-independent execution.

This repository is where I explore these concepts, experiment with implementations, and gradually develop my programming skills.

> **The goal isn't just to learn Java. It's to understand the engineering principles behind it.**

## 🎯 02. What Am I Trying to Achieve?

| Objective | What it means |
|---|---|
| Strong fundamentals | Understand Java syntax and programming logic |
| OOP mastery | Learn how to design and structure software |
| Problem solving | Develop logical thinking through implementation |
| Memory understanding | Explore references, objects and memory management |
| System understanding | Understand the JVM and Java execution model |
| Software engineering | Develop readable, maintainable programs |

## 🗺️ 03. Java Learning Roadmap

The following is the broader learning roadmap guiding this repository. It is not a claim that every topic is already implemented.

### 🟢 Phase I — Java Fundamentals

- Introduction to Java
- JDK, JRE and JVM
- Variables and Data Types
- Primitive and Reference Types
- Type Casting
- Operators and Expressions
- User Input and Output
- Conditional Statements
- Loops and Iteration
- Arrays and Strings

### 🔵 Phase II — Programming Foundations

- Methods and Parameters
- Method Overloading
- Recursion
- Scope and Lifetime
- Memory References
- Multidimensional Arrays
- String Manipulation
- Wrapper Classes
- Basic Problem Solving

### 🟣 Phase III — Object-Oriented Programming

- Classes and Objects
- Constructors
- The `this` Keyword
- Encapsulation
- Inheritance
- Method Overriding
- Polymorphism
- Abstraction
- Abstract Classes
- Interfaces
- Composition
- Access Modifiers
- Static Members
- The `super` Keyword

### 🟠 Phase IV — Intermediate Java

- Exception Handling
- Custom Exceptions
- Packages and Imports
- Enums
- Generics
- Collections Framework
- ArrayList
- LinkedList
- HashMap
- HashSet
- Iterators
- Comparable and Comparator
- Inner Classes

### 🔴 Phase V — Advanced Java Concepts

- File Handling
- Java I/O
- Serialization
- Lambda Expressions
- Functional Interfaces
- Stream API
- Optional
- Multithreading
- Thread Synchronization
- Concurrency
- Executor Framework
- JVM Internals
- Garbage Collection

### ⚫ Phase VI — Computer Science Applications

- Data Structures and Algorithms
- Searching and Sorting
- Linked Lists
- Stacks and Queues
- Trees and Graphs
- Hashing
- Recursion and Backtracking
- Dynamic Programming
- Time and Space Complexity
- Object-Oriented Design

---

## ⚙️ 04. Under the Hood — How Java Works

One of Java's most interesting characteristics is its execution model.

Unlike languages that typically compile directly into platform-specific machine code, Java traditionally compiles source code into JVM bytecode.

<div align="center">

### The Java Execution Pipeline

</div>

```text
       JAVA SOURCE CODE
           Main.java
               |
               v
       JAVA COMPILER
           javac
               |
               v
        BYTECODE FILE
           Main.class
               |
               v
       JAVA VIRTUAL MACHINE
             JVM
               |
          +----+----+
          |         |
          v         v
      Interpreter  JIT Compiler
          |         |
          +----+----+
               |
               v
        MACHINE EXECUTION
```

### Understanding the Three Components

| Component | Responsibility |
|---|---|
| JDK | Development tools, including the Java compiler |
| JRE | Runtime environment and supporting libraries |
| JVM | Executes bytecode and manages runtime operations |

**Why does this matter?**

Java bytecode can run on different operating systems, provided a compatible JVM is available.

This is the foundation of Java's famous philosophy:

**Write Once, Run Anywhere.**

---

## 💻 05. Getting Started

### Prerequisites

You'll need:

- Java Development Kit (JDK)
- A code editor or IDE
- A terminal
- Basic familiarity with navigating directories

Verify your Java installation:

```bash
java -version
javac -version
```

### Clone this repository

```bash
git clone https://github.com/king-of-hell-roronoazoro/Learning-Java.git
```

Navigate into the repository:

```bash
cd Learning-Java
```

### Compile a Java program

For a standalone source file without a package declaration:

```bash
javac Main.java
```

### Run the compiled program

```bash
java Main
```

### The Complete Workflow

```text
     WRITE CODE
         |
         v
     SAVE .java
         |
         v
       COMPILE
        javac
         |
         v
      EXECUTE
        java
         |
         v
     SEE RESULTS
         |
         v
  EXPERIMENT & IMPROVE
```

---

## 🧪 06. Understanding Through Code

A few examples of the concepts explored along the Java learning journey.

### Variables and Data Types

```java
public class Main {
    public static void main(String[] args) {

        int age = 19;
        double cgpa = 9.0;
        boolean learning = true;
        String language = "Java";

        System.out.println(language);
        System.out.println(age);
        System.out.println(cgpa);
        System.out.println(learning);
    }
}
```

### Methods

```java
public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int result = add(10, 20);

        System.out.println(result);
    }
}
```

### Object-Oriented Programming

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void introduce() {
        System.out.println(
            "I am " + name + ", aged " + age
        );
    }
}

public class Main {

    public static void main(String[] args) {

        Student student =
            new Student("Alex", 19);

        student.introduce();
    }
}
```

These are illustrative examples, not a representation of the exact source files in the repository.

---

## 🧠 07. Learning Philosophy

### Understand the WHY

Memorizing syntax might help write a program, but understanding the underlying mechanism helps solve unfamiliar problems.

### Experiment

Change variables, modify conditions, test edge cases, and observe how the program behaves.

### Learn From Errors

Compiler errors and runtime exceptions are part of the learning process. Understanding them is more valuable than blindly copying fixes.

### Build Foundations Before Frameworks

Strong Java fundamentals make it easier to explore backend development, Android development, distributed systems, and other areas of software engineering.

---

## 📊 08. Repository Statistics

<div align="center">

<img src="https://github-readme-stats.vercel.app/api/pin/?username=king-of-hell-roronoazoro&repo=Learning-Java&theme=tokyonight&hide_border=true" alt="Learning Java repository card" />

<br/><br/>

<img src="https://github-readme-stats.vercel.app/api/top-langs/?username=king-of-hell-roronoazoro&layout=compact&theme=tokyonight&hide_border=true" alt="GitHub language statistics" />

</div>

---

## 🔭 09. Future Direction

As this repository evolves, the focus will gradually expand beyond basic Java syntax.

Some directions worth exploring:

- Writing more structured and reusable programs.
- Implementing common data structures from scratch.
- Understanding object references and memory management.
- Exploring Java's concurrency model.
- Developing small practical applications.
- Connecting Java fundamentals with real-world software engineering.

The emphasis will remain on understanding concepts before moving to more complex implementations.

---

## 🤝 10. Feedback & Collaboration

This repository primarily documents an individual learning journey.

Constructive feedback, corrections, and suggestions are always appreciated.

Found a mistake or have a better implementation?

Feel free to open an issue.

---

## 👨‍💻 11. About the Author

<div align="center">

### Karthikeya

**Computer Science Student | Aspiring Software Engineer**

Interested in programming, computer systems, software engineering and understanding how technology works beneath the surface.

<br/>

<a href="https://github.com/king-of-hell-roronoazoro">
<img src="https://img.shields.io/badge/GitHub-Explore%20My%20Work-181717?style=for-the-badge&logo=github" />
</a>

</div>

---

<div align="center">

### ☕ One line at a time. One concept at a time.

**The journey of a developer never really ends.**

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:6A11CB,100:2575FC&height=130&section=footer" width="100%" />

</div>
