import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        try (Scanner scanner = new Scanner(new File("input.txt"))) {
            while (scanner.hasNext()) {
                String name = scanner.next();
                String position = scanner.next();
                double salary = scanner.nextDouble();
                double bonus = scanner.nextDouble();
                employees.add(new Employee(name, position, salary, bonus));
            }
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        Collections.sort(employees);

        try (PrintWriter writer = new PrintWriter(new File("output.txt"))) {
            for (Employee e : employees) {
                writer.println(e);
            }
        } catch (Exception e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }

        System.out.println("Готово! Отсортированные данные записаны в output.txt");
    }
}
