# DCIT 201 Assignment 1: Object-Oriented Programming in Java

**Name:** YOUR FULL NAME  
**Student ID:** YOUR_STUDENT_ID  
**Repository:** https://github.com/YOUR_USERNAME/dcit201-assignment1-java-YOUR_STUDENT_ID

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Valid deposit of 10000: true
Invalid deposit of -50: false
Withdraw with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to same wallet: false
Transfer to null: false
Kofi withdraws more than balance: false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12ab: false
Change PIN to 4321: true
Old PIN after change: false
New PIN after change: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions: 4
Kofi's transactions: 1
Ama Mensah (024****567): GHS 9190.00
Kofi Boateng (020****543): GHS 300.00
```

### In your README
**Why no `setBalance()` or `getPin()`?** The balance should only change through `deposit`, `withdraw` and `transfer`, which check the rules. A `setBalance()` would let any code skip those checks. A `getPin()` would let any code read the PIN and use it to withdraw money. The class only needs to compare a PIN, never to hand it out.

**If `balance` were public:** other code could write `wallet.balance = 1000000;` or set it to a negative number. No PIN, daily limit or transaction count would apply.

## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1000-24 | Capacity: 5
Fare for 20 km: GHS 35.00

Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-2222-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-3333-23 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00

Reg: AS-4444-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-5555-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### In your README
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

I added this method to `Taxi`:
```java
@Override
public String getRegistrationNumber() {
    return "TAXI";
}
```
The compiler error was:
```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

`getRegistrationNumber()` is declared `final` in `Vehicle`, so no subclass may override it. This guarantees every vehicle reports its real registration number.

## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Abena Owusu | Salaried | GHS 4000.00
H002 | Yaw Asante | Hourly | GHS 3500.00
C003 | Efua Darko | Commission | GHS 3500.00
I004 | Kwame Ofori | Intern | GHS 1200.00
Total payroll: GHS 12200.00
Default bonus for Abena Owusu: GHS 400.00
15% bonus for Abena Owusu: GHS 600.00
Abena Owusu is on a fixed amount
Yaw Asante worked 170.0 hours
Efua Darko sold GHS 30000.00
Kwame Ofori is on a fixed amount
H005 | Adwoa Sarpong | Hourly | GHS 2000.00
```

### In your README
**Compile-time polymorphism** (method overloading): the two `calculateBonus` methods in `Payroll`. The compiler picks one by looking at the arguments.

**Run-time polymorphism** (method overriding): `calculatePay()` and `getRole()` are overridden in the subclasses. Calls in `toString()` and `totalPayroll()` run the version belonging to the actual object.

**Why each role is correct:** the array type `Employee` only decides which methods may be called. When the program runs, Java looks at the real object (for example an `Intern`) and runs its version of `getRole()`. This is called dynamic method dispatch.

## Question 4: Abstraction

### How to run
```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
SMS to 0241234567: Lectures start Monday. (Cost: GHS 0.05)
SMS to 0209876543: Dear student, the DCIT 201 lab... (Cost: GHS 0.10)
FAILED: invalid SMS recipient: 12345
Email to student@st.ug.edu.gh: Your results have been release... (Cost: GHS 0.00)
FAILED: invalid Email recipient: student.ug@edu
Push to tok_abc12345: Assignment 1 is due soon. (Cost: GHS 0.00)
FAILED: invalid Push recipient: tok_1
Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README
I added this line to `main`:
```java
Notification n = new Notification("0241234567", "Hi");
```
The compiler error was:
```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

`Notification` is abstract: `getChannel()`, `isValidRecipient()` and `getCost()` have no body there, so a plain `Notification` object would be incomplete.

**Abstract class or interface?** `Notification` is an abstract class because all channels share data (recipient, message), a constructor and the finished `send()` method. `Schedulable` is an interface because it only describes an ability that some notifications have (SMS and email, not push). A class can extend only one class but can implement interfaces as well.

## AI use statement
I used Claude (an AI tool by Anthropic) to write the Java code, the test programs and a draft of this README. [I let it ran the code and later fixed any erorrs made]

No setBalance() because the balance should only change for a valid reason: a deposit, a withdrawal or a transfer. Each of those methods checks the rules first. A setter would let any code put in any number and skip them.

No getPin() because nothing outside the wallet needs to know the PIN. The caller passes a PIN in, and the wallet compares it and answers only success or failure. With a getter, any code could read the PIN and then use it to withdraw money.