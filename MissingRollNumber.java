package com.codegnan.patterns;

import java.util.Scanner;

public class MissingRollNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        // Input array size
		        System.out.print("Enter number of elements: ");
		        int n = sc.nextInt();

		        int[] arr = new int[n];
		        System.out.println("Enter roll numbers:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        // Find missing number using sum formula
		        int min = arr[0];
		        int max = arr[0];

		        // Find smallest and largest number in the array
		        for (int num : arr) {
		            if (num < min) min = num;
		            if (num > max) max = num;
		        }

		        // Expected sum of full sequence
		        int expectedSum = (max * (max + 1) / 2) - ((min - 1) * min / 2);

		        // Actual sum of given numbers
		        int actualSum = 0;
		        for (int num : arr) {
		            actualSum += num;
		        }

		        int missing = expectedSum - actualSum;

		        System.out.println("Missing number: " + missing);

		        sc.close();
		    }
		}

	


