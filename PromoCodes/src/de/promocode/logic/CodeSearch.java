package de.promocode.logic;

import java.util.Random;
import java.util.Scanner;
public class CodeSearch {

	
		
			
			
			public static final String NOT_FOUND = null;

			public static long[] getSortedList(int laenge, long min, long max) {
				Random rand = new Random(111111);
				long[] zahlenliste = new long[laenge];
				long naechsteZahl = min;
				
				int pos = -1;
				int rechts = zahlenliste.length-1;
				int links = 0;
				int mitte; 


				Scanner scanner = new Scanner(System.in);
				System.out.println("Was ist der Suchwert?");

				if(scanner.hasNextLine()) {
					int suchwert = scanner.nextInt();
				}  

			
			
				
			while (links <= rechts) {
				mitte = (links + rechts)/2;
			
				if (zahlenliste[mitte] == suchwert) {
		pos = mitte;
		break;
				}
				if (suchwert > zahlenliste[mitte]) {
					links = mitte + 1;
				}
					else {
						rechts = mitte - 1;
				}
			
				}
System.out.print(pos);
			
			
			
			
				return zahlenliste;}

			public static String findPromoCode(long[] listCodes, long code) {
			
				return null;
			}}


