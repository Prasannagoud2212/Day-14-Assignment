package com.codegnan.patterns;

import java.util.Scanner;

public class RotateStudentIdsLeft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        // Input size of array
		        System.out.print("Enter number of student IDs: ");
		        int n = sc.nextInt();

		        int[] ids = new int[n];
		        System.out.println("Enter student IDs:");
		        for (int i = 0; i < n; i++) {
		            ids[i] = sc.nextInt();
		        }

		        // Store first element
		        int first = ids[0];

		        // Shift elements left
		        for (int i = 0; i < n - 1; i++) {
		            ids[i] = ids[i + 1];
		        }

		        // Place first element at the end
		        ids[n - 1] = first;

		        // Display rotated array
		        System.out.print("Rotated IDs: [");
		        for (int i = 0; i < n; i++) {
		            System.out.print(ids[i]);
		            if (i < n - 1) System.out.print(", ");
		        }
		        System.out.println("]");

		        sc.close();
		    }
		}

	


