Project Title

Java Lambda Expressions and Stream Operations for Data Processing

Description

This Java program demonstrates the use of lambda expressions and Java Stream API to efficiently process datasets. It performs the following operations:

Sorting a list of employees by salary.

Filtering and sorting students who scored above 75%.

Processing a list of products:

Grouping products by category.

Finding the most expensive product in each category.

Calculating the average price of all products.

Program Structure
1. Main Class

Main class contains the main method which performs all three tasks:

Employees:

List of Employee objects is created.

Sorted by salary using Comparator and lambda expressions.

Output is printed using forEach.

Students:

List of Student objects is created.

Filtered to include only students scoring above 75%.

Sorted by marks using Comparator.

Output is printed using forEach.

Products:

List of Product objects is created.

Grouped by category using Collectors.groupingBy.

Most expensive product in each category found using Collectors.maxBy.

Average price of all products calculated using Collectors.averagingDouble.

2. Helper Classes
Employee

Fields: name (String), age (int), salary (double)

Constructor: Initializes employee details.

toString(): Returns a formatted string for printing.

Student

Fields: name (String), marks (int)

Constructor: Initializes student details.

toString(): Returns a formatted string for printing.

Product

Fields: name (String), cat (category, String), price (double)

Constructor: Initializes product details.

toString(): Returns a formatted string for printing.
