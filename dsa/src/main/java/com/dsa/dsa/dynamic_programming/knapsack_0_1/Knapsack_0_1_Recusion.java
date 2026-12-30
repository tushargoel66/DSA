package com.dsa.dsa.dynamic_programming.knapsack_0_1;

public class Knapsack_0_1_Recusion {
	
	private static int knapsack(int []values, int[] weights, int n, int capacity) {
		
		if(n == 0 || capacity == 0) {
			return 0;
		}
		
		if(weights[n-1] <= capacity) {
			return Math.max(values[n-1] + knapsack(values, weights, n-1, capacity - weights[n-1]),
					knapsack(values, weights, n-1, capacity));
		} else {
			return knapsack(values, weights, n-1, capacity);
		}
		
	}
	
	public static void main(String[] args) {
		int n = 3;
        int capacity = 50;
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        
        int maxProfit = knapsack(values, weights, n, capacity);
        System.out.println("Max Profit: "+maxProfit);
        assert maxProfit == 220;

	}
}
