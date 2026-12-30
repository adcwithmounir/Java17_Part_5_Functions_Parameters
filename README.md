<div align="center">

# ☕ Java SE 17 — Part 5: Functions & Parameters

### Master method declarations, local and instance variables, varargs & access modifiers and prepare for the OCP 1Z0-829 certification

**Source code for the video course by _ADC with Mounir_**

[![Java](https://img.shields.io/badge/Java-SE%2017-58A6FF?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![YouTube](https://img.shields.io/badge/Watch%20on-YouTube-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://tinyurl.com/java17fundamental)

</div>

---

## 📖 About this repository

This repository contains **all the code examples** shown in **Part 5 — Functions & Parameters** of the *Java SE 17 Full Course* on the **ADC with Mounir** YouTube channel.

Every folder matches one video. Open the folder, follow along with the video, run the code, break it, fix it — that is the fastest way to really learn Java.

All examples are built around the same **streaming-platform project** as the rest of the course (`Content`, `Movie`, `Series`, `Episode`, `User`, `Subscription`, `ContentType`…), so every method has a real job: starting playback, tracking a viewing session, queuing a binge night, or deciding who can see a subscription's details.

---

## 🎯 Who is this for?

| | Profile | How to use this repo |
|---|---|---|
| 🟢 | **Learners who finished Parts 1 to 4** — comfortable with variables, operators, control flow, Strings and arrays | Follow the folders in order, one video at a time |
| 🔵 | **Developers coming from JavaScript, Python, C# or Kotlin** | Jump to the topics you need — Java's method signatures, `final` and effectively final variables, varargs and package access have their own rules |
| 🟠 | **OCP 1Z0-829 candidates** | Focus on the 🎓 exam traps and practice questions in each video — declaration order, return paths, `final` rules, varargs calls and `protected` access are heavily tested |

---

## 🗂️ Course content

| # | Folder | Video topic | What you'll learn | Status |
|:-:|---|---|---|:-:|
| 1 | `Part_5_1_Functions_Parameters` | **Building a Java method piece by piece** | The parts of a method declaration and their order, the four access levels, optional specifiers (`static`, `final`…), when `return` is required, legal method names, parameter list, `throws` clause and body, the method signature | ✅ |
| 2 | `Part_5_2_Functions_Parameters` | **Variables inside methods and inside objects** | Local vs instance variables and how long they live, `final` locals (assigned once on every path), `final` locks the reference not the object, effectively final, instance variable modifiers (`volatile`, `transient`), where a `final` field gets its value | ✅ |
| 3 | `Part_5_3_Functions_Parameters` | **Passing any number of values with varargs** | Declaring `...`, only one varargs parameter and always last, calling with an array, a list of values or nothing (empty array, never `null`), reading it with `length` and loops, regular parameters filled first, passing `null` | ✅ |
| 4 | `Part_5_4_Functions_Parameters` | **Locking and sharing your class members** | `private`, package access, `protected` and `public`, why the reference type decides whether a `protected` call compiles, when a class must be `public`, reading the access table | ✅ |
| 5 | `Part_5_5_Functions_Parameters` | **Sharing one value across every object** | `static` fields and methods, the class name and the `null` reference trap, why static code needs a reference to use an instance member, constants with `static final`, static initializers, `import static` | ✅ |
| 6 | `Part_5_6_Functions_Parameters` | **What your method really receives** | Pass by value: copies of values and copies of references, assigning a parameter vs changing the object, why a swap method swaps nothing, returned values kept or ignored, autoboxing and unboxing, the `null` trap, widen or box but never both | ✅ |
| 7 | `Part_5_7_Functions_Parameters` | **One name, several methods** | Overloading: same name, different parameter types, number or order, why a return type or `static` is not enough, the most specific object type, wider before boxed, arrays vs varargs, the four levels Java follows | ✅ |
| 8 | NO LABS (see the video) | **Chapter Review & Practice Questions** | Summary, exam essentials and OCP-style practice questions | ✅ |

> ✅ Available · 🔜 Coming soon — the repo is updated as new videos are released.

---

## 🎓 OCP 1Z0-829 objectives covered

- **Utilizing Java Object-Oriented Approach**
  - Create classes and records, and define and use instance and static fields and methods, constructors, and instance and static initializers
  - Implement overloading, including var-arg methods

---

## 🛠️ Prerequisites

- **JDK 17** installed ([Eclipse Temurin](https://adoptium.net/) or [Oracle JDK](https://www.oracle.com/java/technologies/downloads/#java17))
- A code editor — the course uses **VS Code** with the *Extension Pack for Java*, but any IDE works (IntelliJ IDEA, Eclipse…)
- The **basics of Java syntax**: variables and primitive types (covered in [Part 1](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax)), operators (covered in [Part 2](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations)), control flow (covered in [Part 3](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals)) and Strings and arrays (covered in [Part 4](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries))

Check your installation:

```bash
javac -version   # should print 17.x
java  -version   # should print 17.x
```

---

## 🚀 Getting started

```bash
# 1. Clone the repository
git clone https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters.git
cd Java17_Part_5_Functions_Parameters

# 2. Open the folder of the video you are watching
cd Part_5_1_Functions_Parameters
```

Each folder is independent. You can open it directly in VS Code, or compile and run from the terminal:

```bash
# Compile all the classes of the folder
javac *.java

# Run the class that has the main method (no .class extension!)
java PlaybackService
```

---

## 📺 Watch the course

| Resource | Link |
|---|---|
| 📃 Part 5 playlist | [Java SE 17 (Part 5) Functions & Parameters](https://www.youtube.com/playlist?list=PLDlFhuYE66s0) |
| 📃 Part 1 playlist (start here if you're new) | [tinyurl.com/java17fundamental](https://tinyurl.com/java17fundamental) |
| 📃 All the course playlists | [youtube.com/@ADCWithMounir/playlists](https://www.youtube.com/@ADCWithMounir/playlists) |
| 💻 Source code (this repo) | [github.com/adcwithmounir/Java17_Part_5_Functions_Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) |

---

## 🧭 Course roadmap

This repository is **Part 5** of a complete Java SE 17 course. Each part has its own repository.

| Part | Topic | Status |
|:-:|---|:-:|
| 1 | [Java Fundamentals / Core Syntax](https://github.com/adcwithmounir/Java17_Part_1_Fundamentals_Core_Syntax) | ✅ |
| 2 | [Expressions & Computations](https://github.com/adcwithmounir/Java17_Part_2_Expressions_Computations) | ✅ |
| 3 | [Control Flow & Conditionals](https://github.com/adcwithmounir/Java17_Part_3_Control_Flow_Conditionals) | ✅ |
| 4 | [Essential Java Libraries](https://github.com/adcwithmounir/Java17_Part_4_Essential_Java_Libraries) | ✅ |
| 5 | [Functions & Parameters](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters) | ✅ |
| 6 | [Object-Oriented Basics](https://github.com/adcwithmounir/Java17_Part_6_Object_Oriented_Basics) | ✅ |
| 7 | [Interfaces & Abstract Types](https://github.com/adcwithmounir/Java17_Part_7_Interfaces_Abstract_Types) | ✅ |
| 8 | [Functional Programming](https://github.com/adcwithmounir/Java17_Part_8_Functional_Programming) | ✅ |
| 9 | [Data Structures & Type Safety](https://github.com/adcwithmounir/Java17_Part_9_Data_Structures_Type_Safety) | ✅ |
| 10 | [Data Processing Pipelines](https://github.com/adcwithmounir/Java17_Part_10_Data_Processing_Pipelines) | ✅ |
| 11 | [Error Handling & i18n](https://github.com/adcwithmounir/Java17_Part_11_Error_Handling_I18n) | ✅ |
| 12 | [Java Module System (JPMS)](https://github.com/adcwithmounir/Java17_Part_12_Java_Module_System) | ✅ |
| 13 | [Multithreading & Parallelism](https://github.com/adcwithmounir/Java17_Part_13_Multithreading_Parallelism) | ✅ |
| 14 | [File & Stream Operations](https://github.com/adcwithmounir/Java17_Part_14_File_Stream_Operations) | ✅ |
| 15 | [Database Connectivity](https://github.com/adcwithmounir/Java17_Part_15_Database_Connectivity) | ✅ |

> ✅ Available · 🚧 In progress · 🔜 Coming soon

---

## 📚 Recommended reading

This course is inspired by, and complements, the official study guide:

> **OCP Oracle Certified Professional Java SE 17 Developer Study Guide: Exam 1Z0-829**
> Scott Selikoff & Jeanne Boyarsky — Sybex

The course does not replace the book. All code, explanations and practice questions in this repository are original.

---

## 🤝 Contributing

Found a typo, a bug, or have an idea for a better example?
Feel free to [open an issue](https://github.com/adcwithmounir/Java17_Part_5_Functions_Parameters/issues) or submit a pull request. Questions about the videos are welcome in the YouTube comments too.

---

## 📄 License

This project is licensed under the [MIT License](./LICENSE) — use the code freely to learn and practice.

---

<div align="center">

**⭐ If this repository helps you learn Java, give it a star — it helps other learners find it!**

Made with ☕ by **ADC with Mounir**

</div>
