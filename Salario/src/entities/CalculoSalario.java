package entities;

public class CalculoSalario {

	public String name;
	public double GrossSalary;
	public double tax;
	
	public double NetSalary() {
		return GrossSalary - tax;
	}
	public void IncreaseSalary(double percentage) {
		this.GrossSalary =  (GrossSalary * (percentage/100)) + GrossSalary;
	}
	public String toString() {
		return name + ", $ " + NetSalary();
	}
	 
}
