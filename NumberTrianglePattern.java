package com.codegnan.patterns;

import java.util.Scanner;

public class NumberTrianglePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter number of rows: ");
		        int n = sc.nextInt();

		        for (int i = 1; i <= n; i++) {
		            // Print leading spaces
		            for (int j = i; j < n; j++) {
		                System.out.print(" ");
		            }

		            // Print numbers
		            for (int j = 1; j <= i; j++) {
		                System.out.print(i + " ");
		            }

		            System.out.println(); // Move to next line
		        }

		        sc.close();
		    }
		}

	


