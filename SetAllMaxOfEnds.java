package com.codegnan.patterns;

import java.util.Scanner;

public class SetAllMaxOfEnds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int[] marks = new int[3];
		        System.out.println("Enter marks of 3 tests:");
		        for (int i = 0; i < 3; i++) {
		            marks[i] = sc.nextInt();
		        }

		        // Find max of first and last
		        int max = (marks[0] > marks[2]) ? marks[0] : marks[2];

		        // Set all elements to max
		        for (int i = 0; i < 3; i++) {
		            marks[i] = max;
		        }

		        // Print result
		        System.out.print("Updated marks: [");
		        for (int i = 0; i < 3; i++) {
		            System.out.print(marks[i]);
		            if (i < 2) System.out.print(", ");
		        }
		        System.out.println("]");

		        sc.close();
		    }
		}

	


