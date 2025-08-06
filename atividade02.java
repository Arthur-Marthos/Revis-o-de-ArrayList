package atividadesArrayList;

import java.util.Scanner;

import java.util.ArrayList;

public class atividade02 {
public static void main(String[] args) {
	Scanner ler = new Scanner (System.in);
	
	ArrayList <Integer> numeros = new ArrayList<>();
	int i = 0;
	int num;

	do {
		
		i++;
		System.out.println("Me informe o " +i+ "º número");
		num = ler.nextInt();
		numeros.add(num);

		
	}while (num != 0);
	
	for (int j = 0; j < numeros.size(); j++) {
        int n = numeros.get(j);
        if (n % 2 == 0) {
            System.out.println("O " + (j + 1) + "º número é par: " + n);
        }
}
	ler.close();
}
}