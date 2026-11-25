package string;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		/*
		 * Scanner sc = new Scanner(System.in);
		 * 
		 * String s = sc.nextLine();
		 * 
		 * String[] rijeci = s.split(" ");
		 * 
		 * for(int i = 0; i < rijeci.length; i++) { System.out.println(rijeci[i]); }
		 */
		
		Scanner sc = new Scanner(System.in);
		
		int[] niz = new int[sc.nextInt()];
		
		for(int i = 0; i < niz.length; i++) {
			niz[i] = sc.nextInt();
		}
		
		sc.close();
		
		int suma = 0;
		for(int i = 0; i < niz.length; i++) {
			suma = suma + niz[i];
		}
		
		int[] noviNiz = new int[suma];
		int lokacija = 0;
		
		for(int i = 0; i < niz.length; i++) {
			for(int j = 0; j < niz[i]; j++) {
				noviNiz[lokacija] = niz[i];
				lokacija = lokacija + 1;
			}
		}
		
		for(int i = 0; i < noviNiz.length; i++) {
			System.out.print(noviNiz[i] + " ");
		}
		System.out.println();
		
		
		
	}
}
