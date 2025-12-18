package com.Pivotrics;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestSubstring {
	public int Substring(String str) {

		Set<Character> set = new HashSet<>();
		int left = 0, maxLength = 0;

		for (int right = 0; right < str.length(); right++) {
			char c = str.charAt(right);

			while (set.contains(c)) {
				set.remove(str.charAt(left));
				left++;
			}

			set.add(c);
			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the string: ");
		String s = sc.nextLine();

		LongestSubstring lss = new LongestSubstring();
		int result = lss.Substring(s);

		System.out.println("Output: " + result);
	}
}
