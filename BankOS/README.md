<div align="center">

# BankOS

**Console-based Java OOP simulation of retail banking accounts: deposits, withdrawals, minimum balance guards, and interest calculation.**

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Paradigm: OOP](https://img.shields.io/badge/Paradigm-OOP-2E7D32)

</div>

---

## Overview

`BankOS` is a lightweight Java console application built to practice Object-Oriented Programming fundamentals in a banking domain. It separates the transaction contract (`Rekening`), base account behavior (`BankAccount`), and specialized account types (`DepositAccount` and `SavingAccount`) behind an interactive command-line menu.

## Class Architecture

```mermaid
classDiagram
    class Rekening {
        <<interface>>
        +setorTunai(long nominal) void
        +tarikTunai(long nominal) void
        +cekSaldo() void
    }

    class BankAccount {
        #String nama
        #String nomorRekening
        #long saldo
        +BankAccount(String nama, String nomorRekening, long saldo)
        +setorTunai(long nominal) void
        +tarikTunai(long nominal) void
        +cekSaldo() void
        +getNama() String
        +getNomorRekening() String
        +getSaldo() long
        +toString() String
    }

    class DepositAccount {
        -long minimumSaldo = 500000
        +DepositAccount(String nama, String nomorRekening, long saldo)
        +tarikTunai(long nominal) void
    }

    class SavingAccount {
        -double bungaBulanan = 0.02
        -double saldoBunga
        +SavingAccount(String nama, String nomorRekening, long saldo)
        +hitungBunga() void
    }

    Rekening <|.. BankAccount : implements
    BankAccount <|-- DepositAccount : extends
    BankAccount <|-- SavingAccount : extends
```

## Components & Business Rules

| File | Role | Key Behavior |
|---|---|---|
| `Rekening.java` | Interface | Defines the standard account operations: `setorTunai`, `tarikTunai`, and `cekSaldo`. |
| `BankAccount.java` | Base class | Stores `nama`, `nomorRekening`, and `saldo` (`long`). Rejects negative deposits and overdraft withdrawals (`nominal > saldo`). |
| `DepositAccount.java` | Subclass | Overrides `tarikTunai` to enforce a mandatory minimum remaining balance (`minimumSaldo = Rp 500,000`). |
| `SavingAccount.java` | Subclass | Extends `BankAccount` with `hitungBunga()` computing a 2% monthly interest amount (`saldo * 0.02`). |
| `Main.java` | CLI entry point | Initializes sample accounts and runs a `Scanner` menu loop for deposit, withdrawal, balance inquiry, and exit. |

## How to Run

**Prerequisite:** Java Development Kit (JDK) installed (`javac` and `java` available on `PATH`).

```bash
cd BankOS/src
javac *.java
java Main
```

### Interactive CLI Menu

```text
 BANK ZAKI
1. Setor Tunai
2. Tarik Tunai
3. Cek Saldo
4. Keluar
Pilih menu:
```

## Notes & Scope

- `Main.java` currently runs the interactive menu against a pre-initialized `DepositAccount` (`Budi`, initial balance `Rp 3,900,000`), demonstrating the `Rp 500,000` minimum-balance override in action.
- `SavingAccount` is implemented as a standalone class ready to be wired into multi-account selection or menu extensions.
- Balances are held in memory during the session (no file or database persistence).
