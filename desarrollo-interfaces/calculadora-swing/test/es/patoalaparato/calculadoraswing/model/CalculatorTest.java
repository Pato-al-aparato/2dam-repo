package es.patoalaparato.calculadoraswing.model;

import es.patoalaparato.calculadoraswing.model.BasicCalculator.Operator;

/** Pruebas ejecutables con el JDK, sin dependencias externas. */
public final class CalculatorTest {
    private static int passed;

    private CalculatorTest() {
    }

    public static void main(String[] args) {
        decimalAddition();
        subtraction();
        multiplicationAndSign();
        division();
        divisionByZero();
        clearAndInvalidDigit();
        baseConversions();
        invalidBaseDigit();
        baseChangePreservesValue();
        historyLimitAndClear();
        System.out.println("Pruebas superadas: " + passed);
    }

    private static void decimalAddition() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "12.5");
        calc.choose(Operator.ADD);
        input(calc, "0.75");
        calc.equalsResult();
        expect("Suma decimal", "13.25", calc.display());
    }

    private static void subtraction() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "9");
        calc.choose(Operator.SUBTRACT);
        input(calc, "4");
        calc.equalsResult();
        expect("Resta", "5", calc.display());
    }

    private static void multiplicationAndSign() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "2");
        calc.changeSign();
        calc.choose(Operator.MULTIPLY);
        input(calc, "3");
        calc.equalsResult();
        expect("Multiplicación y signo", "-6", calc.display());
    }

    private static void division() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "8");
        calc.choose(Operator.DIVIDE);
        input(calc, "2");
        calc.equalsResult();
        expect("División", "4", calc.display());
    }

    private static void divisionByZero() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "8");
        calc.choose(Operator.DIVIDE);
        input(calc, "0");
        calc.equalsResult();
        expect("División entre cero", "Error: división entre cero", calc.display());
        calc.digit('3');
        expect("Recuperación tras error", "3", calc.display());
    }

    private static void clearAndInvalidDigit() {
        BasicCalculator calc = new BasicCalculator(new OperationHistory());
        input(calc, "42");
        calc.clear();
        expect("Borrado total", "0", calc.display());
        boolean rejected = false;
        try {
            calc.digit('A');
        } catch (IllegalArgumentException ex) {
            rejected = true;
        }
        expect("Validación decimal", "true", Boolean.toString(rejected));
    }

    private static void baseConversions() {
        BaseConverter converter = new BaseConverter();
        converter.selectBase(2);
        digits(converter, "1010");
        expect("Binario a decimal", "10", converter.conversion(10));
        expect("Binario a octal", "12", converter.conversion(8));
        converter.clear();
        converter.selectBase(16);
        digits(converter, "2A");
        expect("Hexadecimal a decimal", "42", converter.conversion(10));
        expect("Hexadecimal a binario", "101010", converter.conversion(2));
    }

    private static void invalidBaseDigit() {
        BaseConverter converter = new BaseConverter();
        converter.selectBase(2);
        digits(converter, "1");
        expect("Dígito 2 rechazado en binario", "false", Boolean.toString(converter.append('2')));
        expect("Entrada preservada", "1", converter.input());
        expect("Letra G rechazada", "false", Boolean.toString(converter.append('G')));
    }

    private static void baseChangePreservesValue() {
        BaseConverter converter = new BaseConverter();
        digits(converter, "255");
        converter.selectBase(16);
        expect("Cambio a hexadecimal", "FF", converter.input());
        converter.selectBase(8);
        expect("Cambio a octal", "377", converter.input());
        converter.changeSign();
        expect("Conversión negativa", "-255", converter.conversion(10));
    }

    private static void historyLimitAndClear() {
        OperationHistory history = new OperationHistory();
        for (int i = 0; i < 12; i++) {
            history.add("Operación " + i);
        }
        expect("Límite del historial", "10", Integer.toString(history.entries().size()));
        expect("Última primero", "Operación 11", history.entries().get(0));
        history.clear();
        expect("Borrar historial", "0", Integer.toString(history.entries().size()));
    }

    private static void input(BasicCalculator calc, String value) {
        for (char digit : value.toCharArray()) {
            if (digit == '.') {
                calc.decimalSeparator();
            } else {
                calc.digit(digit);
            }
        }
    }

    private static void digits(BaseConverter converter, String value) {
        for (char digit : value.toCharArray()) {
            if (!converter.append(digit)) {
                throw new AssertionError("Entrada rechazada en la prueba: " + digit);
            }
        }
    }

    private static void expect(String name, String expected, String obtained) {
        if (!expected.equals(obtained)) {
            throw new AssertionError(name + ": esperado " + expected + ", obtenido " + obtained);
        }
        passed++;
        System.out.println("OK | " + name + " | esperado: " + expected + " | obtenido: " + obtained);
    }
}
