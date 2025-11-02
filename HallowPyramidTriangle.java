package com.codegnan.patterns;

import java.util.Scanner;

public class HallowPyramidTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter number of rows: ");
		        int n = sc.nextInt();

		        for (int i = 1; i <= n; i++) {
		            // Print spaces before stars
		            for (int j = i; j < n; j++) {
		                System.out.print(" ");
		            }

		            // Print stars and hollow space
		            for (int j = 1; j <= (2 * i - 1); j++) {
		                // Stars at borders and bottom
		                if (j == 1 || j == (2 * i - 1) || i == n) {
		                    System.out.print("*");
		                } else {
		                    System.out.print(" ");
		                }
		            }

		            System.out.println();
		        }

		        sc.close();
		    }
		}

	


