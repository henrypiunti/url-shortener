package com.henrypiunti.url_shortener.util;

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

    public static long decode(String code) {
        long result = 0;
        for (char c : code.toCharArray()) {
            int index = ALPHABET.indexOf(c);
            if (index == -1) {
                throw new IllegalArgumentException("Código inválido: " + code);
            }
            result = result * 62 + index;
        }
        return result;
    }
}
