package com.codegnan.patterns;

import java.util.Scanner;

public class SecondHighestScore {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter number of players: ");
		        int n = sc.nextInt();

		        int[] scores = new int[n];
		        System.out.println("Enter runs scored by each player:");
		        for (int i = 0; i < n; i++) {
		            scores[i] = sc.nextInt();
		        }

		        // Initialize variables
		        int highest = Integer.MIN_VALUE;
		        int secondHighest = Integer.MIN_VALUE;

		        // Find highest and second highest
		        for (int score : scores) {
		            if (score > highest) {
		                secondHighest = highest;
		                highest = score;
		            } else if (score > secondHighest && score < highest) {
		                secondHighest = score;
		            }
		        }

		        System.out.println("Second highest score: " + secondHighest);

		        sc.close();
		    }
		}

	


