package com.Pivotrics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SortCharacterbyfrequency {
	public String frequencySort(String s) {

		Map<Character, Integer> frequencyMap = new HashMap<>();
		for (char ch : s.toCharArray()) {
			frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
		}

		List<Character> chars = new ArrayList<>(frequencyMap.keySet());
		chars.sort((a, b) -> frequencyMap.get(b) - frequencyMap.get(a));

		StringBuilder result = new StringBuilder();
		for (char c : chars) {
			int count = frequencyMap.get(c);
			for (int i = 0; i < count; i++) {
				result.append(c);
			}
		}
		return result.toString();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the string: ");
		String s = sc.nextLine();

		SortCharacterbyfrequency sort = new SortCharacterbyfrequency();
		String output = sort.frequencySort(s);

		System.out.println("Output: " + output);
	}
}
