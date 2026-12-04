package es.patoalaparato.calculadoraswing.model;

import java.math.BigInteger;
import java.util.Locale;

/** Entrada entera y conversiones de base sin límite fijo de dígitos. */
public final class BaseConverter {
    private int base = 10;
    private String input = "0";

    public int base() {
        return base;
    }

    public String input() {
        return input;
    }

    public boolean accepts(char digit) {
        return Character.digit(digit, base) >= 0
                && ((digit >= '0' && digit <= '9')
                || (Character.toUpperCase(digit) >= 'A'
                && Character.toUpperCase(digit) <= 'F'));
    }

    public boolean append(char digit) {
        if (!accepts(digit)) {
            return false;
        }
        char upper = Character.toUpperCase(digit);
        if (input.equals("0")) {
            input = Character.toString(upper);
        } else if (input.equals("-0")) {
            input = "-" + upper;
        } else {
            input += upper;
        }
        return true;
    }

    public void selectBase(int newBase) {
        checkBase(newBase);
        BigInteger value = value();
        base = newBase;
        input = value.toString(base).toUpperCase(Locale.ROOT);
    }

    public String conversion(int targetBase) {
        checkBase(targetBase);
        return value().toString(targetBase).toUpperCase(Locale.ROOT);
    }

    public void changeSign() {
        if (value().signum() != 0) {
            input = input.startsWith("-") ? input.substring(1) : "-" + input;
        }
    }

    public void backspace() {
        if (input.length() <= 1 || (input.length() == 2 && input.startsWith("-"))) {
            input = "0";
        } else {
            input = input.substring(0, input.length() - 1);
        }
    }

    public void clear() {
        input = "0";
    }

    private BigInteger value() {
        return new BigInteger(input, base);
    }

    private static void checkBase(int value) {
        if (value != 2 && value != 8 && value != 10 && value != 16) {
            throw new IllegalArgumentException("Base no admitida: " + value);
        }
    }
}
