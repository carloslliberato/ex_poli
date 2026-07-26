package program;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        List<Employee> lista = new ArrayList<>();
        
        System.out.print("Enter the number of employees: ");
        int count = input.nextInt();

        for (int i = 1; i <= count; i++) {
            System.out.println("Employee " + i + " data: ");
            System.out.print("Outsourced? (y/n): ");
            char c = input.next().charAt(0);
            System.out.print("Name: ");
            input.nextLine();
            String name = input.nextLine();
            System.out.print("Hours: ");
            int hours = input.nextInt();
            System.out.print("Value Per Hour: ");
            double valuePerHour = input.nextDouble();

            if(c == 'y'){
                System.out.print("Addicional charge: ");
                double additionalCharge = input.nextDouble();
                lista.add(new OutsourcedEmployee(name, hours, valuePerHour, additionalCharge));
            }else{
                lista.add(new Employee(name, hours, valuePerHour));                
            }
        }

        System.out.println();
        System.out.println("PAYMENTS:");
        for(Employee emp : lista){
            System.out.println(emp.getName() + " - $ " + String.format("%.2f", emp.payment()));
        }

        input.close();
    }
}
