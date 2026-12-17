import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);
        Employee EmployeeVictor = new Employee();

        EmployeeVictor.name = "Victor";
        EmployeeVictor.age = 20;
        EmployeeVictor.isExperienced = false;

        System.out.println(EmployeeVictor.name);
        System.out.println(EmployeeVictor.age);
        if(EmployeeVictor.isExperienced){
            System.out.println("YES");
        }else System.out.println("NO");
        EmployeeVictor.toWork();

        Employee EmployeeMari = new Employee("Mari", 35 , true);

        System.out.println(EmployeeMari.name);
        System.out.println(EmployeeMari.age);
        if(EmployeeMari.isExperienced){
            System.out.println("YES");
        }else System.out.println("NO");
        EmployeeMari.toWork();

        Employee EmployeeNuray = new Employee("Nuray", 37);

        System.out.println(EmployeeNuray.name);
        System.out.println(EmployeeNuray.age);
        if(EmployeeNuray.isExperienced){
            System.out.println("YES");
        }else System.out.println("NO");
        EmployeeNuray.toWork();
    }
}