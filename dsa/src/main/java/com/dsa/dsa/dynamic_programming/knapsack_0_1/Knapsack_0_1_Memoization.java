package com.dsa.dsa.dynamic_programming.knapsack_0_1;

import java.util.Arrays;

public class Knapsack_0_1_Memoization {
	
	private static int memory[][];
	
	private static int knapsack(int []values, int[] weights, int n, int capacity) {
		
		if(n == 0 || capacity == 0) {
			return 0;
		}
		
		if(memory[n][capacity] != -1){
			return memory[n][capacity];
		}
		
		if(weights[n-1] <= capacity) {
			memory[n][capacity] = Math.max(values[n-1] + knapsack(values, weights, n-1, capacity - weights[n-1]),
					knapsack(values, weights, n-1, capacity));
			return memory[n][capacity];
		} else {
			memory[n][capacity] = knapsack(values, weights, n-1, capacity);
			return memory[n][capacity];
		}
		
	}
	
	private static void preFill(int memory[][]) {
		for(int row[] : memory)
			Arrays.fill(row, -1);
	}
	
	public static void main(String[] args) {
		int n = 3;
        int capacity = 50;
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        memory = new int[n+1][capacity+1];
        
        preFill(memory);
        
        int maxProfit = knapsack(values, weights, n, capacity);
        System.out.println("Max Profit: "+maxProfit);
        assert maxProfit == 220;

	}
}
