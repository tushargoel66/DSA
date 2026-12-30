package com.dsa.dsa.dynamic_programming.knapsack_0_1;

import java.util.Arrays;

import junit.framework.Assert;

public class Knapsack_0_1_Top_Down {
	
	private static int memory[][];
	
	private static int knapsack(int []values, int[] weights, int n, int capacity) {
		
		for(int i=0 ; i <= n ; i++) {
			for(int j=0 ; j <= capacity ; j++) {
				if(i ==0 || j == 0) {
					memory[i][j] = 0;
				} else if(weights[i-1] <= j) {
					memory[i][j] = Math.max(values[i-1] + memory[i-1][j - weights[i-1]],
							memory[i-1][j]);
				} else {
					memory[i][j] = memory[i-1][j];
				}
			}
		}
		
		return memory[n][capacity];
		
		
	}
	
	public static void main(String[] args) {
		int n = 3;
        int capacity = 50;
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        memory = new int[n+1][capacity+1];
        
        
        int maxProfit = knapsack(values, weights, n, capacity);
        System.out.println("Max Profit: "+maxProfit);
        Assert.assertEquals(maxProfit, 220);

	}
}
