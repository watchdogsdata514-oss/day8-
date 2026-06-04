class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void work() {
        System.out.println(name + " is working as a regular employee.");
    }

    void getSalaryDetails() {
        System.out.println("Salary of " + name + " is: " + salary);
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    @Override
    void work() {
        System.out.println(name + " is managing the team.");
    }

    @Override
    void getSalaryDetails() {
        System.out.println("Salary of Manager " + name + " is: " + (salary + bonus) + " (including bonus)");
    }
}

class Developer extends Employee {
    String technology;

    Developer(String name, double salary, String technology) {
        super(name, salary);
        this.technology = technology;
    }

    @Override
    void work() {
        System.out.println(name + " is coding in " + technology + ".");
    }

    @Override
    void getSalaryDetails() {
        System.out.println("Salary of Developer " + name + " is: " + salary);
    }
}

public class overrideEx {
    public static void main(String[] args) {
        Employee emp = new Employee("Rohan", 50000);
        emp.work();
        emp.getSalaryDetails();

        System.out.println();

        Employee mgr = new Manager("Amit", 85000, 15000);
        mgr.work();
        mgr.getSalaryDetails();

        System.out.println();

        Employee dev = new Developer("Neha", 70000, "Java");
        dev.work();
        dev.getSalaryDetails();
    }
}
