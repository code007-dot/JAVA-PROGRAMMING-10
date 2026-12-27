abstract class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    abstract double calculateSalary();

    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Rahim", 30000);
        Employee e2 = new PartTimeEmployee("Karim", 40, 250);

        System.out.println(e1.name + " (Full-Time) Salary: " + e1.calculateSalary() + " BDT");
        System.out.println(e2.name + " (Part-Time) Salary: " + e2.calculateSalary() + " BDT");
    }
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hours;
    double hourlyRate;

    PartTimeEmployee(String name, int hours, double hourlyRate) {
        super(name);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    double calculateSalary() {
        return hours * hourlyRate;
    }
}
