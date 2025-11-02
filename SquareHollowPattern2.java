package com.codegnan.patterns;

import java.util.Scanner;

public class SquareHollowPattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int n = sc.nextInt();  // Input size of square

		        for (int i = 1; i <= n; i++) {
		            for (int j = 1; j <= n; j++) {
		                // Print * in first/last row or first/last column
		                if (i == 1 || i == n || j == 1 || j == n) {
		                    System.out.print("* ");
		                } else {
		                    System.out.print("  "); // Two spaces for hollow part
		                }
		            }
		            System.out.println(); // Move to next line
		        }
		        sc.close();
		    }
		}