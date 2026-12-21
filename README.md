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