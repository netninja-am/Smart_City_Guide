package com.smartcity.smartcityguide.util;

/**
 * Utility class for generating URL-friendly slugs from text.
 */
public class SlugUtils {

    /**
     * Converts a string into a URL-friendly slug.
     * Example: "Robber's Cave (Gucchupani)" → "robbers-cave-gucchupani"
     */
    public static String generateSlug(String input) {
        if (input == null || input.isBlank()) return "";
        return input.toLowerCase()
                .replaceAll("[''`]", "")            // remove apostrophes
                .replaceAll("[&]", "and")            // & → and
                .replaceAll("[^a-z0-9\\s-]", " ")    // non-alphanumeric → space
                .trim()
                .replaceAll("\\s+", "-")             // spaces → hyphens
                .replaceAll("-+", "-")               // collapse multiple hyphens
                .replaceAll("^-|-$", "");             // trim leading/trailing hyphens
    }
}
