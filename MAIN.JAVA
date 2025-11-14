import java.util.*;
import java.util.stream.*;

class Main {
    public static void main(String[] args) {

        // (a) Sort Employees
        List<Employee> emp = Arrays.asList(
            new Employee("Amit",30,50000),
            new Employee("Riya",25,60000),
            new Employee("Karan",28,45000)
        );
        System.out.println("Sorted Employees:");
        emp.stream()
            .sorted(Comparator.comparingDouble(e -> e.salary))
            .forEach(System.out::println);

        // (b) Filter Students >75%
        List<Student> st = Arrays.asList(
            new Student("Ayush",80),
            new Student("Neha",72),
            new Student("Rahul",90)
        );
        System.out.println("\nStudents >75%:");
        st.stream()
            .filter(s -> s.marks > 75)
            .sorted(Comparator.comparingInt(s -> s.marks))
            .forEach(System.out::println);

        // (c) Product operations
        List<Product> p = Arrays.asList(
            new Product("Laptop","Electronics",60000),
            new Product("Phone","Electronics",30000),
            new Product("Shirt","Clothes",800),
            new Product("Jeans","Clothes",1500)
        );

        System.out.println("\nGrouped by Category:");
        p.stream()
            .collect(Collectors.groupingBy(x -> x.cat))
            .forEach((c, list) -> System.out.println(c + " -> " + list));

        System.out.println("\nMost Expensive Product in Each Category:");
        p.stream()
            .collect(Collectors.groupingBy(
                x -> x.cat,
                Collectors.maxBy(Comparator.comparingDouble(x -> x.price))
            ))
            .forEach((c, prod) -> System.out.println(c + " -> " + prod.get()));

        double avg = p.stream().collect(Collectors.averagingDouble(x -> x.price));
        System.out.println("\nAverage Price: " + avg);
    }
}

// ------- Classes with toString() for clean output -------
class Employee {
    String name; int age; double salary;
    Employee(String n,int a,double s){name=n;age=a;salary=s;}
    public String toString(){ return name+" "+age+" "+salary; }
}

class Student {
    String name; int marks;
    Student(String n,int m){name=n;marks=m;}
    public String toString(){ return name+" "+marks; }
}

class Product {
    String name, cat; double price;
    Product(String n,String c,double p){name=n;cat=c;price=p;}
    public String toString(){ return name+" "+cat+" "+price; }
}
