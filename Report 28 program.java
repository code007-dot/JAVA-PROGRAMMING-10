class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void showDetails() {
        System.out.println("Name: " + name + ", Salary: " + salary + " BDT");
    }

    public static void main(String[] args) {
        Manager m = new Manager("Rahim", 50000, "IT");
        Developer d = new Developer("Karim", 35000, "Java");

        m.showManager();
        d.showDeveloper();
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    void showManager() {
        showDetails();
        System.out.println("Role: Manager, Department: " + department);
    }
}

class Developer extends Employee {
    String language;

    Developer(String name, double salary, String language) {
        super(name, salary);
        this.language = language;
    }

    void showDeveloper() {
        showDetails();
        System.out.println("Role: Developer, Language: " + language);
    }
}
