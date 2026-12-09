package ggs;

import java.util.Scanner;

public class GGs {
	 
	 
	public static double summme(int n) {
	    
		if (n == 0)
		 return 0;
	    else
		 return  n + summme(n - 1);
		}
		  public static void main(String[] args) {
			  
					Scanner scanner = new Scanner(System.in);
					System.out.println("Enter n:");
					int eingabe = scanner.nextInt();	
					System.out.println(summme(eingabe));
		  }}
		


