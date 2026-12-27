DCIT 201 Assignment 1 – Java OOP

Student Information

- Full Name: Agboku Patience
- Student ID: 22481920
- Course: DCIT 201 – Object-Oriented Programming
- GitHub Repository: https://github.com/agbokupatience04/dcit201-assignment1-java-22481920

Introduction

This assignment demonstrates the four main principles of Object-Oriented Programming (OOP) in Java: Encapsulation, Inheritance, Polymorphism, and Abstraction.

The assignment is divided into four questions, with each question demonstrating one of these principles.

Question 1: Encapsulation – Mobile Money Wallet

Description

This question demonstrates encapsulation by creating a Mobile Money Wallet class called "MoMoWallet".

The class protects its data by declaring its fields as private. These fields include the owner's name, phone number, PIN, balance, daily withdrawal amount, and transaction count.

The class provides public methods for depositing money, withdrawing money, transferring money, changing the PIN, and checking wallet information.

Importance of Encapsulation

Encapsulation protects the internal data of an object from direct access or unwanted modification.

For example, the balance is declared private. This prevents other classes from changing the balance directly. Instead, they must use methods such as "deposit()" and "withdraw()".

If the balance were public, another class could change it without following the wallet's rules. This could result in incorrect transactions and loss of data integrity.

How to Run Question 1

Open the terminal in the "q1-encapsulation" folder and run:

javac *.java
java WalletTest

Program Output

"C:\Program Files\Java\jdk-21.0.12.1\bin\java.exe" "-javaagent:C:\Users\USER\AppData\Local\Programs\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=64964" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\USER\IdeaProjects\dcit201-assignment1-java-22481920\out\production\dcit201-assignment1-java-22481920 WalletTest
==== DEPOSIT TESTS ====
Valid deposit: true
Invalid deposit: false

==== WITHDRAWAL TEST ====
Wrong PIN withdrawal:false
Successful withdrawal:true

==== TRANSFER TEST ====
Successful transfer:true

==== LIMIT TEST ====
Withdrawal over balance: false
Withdrawal over daily limit: false

==== PIN CHANGE TEST ====
PIN changed: true
Withdrawal with new PIN: true

==== INVALID PHONE TEST ====
Invalid phone number caught: Phone Number must be 10 digits starting with 0.

==== FINAL WALLETS ====
Gifty Dorgbefu (024****567): GHS 6400.000000
Redeemer Agboku (055****543): GHS 1000.000000
Wallet 1 transaction: 5
Wallet 2 transaction: 1

Process finished with exit code 0


Question 2: Inheritance – Transport Fare System

Description

This question demonstrates inheritance by creating different vehicle classes that inherit common properties and methods from a parent class called "Vehicle".

The "Vehicle" class contains common information such as registration number, capacity, and base fare.

The subclasses are "Trotro", "Taxi", "IntercityBus", and "VipBus". Each subclass inherits common features from its parent class and provides its own fare calculation or additional details where necessary.

Class Hierarchy

                 Vehicle
                    |
       ---------------------------
       |            |            |
     Trotro        Taxi     IntercityBus
                                |
                              VipBus

Explanation of the Classes

1. Vehicle: The parent class. It contains the registration number, capacity, base fare, and a method for calculating fares.

2. Trotro: Inherits from "Vehicle". It adds a route and calculates its fare using GHS 0.80 per kilometre.

3. Taxi: Inherits from "Vehicle". Its capacity is fixed at four passengers. An additional 20% is charged if the taxi is air-conditioned.

4. IntercityBus: Inherits from "Vehicle" and adds the name of the transport company.

5. VipBus: Inherits from "IntercityBus". It adds Wi-Fi information and charges 1.5 times the normal intercity bus fare.

Importance of Inheritance

Inheritance reduces code repetition because subclasses can reuse fields and methods from their parent class.

For example, the "Trotro", "Taxi", and "IntercityBus" classes do not need to create their own registration number and capacity fields. They inherit these features from "Vehicle".

Final Method Test

The "getRegistrationNumber()" method in the "Vehicle" class is declared "final". This means that subclasses cannot override it.

When an attempt is made to override this method in the "Taxi" class, Java produces a compilation error because a final method cannot be overridden.

How to Run Question 2

Open the terminal in the "q2-inheritance" folder and run:

javac *.java
java VehicleTest

Program Output

"C:\Program Files\Java\jdk-21.0.12.1\bin\java.exe" "-javaagent:C:\Users\USER\AppData\Local\Programs\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=59669" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\USER\IdeaProjects\dcit201-assignment1-java-22481920\out\production\dcit201-assignment1-java-22481920 VehicleTest
Reg:GW-8911-26|Capacity:15 |Route:Ashiaman-Nungua
Fare for 20 km: GHS 26.00
--------------------
Reg:GR-2345-26|Capacity:4 | A/C: Yes
Fare for 20 km: GHS 60.00
--------------------
Reg:GT-1236-26|Capacity:45 | Company: STC
Fare for 20 km: GHS 80.00
--------------------
Reg:GV-6785-26|Capacity:30 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 165.00
--------------------

Process finished with exit code 0


Question 3: Polymorphism – Employee Payroll System

Description

This question demonstrates polymorphism by creating an employee payroll system in which different employee types calculate their pay differently.

The parent class is "Employee", while the subclasses are "HourlyEmployee", "CommissionEmployee", and "Intern".

Each subclass inherits common employee information and provides its own implementation of the relevant methods.

Explanation of the Classes

1. Employee: The parent class. It contains the employee's name, staff ID, and monthly salary. It also provides methods such as "calculatePay()", "getRole()", and "toString()".

2. HourlyEmployee: Calculates payment based on the number of hours worked. The first 160 hours are paid at the normal hourly rate, while additional hours are paid at 1.5 times the normal rate.

3. CommissionEmployee: Calculates payment by adding the base salary to the commission earned from sales.

4. Intern: Receives a fixed stipend of GHS 1,200 and overrides the "getRole()" method to identify the employee as an intern.

5. Payroll: Contains static methods for calculating the total payroll, calculating employee bonuses, and describing employee information.

6. PayrollTest: Creates employee objects, stores them in an "Employee[]" array, and tests the payroll methods.

Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the "Payroll" class.

The "calculateBonus()" method is written in two different forms:

- "calculateBonus(Employee e)" calculates a default bonus of 10%.
- "calculateBonus(Employee e, double percent)" calculates a bonus using a percentage supplied by the user.

Java determines which method to execute based on the arguments supplied.

Run-Time Polymorphism

Run-time polymorphism is demonstrated through method overriding.

The "HourlyEmployee" and "CommissionEmployee" classes override the "calculatePay()" method to provide their own payment calculations.

The subclasses also override "getRole()" to identify their employee types. The "Intern" class overrides "getRole()".

Java selects the appropriate overridden method when the program runs.

Why Each Employee Prints the Correct Role Even Though the Array Type Is Employee[]

All the employee objects are stored in an array of type "Employee[]". However, each element refers to an actual object created from a particular subclass.

When the program calls "getRole()" or "calculatePay()", Java executes the overridden method belonging to the actual object.

This is called dynamic method dispatch. Therefore, each employee displays the correct role and payment according to its actual class.

How to Run Question 3

Open the terminal in the "q3-polymorphism" folder and run:

javac *.java
java PayrollTest

Expected Payroll Calculations

Employee| Calculation| Pay (GHS)
Salaried Employee| Monthly salary| 4,000.00
Hourly Employee| (160 × 25) + (10 × 25 × 1.5)| 4,375.00
Commission Employee| 2,400 + (21,000 × 0.05)| 3,450.00
Intern| Fixed stipend| 1,200.00
Total Payroll| | 13,025.00

The commission employee's default 10% bonus is GHS 345.00, while the 15% bonus is GHS 517.50.

Program Output

"C:\Program Files\Java\jdk-21.0.12.1\bin\java.exe" "-javaagent:C:\Users\USER\AppData\Local\Programs\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=59675" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\USER\IdeaProjects\dcit201-assignment1-java-22481920\out\production\dcit201-assignment1-java-22481920 PayrollTest
EMPLOYEE PAYROLL
------------------------------
Staff ID: ST00A| Name: Afi Agboku | Role: Salaried| Pay: GHS 4000.00
Staff ID: ST00B| Name: Wellington Damalie | Role: Hourly| Pay: GHS 4375.00
Staff ID: ST00C| Name: Grace Adukpo| Role: Commission| Pay: GHS 3450.00
Staff ID: ST00D| Name: Redeemer Agboku| Role: Intern| Pay: GHS 1200.00
------------------------------
Total Payroll: GHS 13025.00

Default Bonus (10%): GHS 345.00
Custom Bonus (15%): GHS 517.50

EMPLOYEE DESCRIPTIONS
Afi Agboku is a salaried employee.
Wellington Damalie worked170.0hours.
Grace Adukpomade sales of GHS21000.00.
Redeemer Agboku is on a fixed stipend of GHS 1200.00.

Process finished with exit code 0


Question 4: Abstraction – Student Notification Service

Description

This question demonstrates abstraction by creating a student notification service that supports SMS, Email, and Push notifications.

The abstract parent class is "Notification". It contains common information such as the recipient and message. It also declares abstract methods that the subclasses must implement.

The subclasses are "SmsNotification", "EmailNotification", and "PushNotification".

Explanation of the Classes and Interface

1. Notification: An abstract class that stores the recipient and message. It declares abstract methods such as "getChannel()", "isValidRecipient()", and "getCost()". It also contains a final "send()" method.

2. Schedulable: An interface that declares the "schedule()" method. It allows notification types that support scheduling to provide their own scheduling implementation.

3. SmsNotification: Extends "Notification" and implements "Schedulable". It validates phone numbers, calculates SMS costs based on message length, and supports scheduling.

4. EmailNotification: Extends "Notification" and implements "Schedulable". It validates email addresses. Email notifications have no sending cost in this program and can also be scheduled.

5. PushNotification: Extends "Notification". It validates push notification tokens. Push notifications have no sending cost in this program and do not support scheduling.

6. NotificationService: Manages a collection of notifications. It provides methods to add notifications, send all valid notifications, calculate the total cost, and schedule notifications that support scheduling.

7. NotificationTest: Creates different notification objects and tests sending, validation, cost calculation, and scheduling.

Difference Between an Abstract Class and an Interface

An abstract class is used when related classes need to share common fields, constructors, and methods.

In this assignment, "Notification" is an abstract class because SMS, Email, and Push notifications share common information such as the recipient and message.

An interface defines behaviour that a class agrees to implement. In this assignment, "Schedulable" is an interface because SMS and Email notifications can be scheduled, while Push notifications do not support scheduling.

Therefore, the abstract class provides common notification features, while the interface provides the scheduling behaviour.

Why Notification Cannot Be Instantiated

The "Notification" class is declared abstract. Therefore, it cannot be used to create an object directly.

For example:

Notification notification =
new Notification("0241234567", "Hello");

This produces a compilation error because an abstract class cannot be instantiated.

An object must instead be created from a concrete subclass, such as "SmsNotification", "EmailNotification", or "PushNotification".

How to Run Question 4

Open the terminal in the "q4-abstraction" folder and run:

javac *.java
java NotificationTest

Program Output

The program tests valid and invalid recipients, SMS message costs, free Email and Push notifications, and scheduling.

The expected total notification cost is:

Total Notification Cost: GHS 0.15

Valid SMS and Email notifications are scheduled. Push notifications are not scheduled because "PushNotification" does not implement the "Schedulable" interface. Invalid notifications are also not scheduled.

"C:\Program Files\Java\jdk-21.0.12.1\bin\java.exe" "-javaagent:C:\Users\USER\AppData\Local\Programs\IntelliJ IDEA 2026.2.4\lib\idea_rt.jar=59679" -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -classpath C:\Users\USER\IdeaProjects\dcit201-assignment1-java-22481920\out\production\dcit201-assignment1-java-22481920 NotificationTest
NOTIFICATION RESULTS
--------------------------------
Channel: SMS | Recipient: 0249824567 | Message: Your examination results are r... | Cost: GHS 0.05
Channel: SMS | Recipient: 0591234567 | Message: Dear student, this is a remind... | Cost: GHS 0.10
Channel: Email | Recipient: student@gmail.com | Message: Your admission application has... | Cost: GHS 0.00
Channel: Push Notification | Recipient: tok_1234567890 | Message: You have a new announcement fr... | Cost: GHS 0.00
Failed: Invalid recipient for SMS
--------------------------------
Total Notification Cost: GHS 0.15

SCHEDULED NOTIFICATIONS
--------------------------------
SMS scheduled for 2026-12-28 09:00 to 0249824567
SMS scheduled for 2026-12-28 09:00 to 0591234567
Email scheduled for 2026-12-28 09:00 to student@gmail.com

Process finished with exit code 0


AI Use Statement

I used ChatGPT as a learning and support tool while working on this assignment. It helped me understand object-oriented programming concepts, explain Java syntax, identify errors, and review my implementation.

I reviewed, tested, and made corrections to the code to ensure that I understood how the different classes and methods worked.

