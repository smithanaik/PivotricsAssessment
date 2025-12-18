package com.Pivotrics;

import java.util.Scanner;

public final class AddTwoNumbers {
	static class Add {
		int val;
		Add next;

		Add(int val) {
			this.val = val;
			this.next = null;
		}
	}

	public static Add addTwoNumbers(Add l1, Add l2) {

		Add dummy = new Add(0);
		Add current = dummy;
		int carry = 0;

		while (l1 != null || l2 != null || carry != 0) {

			int sum = carry;

			if (l1 != null) {
				sum += l1.val;
				l1 = l1.next;
			}

			if (l2 != null) {
				sum += l2.val;
				l2 = l2.next;
			}

			carry = sum / 10;
			current.next = new Add(sum % 10);
			current = current.next;
		}
		return dummy.next;
	}

	public static Add createList(int n, Scanner sc) {
		Add dummy = new Add(0);
		Add current = dummy;

		for (int i = 0; i < n; i++) {
			current.next = new Add(sc.nextInt());
			current = current.next;
		}
		return dummy.next;
	}

	public static void printList(Add head) {
		while (head != null) {
			System.out.print(head.val + " ");
			head = head.next;
		}
		System.out.println();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter length of l1: ");
		int n1 = sc.nextInt();
		System.out.println("Enter elements of l1:");
		Add l1 = createList(n1, sc);

		System.out.print("Enter length of l2: ");
		int n2 = sc.nextInt();
		System.out.println("Enter elements of l2:");
		Add l2 = createList(n2, sc);

		Add result = addTwoNumbers(l1, l2);

		System.out.print("Output: ");
		printList(result);
	}
}
