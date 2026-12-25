package com.nikhil.member.util;

public final class OptOutParser {

	private OptOutParser() {
	}

	public static boolean parse(String value) {

		if (value == null || value.isBlank()) {
			return false;
		}

		return switch (value.trim().toUpperCase()) {
		case "Y", "YES", "TRUE", "1" -> true;
		default -> false;
		};
	}

}
