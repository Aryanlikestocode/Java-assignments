abstract class Employee2 {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double ratePerHour;

    PartTimeEmployee(String name, int id, int hoursWorked, double ratePerHour) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee ft = new FullTimeEmployee("Amit", 1, 50000);
        Employee pt = new PartTimeEmployee("Rina", 2, 80, 200);
        System.out.println("Full-time salary: " + ft.calculateSalary());
        System.out.println("Part-time salary: " + pt.calculateSalary());
    }
}
