<div align="center">

# BA-Portfolio

**Java Object-Oriented Programming (OOP) exercises and foundational banking domain modeling.**

![Java](https://img.shields.io/badge/Java-OOP-ED8B00?logo=openjdk&logoColor=white)
![Status: Learning Archive](https://img.shields.io/badge/Status-Learning%20Archive-555555)

[![Portfolio](https://img.shields.io/badge/Portfolio-naufalzaki.tech-0A66C2)](https://naufalzaki.tech)
[![GitHub](https://img.shields.io/badge/GitHub-@mnaufalzaki-181717?logo=github&logoColor=white)](https://github.com/mnaufalzaki)

</div>

---

## Overview

`BA-Portfolio` is a focused Java learning repository exploring core Object-Oriented Programming (OOP) principles (interfaces, encapsulation, inheritance, and method overriding) applied to a simple banking account simulation.

## Projects

| Folder | Summary | Core Concepts |
|---|---|---|
| **[BankOS](BankOS/)** | Interactive CLI banking simulation with base accounts, minimum-balance deposit accounts, and monthly interest savings accounts. | `interface`, `extends`, `@Override`, `Scanner` CLI loop |

## Repository Structure

```text
BA-Portfolio/
├── BankOS/
│   ├── src/
│   │   ├── Rekening.java         # Account contract interface
│   │   ├── BankAccount.java      # Base account implementation
│   │   ├── DepositAccount.java   # Subclass enforcing Rp 500,000 minimum balance
│   │   ├── SavingAccount.java    # Subclass with 2% monthly interest calculation
│   │   └── Main.java             # Interactive CLI entry point
│   └── README.md                 # Detailed class diagram & usage guide
└── README.md
```

## Quick Start

Requires **JDK 17+** (or any modern Java compiler).

```bash
git clone https://github.com/mnaufalzaki/BA-Portfolio.git
cd BA-Portfolio/BankOS/src
javac *.java
java Main
```

See [BankOS/README.md](BankOS/README.md) for the class diagram, transaction rules, and implementation notes.

## Author

**Muhammad Naufal Zaki** · [naufalzaki.tech](https://naufalzaki.tech) · [@mnaufalzaki](https://github.com/mnaufalzaki)
