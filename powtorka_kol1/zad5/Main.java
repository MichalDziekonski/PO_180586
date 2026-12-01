package zad5;

public class Main {
    static void main(String[] args) {
        Developer o1 = new Developer(2000);
        Manager o2 = new Manager(2500, 1000);

        System.out.println("Developer: " + o1.calculateSalary());
        System.out.println("Manager: " + o2.calculateSalary());
    }
}
