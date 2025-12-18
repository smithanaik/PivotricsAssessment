package com.Pivotrics;

public class ProductsOfArrayExceptSelf {

	public static int[] productExceptSelf(int[] arr) {
		int n = arr.length;
		int[] prefProduct = new int[n];
		int[] suffProduct = new int[n];
		int[] res = new int[n];

		prefProduct[0] = 1;
		for (int i = 1; i < n; i++)
			prefProduct[i] = arr[i - 1] * prefProduct[i - 1];

		suffProduct[n - 1] = 1;
		for (int j = n - 2; j >= 0; j--)
			suffProduct[j] = arr[j + 1] * suffProduct[j + 1];

		for (int i = 0; i < n; i++)
			res[i] = prefProduct[i] * suffProduct[i];

		return res;
	}

	public static void main(String[] args) {
		int[] arr = { -1, 0, 1, 2, 3 };
		int[] res = productExceptSelf(arr);

		for (int result : res) {
			System.out.print(result + " ");
		}
	}
}
