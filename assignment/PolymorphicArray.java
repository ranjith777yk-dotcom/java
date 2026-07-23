class Employee {

    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {

    @Override
    void work() {
        System.out.println("Manager manages the team");
    }
}

class Developer extends Employee {

    @Override
    void work() {
        System.out.println("Developer writes code");
    }
}

class Tester extends Employee {

    @Override
    void work() {
        System.out.println("Tester tests the software");
    }
}

public class PolymorphicArray {

    public static void main(String[] args) {

        Employee employees[] = {
            new Manager(),
            new Developer(),
            new Tester()
        };

        for (Employee e : employees) {
            e.work();
        }
    }
} 
    
