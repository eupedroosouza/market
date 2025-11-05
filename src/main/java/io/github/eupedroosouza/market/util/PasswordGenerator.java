package io.github.eupedroosouza.market.util;

import java.util.concurrent.ThreadLocalRandom;

public class PasswordGenerator {

    private static final String[] CHARACTERS = {
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",
            "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z",
            "1", "2", "3", "4", "5", "6", "7", "8", "9",
            "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "@", "[", "\\", "]", "^", "_", "`", "{", "|", "}", "~"
    };
    private static final int CHARACTERS_SIZE = CHARACTERS.length;

    private final int length;

    public PasswordGenerator(int length) {
        this.length = length;
    }

    public String generatePassword() {
        StringBuilder builder = new StringBuilder();

        ThreadLocalRandom random = ThreadLocalRandom.current();
        int max = CHARACTERS_SIZE - 1;
        for (int i = 0; i < length; i++) {
            builder.append(CHARACTERS[random.nextInt(0, max)]);
        }

        return builder.toString();
    }

}
