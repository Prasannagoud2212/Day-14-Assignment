package com.codegnan.patterns;

import java.util.Scanner;

public class DiamondHallowPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter number of rows: ");
		        int n = sc.nextInt(); // Half of the diamond height

		        // Upper part of diamond
		        for (int i = 1; i <= n; i++) {
		            for (int j = i; j < n; j++) {
		                System.out.print(" "); // Leading spaces
		            }
		            for (int j = 1; j <= (2 * i - 1); j++) {
		                if (j == 1 || j == (2 * i - 1))
		                    System.out.print("*");
		                else
		                    System.out.print(" ");
		            }
		            System.out.println();
		        }

		        // Lower part of diamond
		        for (int i = n - 1; i >= 1; i--) {
		            for (int j = n; j > i; j--) {
		                System.out.print(" ");
		            }
		            for (int j = 1; j <= (2 * i - 1); j++) {
		                if (j == 1 || j == (2 * i - 1))
		                    System.out.print("*");
		                else
		                    System.out.print(" ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}

	


