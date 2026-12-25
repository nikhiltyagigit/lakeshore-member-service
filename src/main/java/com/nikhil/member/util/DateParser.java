package com.nikhil.member.util;

import java.time.LocalDate;

public final class DateParser {

	private DateParser() {
	}

	public static LocalDate parse(String value) {

		if (value == null || value.isBlank()) {
			return null;
		}

		return LocalDate.parse(value);
	}

}
