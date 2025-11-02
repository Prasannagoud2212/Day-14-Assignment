package com.codegnan.patterns;

import java.util.Scanner;

public class FloydsTriangleLetters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter number of rows: ");
		        int n = sc.nextInt();

		        char ch = 'A'; // Starting letter

		        for (int i = 1; i <= n; i++) {
		            for (int j = 1; j <= i; j++) {
		                System.out.print(ch);
		                ch++; // Move to next letter
		            }
		            System.out.println(); // Move to next line
		        }

		        sc.close();
		    }
		}
		

	


