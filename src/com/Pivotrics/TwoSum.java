package com.Pivotrics;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSum {
	public static int[] twoSum(int[] nums, int target) {
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < nums.length; i++) {
			int complement = target - nums[i];

			if (map.containsKey(complement)) {
				int index1 = map.get(complement);
				int index2 = i;

				return new int[] { Math.min(index1, index2), Math.max(index1, index2) };
			}
			map.put(nums[i], i);
		}
		return new int[] {};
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

		System.out.print("Enter the target: ");
		int target = sc.nextInt();

		int[] result = twoSum(nums, target);

		System.out.println("Output: [" + result[0] + ", " + result[1] + "]");
	}
}
