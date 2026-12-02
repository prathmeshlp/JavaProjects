
package com.exponent.bankapplication.util;

import java.util.Random;

public class Util {

	private static final Random random = new Random();

	public static long getAccountNumber() {

		return 10000000000L + random.nextLong(90000000000L);
	}
}
