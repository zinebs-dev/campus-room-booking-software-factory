package edu.campus.booking;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PostgresImage {

	private static final Pattern IMAGE = Pattern.compile("(?m)^\\s*image:\\s*(postgres:\\S+)\\s*$");

	public static String fromCompose() {
		try {
			Matcher matcher = IMAGE.matcher(Files.readString(Path.of("compose.yaml")));
			if (!matcher.find()) {
				throw new IllegalStateException("No PostgreSQL image found in compose.yaml");
			}
			return matcher.group(1);
		}
		catch (IOException e) {
			throw new UncheckedIOException(e);
		}
	}

	private PostgresImage() {
	}

}
