package zad5;

public class Developer extends Employee {
    private double salary;

    public Developer(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public double calculateSalary() {
        return getSalary();
    }
}
