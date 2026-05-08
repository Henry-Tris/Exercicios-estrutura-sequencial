package aplication;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio_4 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner (System.in);
		
		int F;
		double H, S, Salary;
		
		F = sc.nextInt();
		H = sc.nextDouble();
		S = sc.nextDouble();
		
		Salary = H * S;
		
		System.out.printf("NUMBER= %d\n", F);
		System.out.printf("SALARY= %.2f\n", Salary);
		
		sc.close();
		
		

	}

}
