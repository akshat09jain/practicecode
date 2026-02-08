package com.example.practiceCode.oct;

import java.util.*;
import java.util.stream.Collectors;

class Employees {
    Integer id;
    String name;
    int age;
    String gender;
    String department;
    int yearOfJoining;
    double salary;
    public Employees(int id, String name, int age, String gender, String department, int yearOfJoining, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.yearOfJoining = yearOfJoining;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName () {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender () {
        return gender;
    }

    public String getDepartment () {
        return department;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Id : " + id +
                ", Name : " + name +
                ", age : " + age +
                ", Gender : " + gender +
                ", Department : " + department +
                ", Year Of Joining : " + yearOfJoining +
                ", Salary : " + salary;
    }
}

public class StreamsQuestion {

    public static void main(String[] args) {

        List<Employees> employeeList = new ArrayList<>();

        employeeList.add(new Employees(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employees(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employees(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employees(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employees(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employees(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employees(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employees(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employees(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employees(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employees(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employees(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employees(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employees(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employees(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employees(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employees(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));



        // 1.  How many male and female employees are there in the organization?
        Map<String, Long> counts = employeeList.stream().collect(Collectors.groupingBy(c -> c.getGender(), Collectors.counting()));
        System.out.println(counts);

        // 2.  Print the name of all departments in the organization?
        System.out.println(employeeList.stream().map(x->x.getDepartment()).collect(Collectors.toSet()));

        // 3.  What is the average age of male and female employees?
        Long male = counts.get("Male");
        double v = employeeList.stream().map(x -> x.getAge()).mapToInt(n -> (int) n).average().orElse(-1D);
        System.out.println(v);


        Map<String, Double> collect = employeeList.stream()
                .collect(Collectors.groupingBy(c -> c.getGender(), Collectors.averagingInt(Employees::getAge)));
        System.out.println(collect);
        // 4.  Get the details of highest paid employee in the organization?

        Employees employees = employeeList.stream().max((x, y) -> (int) (x.getSalary() - y.getSalary())).orElse(null);
        System.out.println(employees);
        // 5.  Get the names of all employees who have joined after 2015?

        List<Employees> collect1 = employeeList.stream().filter(x -> x.getYearOfJoining() > 2015).collect(Collectors.toList());
        System.out.println(collect1);
        // 6.  Count the number of employees in each department?
        Map<String, Long> collect2 = employeeList.stream().collect(Collectors.groupingBy(x -> x.getDepartment(), Collectors.counting()));
        System.out.println(collect2);
        // 7.  What is the average salary of each department?
        Map<String, Double> collect3 = employeeList.stream().collect(Collectors.groupingBy(c -> c.getDepartment(), Collectors.averagingDouble(Employees::getSalary)));
        System.out.println(collect3);
        // 8.  Get the details of youngest male employee in the product development department?
        Employees productDevelopment = employeeList.stream().filter(x -> x.getDepartment().equals("Product Development")).min((x, y) -> x.getAge() - y.getAge()).orElse(null);
        System.out.println(productDevelopment);
        // 9.  Who has the most working experience in the organization?
        Employees employees1 = employeeList.stream().min((x, y) -> x.getYearOfJoining() - y.getYearOfJoining()).orElse(null);
        System.out.println(employees1);
        // 10.How many male and female employees are there in the sales and marketing team?

        Map<String, Long> salesAndMarketing = employeeList.stream().filter(x -> x.getDepartment().equals("Sales And Marketing"))
                .collect(Collectors.groupingBy(c -> c.getGender(), Collectors.counting()));
        System.out.println(salesAndMarketing);

        // 11.What is the average salary of male and female employees?
        Map<String, Double> collect4 = employeeList.stream()
                .collect(Collectors.groupingBy(c -> c.getGender(), Collectors.averagingDouble(Employees::getSalary)));
        System.out.println(collect4);

        // 12.List down the names of all employees in each department?

        Map<String, List<String>> collect5 = employeeList.stream().collect(Collectors.groupingBy(x -> x.getDepartment(), Collectors.mapping(Employees::getName, Collectors.toList())));
        System.out.println(collect5);
        // 13.What is the average salary and total salary of the whole organization?

        Map<String, Double> collect6 = employeeList.stream().collect(Collectors.groupingBy(x -> "Avg salary", Collectors.averagingDouble(x -> x.getSalary())));
        System.out.println(collect6);
        Map<String, Double> collect7 = employeeList.stream().collect(Collectors.groupingBy(x -> "Total salary", Collectors.summingDouble(x -> x.getSalary())));
        System.out.println(collect7);
        // 14.Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.

        Map<Boolean, List<Employees>> collect8 = employeeList.stream().collect(Collectors.partitioningBy(x -> x.getAge() <= 25));
        System.out.println(collect8);
        // 15.Who is the oldest employee in the organization? What is his age and which department he belongs to?
        Employees employees2 = employeeList.stream().max((x, y) -> x.getAge() - y.getAge()).orElse(null);
        System.out.println(employees2);

        double sum = employeeList.stream().map(x -> x.getSalary()).mapToDouble(x -> (double) x).sum();
        System.out.println(sum);
        double v1 = employeeList.stream().map(x -> x.getSalary()).mapToDouble(x -> (double) x).average().orElse(-1);
        System.out.println(v1);
    }
}
 