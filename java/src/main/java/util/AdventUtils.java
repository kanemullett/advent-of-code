package util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Class to handle common utility methods for Advent of Code.
 */
public class AdventUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(AdventUtils.class);

    private AdventUtils() {
        // Prevent instantiation of utility class
    }

    /**
     * Parses the input file for the given year and day.
     *
     * @param year The year of the Advent of Code challenge.
     * @param day The day of the challenge.
     *
     * @return List of file lines from the day's input file.
     */
    public static List<String> parseInput(Integer year, Integer day) {
        // Load from the classpath so this works regardless of the working directory
        final String resource = String.format("aoc%s/day%s.txt", year, day);

        try (InputStream stream = AdventUtils.class.getClassLoader().getResourceAsStream(resource)) {
            if (stream == null) {
                LOGGER.error("Input file not found on classpath: {}", resource);
                return List.of();
            }

            try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                return reader.lines().toList();
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read input file: " + resource, e);
        }
    }
}
