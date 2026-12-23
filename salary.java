
class Employee {
    private String name;
    private String id;
    private double salary;

    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }
}

class Developer extends Employee {
    double allowance;

    Developer(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        this.allowance = allowance;
    }
}

class JavaDeveloper extends Developer {
    String skill;
    double bonus;

    JavaDeveloper(String name, String id, double salary,
                  double allowance, String skill, double bonus) {
        super(name, id, salary, allowance);
        this.skill = skill;
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Java Developer");
        System.out.println("Basic Salary: " + getSalary());
        System.out.println("Technical Allowance: " + allowance);
        System.out.println("Skill Level: " + skill);
        System.out.println("Java Bonus: " + bonus);
        System.out.println("Total Salary: " +
                (getSalary() + allowance + bonus));
    }
}

class PythonDeveloper extends Developer {
    double bonus;

    PythonDeveloper(String name, String id, double salary,
                    double allowance, double bonus) {
        super(name, id, salary, allowance);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Python Developer");
        System.out.println("Basic Salary: " + getSalary());
        System.out.println("Technical Allowance: " + allowance);
        System.out.println("Python Bonus: " + bonus);
        System.out.println("Total Salary: " +
                (getSalary() + allowance + bonus));
    }
}

class Manager extends Employee {
    double managementAllowance;

    Manager(String name, String id, double salary, double allowance) {
        super(name, id, salary);
        managementAllowance = allowance;
    }

    void display() {
        System.out.println("Employee Name: " + getName());
        System.out.println("Employee ID: " + getId());
        System.out.println("Role: Manager");
        System.out.println("Basic Salary: " + getSalary());
        System.out.println("Management Allowance: " + managementAllowance);
        System.out.println("Total Salary: " +
                (getSalary() + managementAllowance));
    }
}

public class salary{
    public static void main(String[] args) {

        JavaDeveloper j = new JavaDeveloper(
            "Renuga", "EMP101", 30000, 5000, "Advanced", 3000
        );

        j.display();

        System.out.println();

        PythonDeveloper p = new PythonDeveloper(
            "Sureka", "EMP102", 25000, 4000, 2000
        );

        p.display();

        System.out.println();

        Manager m = new Manager(
            "Devi", "EMP103", 40000, 10000
        );

        m.display();
    }
}
