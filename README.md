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
