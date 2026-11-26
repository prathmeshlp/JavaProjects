package com.exponent.bankapplication.util;

public class Util {

	public static long getAccountNumber() {
		long accNumber = (long) (Math.random() * Math.pow(10, 11));
		return accNumber;
	}

}
