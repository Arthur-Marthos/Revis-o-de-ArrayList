package atividadesArrayList;

import java.util.Scanner;

import java.util.ArrayList;

public class atividade01 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i = 0;
		int num;
		int contador = 0;
		ArrayList<Integer> numeros = new ArrayList<>();
		do {
			i++;
			System.out.println("Informe o" + i + "º número");
			num = ler.nextInt();
			numeros.add(num);
		}while (num != 0);
		ler.close();
		for (int n : numeros) {
			contador ++;
			System.out.println("O " + contador+ " número é: " + n);
		}
	}
}