package com.codegnan.patterns;

import java.util.Scanner;

public class MiddleValuesOfTwoGroup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int[] a = new int[3];
		        int[] b = new int[3];

		        System.out.println("Enter 3 roll numbers for section A:");
		        for (int i = 0; i < 3; i++) {
		            a[i] = sc.nextInt();
		        }

		        System.out.println("Enter 3 roll numbers for section B:");
		        for (int i = 0; i < 3; i++) {
		            b[i] = sc.nextInt();
		        }

		        // Take middle elements
		        int[] result = { a[1], b[1] };

		        // Print result
		        System.out.print("Middle roll numbers: [");
		        for (int i = 0; i < result.length; i++) {
		            System.out.print(result[i]);
		            if (i < result.length - 1) System.out.print(", ");
		        }
		        System.out.println("]");

		        sc.close();
		    }
		}

	


