// FELIPE GUEDES
// CALCULO DO SALARIO SUBTRAINDO COM A TAXA, E COLOCANDO A FUNÇÃO DE INCREMENTO DO SALARIO.
package aplicatioon;

import java.util.Locale;
import java.util.Scanner;

import entities.CalculoSalario;

public class Salario {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		CalculoSalario salario = new CalculoSalario();
		System.out.println("Name: ");
		salario.name = sc.nextLine();
		System.out.println("Gross salary: ");
		salario.GrossSalary = sc.nextDouble();
		System.out.println("Tax: ");
		salario.tax = sc.nextDouble();
		
		System.out.println("Employee: " + salario);
		
		System.out.println();
		System.out.println("Which percentage to increase salary: ");
		double percentage = sc.nextDouble();
		salario.IncreaseSalary(percentage);
		
		System.out.println("Update Data: " + salario);
		
		sc.close();

	}

}
