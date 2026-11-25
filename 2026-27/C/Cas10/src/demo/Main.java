package demo;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int duzina = sc.nextInt();
		
		int[] niz = new int[duzina];
		
		for(int i = 0; i < niz.length; i++) {
			niz[i] = sc.nextInt();
		}
		
		sc.close();
		
		for(int i = 0; i < niz.length; i++) {
			if(niz[i] % 2 == 0) {
				niz[i] = niz[i] * 2;
			} 
			else {
				niz[i] = niz[i] + 3;
			}
		}
		
		for(int i = 0; i < niz.length; i++) {
			System.out.print(niz[i] + " ");
		}
	}
}
