package com.codegnan.patterns;

import java.util.Scanner;

public class ExtendsArrayKeepLast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter size of original array: ");
		        int n = sc.nextInt();

		        int[] arr = new int[n];
		        System.out.println("Enter array elements:");
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        // Create new array double the size
		        int[] newArr = new int[2 * n];

		        // Set last element of new array = last element of original
		        newArr[newArr.length - 1] = arr[arr.length - 1];

		        // Print result
		        System.out.print("Extended array: [");
		        for (int i = 0; i < newArr.length; i++) {
		            System.out.print(newArr[i]);
		            if (i < newArr.length - 1) System.out.print(", ");
		        }
		        System.out.println("]");

		        sc.close();
		    }
		}

	


