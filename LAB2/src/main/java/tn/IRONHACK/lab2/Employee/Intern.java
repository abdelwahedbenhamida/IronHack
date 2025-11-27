package tn.IRONHACK.lab2.Employee;

public class Intern extends Employee {
    private static final double MAX_SALARY = 20000;

    public Intern(String name, int age, double salary) {
        super(name, age, validateSalary(salary));
    }

    private static double validateSalary(double salary) {
        if (salary > MAX_SALARY) {
            System.out.println("⚠ Salary exceeds max limit for interns. Setting to " + MAX_SALARY);
            return MAX_SALARY;
        }
        return salary;
    }

    @Override
    public void setSalary(double salary) {
        if (salary > MAX_SALARY) {
            System.out.println("⚠ Salary exceeds max limit for interns. Keeping salary at " + MAX_SALARY);
            super.setSalary(MAX_SALARY);
        } else {
            super.setSalary(salary);
        }
    }
}

