package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many employee will be registered? ");
		int n = sc.nextInt();
		List<Employee> list = new ArrayList<>();
		
		
		for (int i =0; i<n; i++) {
			System.out.println("\nEmployee #"+(i+1)+":");
			System.out.print("Id: ");
			Integer id = sc.nextInt();
			 while (hasId(list, id)) {
				System.out.println("ID already registered, try again");
				id = sc.nextInt();
			 }
			 sc.nextLine();
			 
			System.out.print("Name: ");
			String name = sc.nextLine();
			
			System.out.print("Salary: ");
			double salary = sc.nextDouble();
			
			Employee employee = new Employee(id, name, salary);
			list.add(employee);
		}
		
		System.out.print("\nEnter the employee id that will have salary increase: ");
		int salaryId = sc.nextInt();
		
		Employee employee = list.stream().filter(x -> x.getId() == salaryId).findFirst().orElse(null);
		
		if (employee == null) {
			System.out.println("This id mot exist!");
		}
		else {
			System.out.print("Enter the percentage: ");
			double percentage = sc.nextDouble();
			employee.increaseSalary(percentage);
		}
		System.out.println("\nList of employee:");
		for (Employee e: list) {
			System.out.println(e);
		}
		
		sc.close();
	}
	
	public static boolean hasId(List<Employee> list, int id) {
        Employee employee = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return employee != null;
}
}
