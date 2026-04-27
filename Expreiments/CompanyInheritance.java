package Expreiments;

// 1. BASE CLASS
class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void showDetails() {
        System.out.println("ID: " + id + " | Name: " + name);
    }
}

// 2. SINGLE INHERITANCE (Employee -> Manager)
class Manager extends Employee {
    String department;

    Manager(String name, int id, String dept) {
        super(name, id); // Passing data to Employee constructor
        this.department = dept;
    }

    void manage() {
        System.out.println(name + " is managing the " + department + " department.");
    }
}

// 3. MULTILEVEL INHERITANCE (Employee -> Manager -> Executive)
class Executive extends Manager {
    double stockOptions;

    Executive(String name, int id, String dept, double stocks) {
        super(name, id, dept); // Passing data to Manager constructor
        this.stockOptions = stocks;
    }

    void signContracts() {
        System.out.println("Executive " + name + " is signing contracts with " + stockOptions + " stocks.");
    }
}

// 4. HIERARCHICAL INHERITANCE (Employee -> Developer & Employee -> Designer)
class Developer extends Employee {
    String language;

    Developer(String name, int id, String lang) {
        super(name, id);
        this.language = lang;
    }

    void code() {
        System.out.println(name + " is writing logic in " + language);
    }
}

class Designer extends Employee {
    String tool;

    Designer(String name, int id, String tool) {
        super(name, id);
        this.tool = tool;
    }

    void design() {
        System.out.println(name + " is creating layouts using " + tool);
    }
}

// DRIVER CLASS
public class CompanyInheritance {
    public static void main(String[] args) {
        System.out.println("--- Inheritance Showcase ---");

        // Testing Multilevel: Executive has access to Manager and Employee methods
        Executive exec = new Executive("Daksh", 1001, "AI Ops", 5000);
        exec.showDetails();   // From Employee
        exec.manage();        // From Manager
        exec.signContracts(); // From Executive

        System.out.println("\n--- Hierarchical Branches ---");

        // Testing Hierarchical: Developer and Designer both use Employee logic
        Developer dev = new Developer("Suresh", 1002, "Java");
        Designer des = new Designer("Manav", 1003, "Figma");

        dev.code();
        des.design();
    }
}