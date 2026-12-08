package com.subk.core;

import java.util.Locale;
import java.util.Objects;
import java.util.Random;

import java.security.SecureRandom;

public class UniqueKeyGenerator {

	public String nextKey() {
		for (int idx = 0; idx < buf.length; ++idx)
			buf[idx] = symbols[random.nextInt(symbols.length)];
		return new String(buf);
	}

	private static final String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	private static final String lower = upper.toLowerCase(Locale.ROOT);

	private static final String digits = "0123456789";

	private static final String alphanum = upper + lower + digits;

	private final Random random;

	private final char[] symbols;

	private final char[] buf;

	public UniqueKeyGenerator(int length, Random random, String symbols) {
		if (length < 1)
			throw new IllegalArgumentException();
		if (symbols.length() < 2)
			throw new IllegalArgumentException();
		this.random = Objects.requireNonNull(random);
		this.symbols = symbols.toCharArray();
		this.buf = new char[length];
	}

	/**
	 * Create an alphanumeric string generator.
	 */
	public UniqueKeyGenerator(int length, Random random) {
		this(length, random, alphanum);
	}

	/**
	 * Create an alphanumeric strings from a secure generator.
	 */
	public UniqueKeyGenerator(int length) {
		this(length, new SecureRandom());
	}

	/**
	 * Create session identifiers.
	 */
	public UniqueKeyGenerator() {
		this(21);
	}

	/**
	 * Create session key generator which will generate a unique session key every
	 * time of length 12
	 */
	public static UniqueKeyGenerator sessionKeyGenerator = new UniqueKeyGenerator(12);
	/**
	 * creating the token for each request of default length which is 21
	 */
	public static UniqueKeyGenerator tokenGenerator = new UniqueKeyGenerator();

}