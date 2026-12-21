# DCIT 201 Assignment 1: OOP Principles in Java

Name: Kingsley Mawuli Torkuebu
Student ID: 22442654
Repository: https://github.com/kernelkingsley/dcit201-assignment1-java-22442654

## Question 1: Encapsulation (Mobile Money Wallet)

### How to run

```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output

```
Valid deposit of 8000: true
Invalid deposit of -50: false
Withdraw 100 with wrong PIN: false
Withdraw 500: true
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
Kofi withdraws more than balance: false
Withdraw 4500 (breaks daily limit): false
Change PIN with wrong old PIN: false
Change PIN to 12: false
Change PIN to 4321: true
Invalid phone caught: Phone number must be 10 digits starting with 0
Ama Mensah (024****567): GHS 7200.00
Kofi Boateng (055****543): GHS 300.00
Ama's transactions: 3
Kofi's transactions: 1
```

### In your README

There is no setBalance() because the balance should only change through deposit, withdraw and transfer, which check the rules first. There is no getPin() because other code never needs to read the PIN. It only passes one in to be checked. If balance were public, any code could set it to any value, even a negative one, and skip the PIN check, the daily limit and the transaction count.

## Question 2: Inheritance (Transport Fares)

### How to run

```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 70.00

Reg: GW-3456-25 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 105.00
```

### In your README

Class hierarchy:

```
Vehicle
|-- Trotro
|-- Taxi
|-- IntercityBus
    |-- VipBus
```

Compiler error after trying to override getRegistrationNumber() in Taxi:

```
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared final in Vehicle, so no subclass is allowed to replace it. The compiler rejects the attempt, which means every vehicle returns its registration number the same way.

## Question 3: Polymorphism (Staff Payroll)

### How to run

```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output

```
E001 | Akosua Frimpong | Salaried | GHS 4000.00
E002 | Kwame Asante | Hourly | GHS 3500.00
E003 | Efua Quaye | Commission | GHS 2750.00
E004 | Yaw Darko | Intern | GHS 1200.00
Total payroll: GHS 11450.00
Default bonus for Akosua Frimpong: GHS 400.00
15% bonus for Akosua Frimpong: GHS 600.00
Akosua Frimpong is on a fixed amount
Kwame Asante worked 170.0 hours
Efua Quaye sold GHS 15000.00
Yaw Darko is on a fixed amount
```

### In your README

Compile-time polymorphism is in the two calculateBonus methods in Payroll. They share a name but take different parameters, and the compiler picks one from the arguments in the call.

Run-time polymorphism is in calculatePay() and getRole(), which the subclasses override. Java picks the version while the program is running, based on the actual object.

Each employee prints the correct role even in an Employee[] array because the array type only says what can be stored and which methods can be called. Each element is still an HourlyEmployee, CommissionEmployee, Intern or Employee, so toString() calls that object's own getRole() and calculatePay().

## Question 4: Abstraction (Student Notification Service)

### How to run

```
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output

```
SMS to 0241234567: Your lab is at 2pm today. (cost GHS 0.05)
SMS to 0559876543: Lectures move to the new block... (cost GHS 0.10)
Email to student@st.ug.edu.gh: Assignment 1 is now on Sakai. ... (cost GHS 0.00)
Push to tok_abc123xyz: New grade posted. (cost GHS 0.00)
FAILED: invalid SMS recipient 12345
Total cost: GHS 0.15

SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0559876543 scheduled for 2027-01-15 09:00
Email to student@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### In your README

Compiler error after trying new Notification(...) in main:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hi");
                         ^
1 error
```

Notification is abstract, so it cannot be created directly. It does not say how to get the channel, check the recipient or work out the cost, so a plain Notification object would be incomplete.

Notification is an abstract class because every channel shares fields, a constructor, getters and the send() method. Schedulable is an interface because it only describes something a class can do. SMS and email can be scheduled but push cannot, so it does not belong in Notification.

## AI use

I used Claude (an AI tool) for Questions 1 to 4. It wrote the Java classes and test programs, explained the code, produced the compiler errors for Questions 2 and 4, and drafted this README, including the written answers.
