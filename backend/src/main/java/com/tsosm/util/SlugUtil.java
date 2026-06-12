package com.tsosm.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public class SlugUtil {

    private static final Pattern NON_LATIN = Pattern.compile("[^\\w-]");
    private static final Pattern WHITESPACE = Pattern.compile("[\\s]");
    private static final Pattern DASHES = Pattern.compile("[-]+");

    public static String toSlug(String input) {
        if (input == null) return "";
        String noWhitespace = WHITESPACE.matcher(input.trim()).replaceAll("-");
        String normalized = Normalizer.normalize(noWhitespace, Normalizer.Form.NFD);
        String slug = NON_LATIN.matcher(normalized).replaceAll("");
        slug = DASHES.matcher(slug).replaceAll("-");
        return slug.toLowerCase(Locale.ENGLISH).replaceAll("-$", "");
    }

    public static String toUniqueSlug(String title, java.util.function.Function<String, Boolean> existsCheck) {
        String baseSlug = toSlug(title);
        if (baseSlug.isEmpty()) baseSlug = "story";
        String slug = baseSlug;
        int counter = 1;
        while (existsCheck.apply(slug)) {
            slug = baseSlug + "-" + counter++;
        }
        return slug;
    }
}
