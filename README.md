# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** ADDY JULIEN OBOE
- **Student ID:** 22456759
- **Repository:** <https://github.com/julien2007-cloud/dcit201-assignment1-java-22456759>

## How to run

You need JDK 17 or newer. Start each set of commands from the top folder of the repository.

| Question | Commands |
| --- | --- |
| 1. Encapsulation | `cd q1-encapsulation` then `javac *.java` then `java WalletTest` |
| 2. Inheritance | `cd q2-inheritance` then `javac *.java` then `java VehicleTest` |
| 3. Polymorphism | `cd q3-polymorphism` then `javac *.java` then `java PayrollTest` |
| 4. Abstraction | `cd q4-abstraction` then `javac *.java` then `java NotificationTest` |

## Question 1: Encapsulation

### Question 1 output

```text
--- Starting wallets ---
Ama Mensah (024****567): GHS 0.00
Kofi Boateng (020****543): GHS 0.00

--- Deposits ---
Deposit 8000 (valid): true
Deposit 0 (invalid): false
Deposit -50 (invalid): false
Ama Mensah (024****567): GHS 8000.00

--- Withdrawals ---
Withdraw 200 with wrong PIN: false
Withdraw -10 (invalid amount): false
Withdraw 1000 with correct PIN: true
Ama Mensah (024****567): GHS 7000.00

--- Transfers ---
Transfer 500 from Ama to Kofi: true
Transfer with wrong PIN: false
Transfer to null: false
Transfer to the same wallet: false
Ama Mensah (024****567): GHS 6500.00
Kofi Boateng (020****543): GHS 500.00

--- Withdrawal larger than the balance ---
Kofi withdraws 600 from a balance of 500: false

--- Daily limit of GHS 5000.0 ---
Ama withdraws 3500.01 (total 5000.01): false
Ama withdraws 3500 (total exactly 5000): true
Ama transfers 1 more: false

--- PIN change ---
Wrong old PIN: false
New PIN too short: false
Correct old PIN, valid new PIN: true
Withdraw 100 with the old PIN: false
Withdraw 100 with the new PIN: true

--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits

--- Final wallets ---
Ama Mensah (024****567): GHS 3000.00 | Transactions: 4
Kofi Boateng (020****543): GHS 400.00 | Transactions: 2
```

### Why there is no setBalance() and no getPin()

A `setBalance()` method would let any code change the balance to any value, without a PIN, a check on the amount or the daily limit. The balance should only change through `deposit()`, `withdraw()` and `transfer()`, because those methods check the rules and count the transaction.

The PIN is a secret used to prove who the owner is. With a `getPin()` method, any code holding the wallet object could read the PIN and then use it to withdraw money. The class only needs to compare a PIN with the stored one, so the PIN never has to leave the class.

### What could go wrong if balance were public

Any class could write `wallet.balance = 1000000;` or `wallet.balance = -500;`. Money could appear or disappear with no PIN check, `withdrawnToday` and `transactionCount` would no longer match the balance, and it would be hard to find which part of the program caused the mistake.

## Question 2: Inheritance

### Question 2 output

```text
Fares for a 20.0 km trip

Vehicle
  Reg: GR-1234-24 | Capacity: 15
  Fare: GHS 35.00

Trotro
  Reg: GT-4521-22 | Capacity: 15 | Route: Madina - Circle
  Fare: GHS 19.00

Taxi
  Reg: GE-7788-23 | Capacity: 4 | A/C: Yes
  Fare: GHS 48.00

Taxi
  Reg: GN-3090-21 | Capacity: 4 | A/C: No
  Fare: GHS 40.00

IntercityBus
  Reg: AS-6102-24 | Capacity: 50 | Company: STC
  Fare: GHS 70.00

VipBus
  Reg: GW-9001-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
  Fare: GHS 105.00

Inherited by VipBus: GW-9002-25, capacity 30, VIP Jeoun
```

### Class hierarchy

```text
Vehicle
|-- Trotro
|-- Taxi
`-- IntercityBus
    `-- VipBus
```

### Overriding getRegistrationNumber() in Taxi

I added this method to a copy of `Taxi.java`:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

The compiler gave this error:

```text
Taxi.java:35: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method is inherited by subclasses, but they cannot override it, so the compiler rejects the new version in `Taxi`. This guarantees that every vehicle reports its real registration number. The method is not in the submitted `Taxi.java`, because the code would not compile with it.

## Question 3: Polymorphism

### Question 3 output

```text
--- Staff ---
S001 | Abena Osei | Salaried | GHS 4500.00
H001 | Yaw Darko | Hourly | GHS 3500.00
C001 | Efua Asante | Commission | GHS 3500.00
I001 | Kwame Tetteh | Intern | GHS 1200.00

--- Total payroll ---
GHS 12700.00

--- Bonus for Abena Osei ---
Default bonus (10%): GHS 450.00
Bonus at 15%: GHS 675.00

--- Descriptions ---
Abena Osei is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Asante sold goods worth GHS 30000.00
Kwame Tetteh is on a fixed amount

--- Overtime check at GHS 20.00 per hour ---
160 hours: GHS 3200.00
161 hours: GHS 3230.00
```

### Compile-time and run-time polymorphism

**Compile-time polymorphism** is method overloading. `Payroll` has `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler chooses between them by looking at the arguments in the call.

**Run-time polymorphism** is method overriding. `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`, and `getRole()` is overridden in all three subclasses. Java chooses the version while the program is running, for example when `totalPayroll()` calls `e.calculatePay()` in its loop, or when `toString()` calls `getRole()`.

### Why each employee prints the correct role

`Employee[]` is only the type of the references in the array. Each object keeps its own real type, such as `Intern`. When `toString()` calls `getRole()`, Java looks at the real type of the object, not the type of the array, and runs that class's version. This is called dynamic method dispatch. It works here because `toString()` calls the methods instead of printing fixed values.

## Question 4: Abstraction

### Question 4 output

```text
Length of the long SMS: 234 characters

--- Sending ---
SMS to 0241234567: Lecture moved to 10 am. (GHS 0.05)
SMS to 0209876543: Dear student, registration for... (GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to ama@st.ug.edu.gh: Your assignment has been marke... (GHS 0.00)
FAILED: invalid Email recipient: kofi.at.ug
Push to tok_abc12345: Library closes at 9 pm today. (GHS 0.00)
FAILED: invalid Push recipient: tok_abc

--- Total cost ---
GHS 0.15

--- Scheduling ---
SMS to 0241234567 scheduled for 2026-10-05 08:00
SMS to 0209876543 scheduled for 2026-10-05 08:00
Email to ama@st.ug.edu.gh scheduled for 2026-10-05 08:00
```

### Creating a Notification object

I added this line to `main` in a copy of `NotificationTest.java`:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler gave this error:

```text
NotificationTest.java:13: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

`Notification` is abstract, so it is not a complete class. `getChannel()`, `isValidRecipient()` and `getCost()` have no body, and Java would not know what to do if they were called on a plain `Notification` object. Only subclasses that supply all three methods, such as `SmsNotification`, can be created.

### Why Notification is an abstract class and Schedulable is an interface

`Notification` describes what an SMS, an email and a push notification **are**. They share fields (`recipient` and `message`), a constructor and a finished `send()` method. An abstract class can hold this shared state and code and still leave some methods for the subclasses to write.

`Schedulable` describes something a class **can do**. It has no fields and no shared code, only a method that a class promises to provide. Not every notification can be scheduled, so putting `schedule()` in `Notification` would force it on `PushNotification` too. A class can extend only one class but can implement many interfaces, so SMS and email can extend `Notification` and also be `Schedulable`.

## Use of AI tools

I used an AI tool to better understand some of the contents
