package aplication;

import java.util.Locale;
import java.util.Scanner;

public class Exercicio_5 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int N1, N2;
		double V1, V2, total;

		N1 = sc.nextInt();
		V1 = sc.nextDouble();
		
		N2 = sc.nextInt();
		V2 = sc.nextDouble();
		
		total = N1 * V1 + N2 * V2;
		
		System.out.printf("Valor a pagar: %.2f\n", total);
		
		sc.close();

	}

}
