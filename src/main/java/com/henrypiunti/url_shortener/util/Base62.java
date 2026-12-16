package com.henrypiunti.url_shortener.util;

import java.util.Optional;

public final class Base62 {

    private static final String ALPHABET =
            "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private Base62() {
    }

    public static String encode(long value) {
        if (value == 0) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        while (value > 0) {
            result.append(ALPHABET.charAt((int) (value % 62)));
            value /= 62;
        }
        return result.reverse().toString();
    }

    public static Optional<Long> decode(String code) {
        long result = 0;
        for (char c : code.toCharArray()) {
            int index = ALPHABET.indexOf(c);
            if (index == -1 || result > (Long.MAX_VALUE - index) / 62) {
                return Optional.empty();
            }
            result = result * 62 + index;
        }
        return Optional.of(result);
    }
}
