public class Employee implements Comparable<Employee> {
    private String name;
    private String position;
    private double salary;
    private double bonus;

    public Employee(String name, String position, double salary, double bonus) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.bonus = bonus;
    }

    public String getName() {
        return name;
    }

    public double getTotalIncome() {
        return salary + bonus;
    }

    @Override
    public int compareTo(Employee other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return name + ", " + position + ", доход: " + getTotalIncome();
    }
}
