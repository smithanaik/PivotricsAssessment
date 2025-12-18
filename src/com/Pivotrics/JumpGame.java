package com.Pivotrics;

import java.util.Scanner;

public class JumpGame {
	    public int jump(int[] nums) {

	        int jumps = 0;
	        int currentEnd = 0;
	        int maxReach = 0;

	        for (int i = 0; i < nums.length - 1; i++) {
	        	maxReach= Math.max(maxReach, i + nums[i]);

	            if (i == currentEnd) {
	                jumps++;
	                currentEnd = maxReach;
	            }
	        }
	        return jumps;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of elements: ");
	        int n = sc.nextInt();
	        int[] nums = new int[n];
	        
	        System.out.println("Enter array elements:");
	        for (int i = 0; i < n; i++) {
	            nums[i] = sc.nextInt();
	        }

	        JumpGame jg = new JumpGame();
	        int result = jg.jump(nums);

	        System.out.println("Minimum jumps: " + result);
	    }
	}

