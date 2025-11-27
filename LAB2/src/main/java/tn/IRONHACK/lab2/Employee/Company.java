package tn.IRONHACK.lab2.Employee;

public class Company {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];

        employees[0] = new Employee("Alice", 30, 45000);
        employees[1] = new Employee("Bob", 28, 42000);
        employees[2] = new Employee("Charlie", 35, 48000);
        employees[3] = new Intern("David", 22, 18000);
        employees[4] = new Intern("Eva", 21, 25000);  // exceeds limit
        employees[5] = new Employee("Frank", 40, 55000);
        employees[6] = new Employee("Grace", 33, 47000);
        employees[7] = new Intern("Hank", 23, 19000);
        employees[8] = new Employee("Ivy", 29, 40000);
        employees[9] = new Intern("Jack", 20, 21000);  // exceeds limit

        for (Employee emp : employees) {
            System.out.println(emp.toString());
        }
    }
}
