import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        Employee EmployeeVictor = new Employee("name",67);

        System.out.println(Employee.getCount());
        EmployeeVictor.setName("Victor");

        Employee EmployeeMari = new Employee();
        System.out.println(Employee.getCount());
    }
}