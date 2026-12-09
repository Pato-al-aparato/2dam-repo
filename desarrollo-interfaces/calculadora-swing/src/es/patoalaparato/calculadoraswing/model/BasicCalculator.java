package es.patoalaparato.calculadoraswing.model;

import java.math.BigDecimal;
import java.math.MathContext;

/** Estado y operaciones decimales del modo básico, independientes de Swing. */
public final class BasicCalculator {
    public enum Operator {
        ADD("+"), SUBTRACT("−"), MULTIPLY("×"), DIVIDE("÷");

        private final String symbol;

        Operator(String symbol) {
            this.symbol = symbol;
        }

        public String symbol() {
            return symbol;
        }
    }

    private final OperationHistory history;
    private String display = "0";
    private BigDecimal stored;
    private Operator pending;
    private boolean newEntry;
    private boolean error;

    public BasicCalculator(OperationHistory history) {
        this.history = history;
    }

    public String display() {
        return display;
    }

    public void digit(char digit) {
        if (digit < '0' || digit > '9') {
            throw new IllegalArgumentException("El dígito debe estar entre 0 y 9");
        }
        if (error) {
            clear();
        }
        if (newEntry || display.equals("0")) {
            display = Character.toString(digit);
            newEntry = false;
        } else {
            display += digit;
        }
    }

    public void decimalSeparator() {
        if (error) {
            clear();
        }
        if (newEntry) {
            display = "0";
            newEntry = false;
        }
        if (!display.contains(".")) {
            display += ".";
        }
    }

    public void changeSign() {
        if (error || new BigDecimal(display).signum() == 0) {
            return;
        }
        display = display.startsWith("-") ? display.substring(1) : "-" + display;
    }

    public void backspace() {
        if (error) {
            clear();
        } else if (newEntry || display.length() <= 1
                || (display.length() == 2 && display.startsWith("-"))) {
            display = "0";
            newEntry = false;
        } else {
            display = display.substring(0, display.length() - 1);
        }
    }

    public void choose(Operator operator) {
        if (error) {
            return;
        }
        if (pending != null && !newEntry && !calculate()) {
            return;
        }
        stored = new BigDecimal(display);
        pending = operator;
        newEntry = true;
    }

    public void equalsResult() {
        if (!error && pending != null && !newEntry) {
            calculate();
            newEntry = true;
        }
    }

    public void clear() {
        display = "0";
        stored = null;
        pending = null;
        newEntry = false;
        error = false;
    }

    private boolean calculate() {
        BigDecimal right = new BigDecimal(display);
        if (pending == Operator.DIVIDE && right.signum() == 0) {
            display = "Error: división entre cero";
            stored = null;
            pending = null;
            error = true;
            return false;
        }
        BigDecimal result = switch (pending) {
            case ADD -> stored.add(right);
            case SUBTRACT -> stored.subtract(right);
            case MULTIPLY -> stored.multiply(right);
            case DIVIDE -> stored.divide(right, MathContext.DECIMAL128);
        };
        String formatted = format(result);
        history.add(format(stored) + " " + pending.symbol() + " "
                + format(right) + " = " + formatted);
        display = formatted;
        stored = null;
        pending = null;
        return true;
    }

    private static String format(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }
}
