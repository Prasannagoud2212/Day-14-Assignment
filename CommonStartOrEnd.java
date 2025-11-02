package com.codegnan.patterns;

import java.util.Scanner;

public class CommonStartOrEnd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        // First route
		        System.out.print("Enter number of stops in route A: ");
		        int n1 = sc.nextInt();
		        int[] a = new int[n1];
		        System.out.println("Enter stops for route A:");
		        for (int i = 0; i < n1; i++) {
		            a[i] = sc.nextInt();
		        }

		        // Second route
		        System.out.print("Enter number of stops in route B: ");
		        int n2 = sc.nextInt();
		        int[] b = new int[n2];
		        System.out.println("Enter stops for route B:");
		        for (int i = 0; i < n2; i++) {
		            b[i] = sc.nextInt();
		        }

		        // Check same start or end
		        boolean result = (a[0] == b[0]) || (a[a.length - 1] == b[b.length - 1]);

		        System.out.println(result);

		        sc.close();
		    }
		}

	


