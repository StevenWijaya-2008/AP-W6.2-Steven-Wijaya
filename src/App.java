class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    public String getRole() {
        return "Employee";
    }

    public void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.println("Salary: " + calculateSalary());
        System.out.println();
    }
}

class Manager extends Employee {
    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 2000000;
    }

    @Override
    public String getRole() {
        return "Manager"; 
    }
}

class Programmer extends Employee {
    public Programmer(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 1000000;
    }

    @Override
    public String getRole() {
        return "Programmer";
    }
}

class Intern extends Employee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary() {
        return baseSalary + 300000;
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}

public class App {
    public static void main(String[] args) {
        Employee[] employees = {
            new Manager("Alya", 5000000),
            new Programmer("Budi", 4000000),
            new Programmer("Citra", 4500000),
            new Intern("Dina", 2000000)
        };

        double totalPayroll = 0;

        for (Employee emp : employees) {
            emp.printInfo();
            totalPayroll += emp.calculateSalary();
        }

        System.out.printf("Total Payroll: %.1f\n", totalPayroll);
    }
}