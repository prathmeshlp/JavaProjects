package com.patterns;

public class Diamond {

	public static void main(String[] args) {

		int n = 3;

		for (int i = 1; i <= n; i++) {

//			System.out.print("* ");

			for (int j = i; j <= n; j++) {

				System.out.print("* ");
			}

			System.out.println(" ");
		}

	}

}
