package com.codegnan.patterns;

import java.util.Scanner;

public class FirstAndLastRollNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter number of roll numbers: ");
		        int n = sc.nextInt();

		        int[] rolls = new int[n];
		        System.out.println("Enter the roll numbers:");
		        for (int i = 0; i < n; i++) {
		            rolls[i] = sc.nextInt();
		        }

		        int[] result = { rolls[0], rolls[n - 1] };

		        System.out.print("First and last roll numbers: [");
		        for (int i = 0; i < result.length; i++) {
		            System.out.print(result[i]);
		            if (i < result.length - 1) System.out.print(", ");
		        }
		        System.out.println("]");

		        sc.close();
		    }
		}

	


