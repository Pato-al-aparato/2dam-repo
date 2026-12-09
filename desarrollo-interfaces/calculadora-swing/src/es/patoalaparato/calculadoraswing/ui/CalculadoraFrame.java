package es.patoalaparato.calculadoraswing.ui;

import es.patoalaparato.calculadoraswing.model.BaseConverter;
import es.patoalaparato.calculadoraswing.model.BasicCalculator;
import es.patoalaparato.calculadoraswing.model.BasicCalculator.Operator;
import es.patoalaparato.calculadoraswing.model.OperationHistory;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.KeyEvent;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

/** Interfaz de los dos modos. El cálculo permanece en las clases del modelo. */
public final class CalculadoraFrame extends JFrame {
    private final OperationHistory history = new OperationHistory();
    private final BasicCalculator basic = new BasicCalculator(history);
    private final BaseConverter advanced = new BaseConverter();
    private final JTabbedPane modes = new JTabbedPane();
    private final JTextField basicDisplay = displayField();
    private final JTextField advancedInput = displayField();
    private final Map<Integer, JTextField> conversions = new LinkedHashMap<>();
    private final Map<Character, JButton> advancedDigits = new LinkedHashMap<>();
    private final DefaultListModel<String> historyView = new DefaultListModel<>();
    private final JLabel status = new JLabel();

    public CalculadoraFrame() {
        super("Calculadora Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        modes.addTab("Básico", basicPanel());
        modes.addTab("Avanzado", advancedPanel());
        modes.addChangeListener(event -> refresh());
        add(modes, BorderLayout.CENTER);
        add(historyPanel(), BorderLayout.EAST);
        add(status, BorderLayout.SOUTH);
        bindKeyboard();
        refresh();
        setMinimumSize(new Dimension(790, 560));
        pack();
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private JPanel basicPanel() {
        JPanel panel = paddedPanel();
        panel.setLayout(new BorderLayout(8, 8));
        basicDisplay.getAccessibleContext().setAccessibleName("Resultado del modo básico");
        panel.add(basicDisplay, BorderLayout.NORTH);
        JPanel keys = new JPanel(new GridLayout(5, 4, 6, 6));
        String[] labels = {
            "7", "8", "9", "÷", "4", "5", "6", "×",
            "1", "2", "3", "−", "±", "0", ".", "+",
            "C", "←", "=", ""
        };
        for (String label : labels) {
            keys.add(label.isEmpty() ? new JLabel() : button(label, () -> basicAction(label)));
        }
        panel.add(keys, BorderLayout.CENTER);
        return panel;
    }

    private JPanel advancedPanel() {
        JPanel panel = paddedPanel();
        panel.setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new BorderLayout(6, 6));
        JPanel baseChoices = new JPanel(new GridLayout(1, 4, 4, 4));
        ButtonGroup group = new ButtonGroup();
        int[] bases = {2, 8, 10, 16};
        String[] names = {"Binario", "Octal", "Decimal", "Hexadecimal"};
        for (int i = 0; i < bases.length; i++) {
            int base = bases[i];
            JRadioButton choice = new JRadioButton(names[i] + " (" + base + ")");
            choice.setSelected(base == 10);
            choice.addActionListener(event -> {
                advanced.selectBase(base);
                refresh();
            });
            group.add(choice);
            baseChoices.add(choice);
        }
        top.add(baseChoices, BorderLayout.NORTH);
        advancedInput.getAccessibleContext().setAccessibleName("Número entero de entrada");
        top.add(advancedInput, BorderLayout.CENTER);
        panel.add(top, BorderLayout.NORTH);

        JPanel middle = new JPanel(new GridLayout(4, 2, 6, 6));
        for (int i = 0; i < bases.length; i++) {
            middle.add(new JLabel(names[i] + ":"));
            JTextField field = displayField();
            field.getAccessibleContext().setAccessibleName("Conversión a " + names[i]);
            conversions.put(bases[i], field);
            middle.add(field);
        }
        JPanel keys = new JPanel(new GridLayout(5, 4, 6, 6));
        String[] labels = {
            "7", "8", "9", "A", "4", "5", "6", "B",
            "1", "2", "3", "C", "0", "D", "E", "F",
            "±", "←", "Borrar", ""
        };
        for (String label : labels) {
            if (label.isEmpty()) {
                keys.add(new JLabel());
            } else {
                JButton key = button(label, () -> advancedAction(label));
                if (label.length() == 1 && Character.digit(label.charAt(0), 16) >= 0) {
                    advancedDigits.put(label.charAt(0), key);
                }
                keys.add(key);
            }
        }
        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(middle, BorderLayout.NORTH);
        center.add(keys, BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);
        return panel;
    }

    private JPanel historyPanel() {
        JPanel panel = paddedPanel();
        panel.setLayout(new BorderLayout(6, 6));
        panel.setPreferredSize(new Dimension(225, 0));
        panel.add(new JLabel("Historial (últimas 10)"), BorderLayout.NORTH);
        JList<String> entries = new JList<>(historyView);
        entries.getAccessibleContext().setAccessibleName("Historial de operaciones");
        panel.add(new JScrollPane(entries), BorderLayout.CENTER);
        panel.add(button("Borrar historial", history::clear), BorderLayout.SOUTH);
        return panel;
    }

    private void basicAction(String label) {
        if (label.length() == 1 && Character.isDigit(label.charAt(0))) {
            basic.digit(label.charAt(0));
            return;
        }
        switch (label) {
            case "." -> basic.decimalSeparator();
            case "±" -> basic.changeSign();
            case "C" -> basic.clear();
            case "←" -> basic.backspace();
            case "=" -> basic.equalsResult();
            case "+" -> basic.choose(Operator.ADD);
            case "−" -> basic.choose(Operator.SUBTRACT);
            case "×" -> basic.choose(Operator.MULTIPLY);
            case "÷" -> basic.choose(Operator.DIVIDE);
            default -> throw new IllegalArgumentException("Control desconocido: " + label);
        }
    }

    private void advancedAction(String label) {
        switch (label) {
            case "±" -> advanced.changeSign();
            case "←" -> advanced.backspace();
            case "Borrar" -> advanced.clear();
            default -> advanced.append(label.charAt(0));
        }
    }

    private void refresh() {
        basicDisplay.setText(basic.display());
        advancedInput.setText(advanced.input());
        conversions.forEach((base, field) -> field.setText(advanced.conversion(base)));
        advancedDigits.forEach((digit, key) -> key.setEnabled(advanced.accepts(digit)));
        historyView.clear();
        history.entries().forEach(historyView::addElement);
        if (modes.getSelectedIndex() == 1) {
            status.setText("Solo enteros. Los dígitos disponibles dependen de la base.");
        } else if (basic.display().startsWith("Error")) {
            status.setText("División entre cero. Pulse C o escriba un número para continuar.");
        } else {
            status.setText("Teclado: cifras, operaciones, Intro (=), Supr/Esc (borrar), F9 (signo).");
        }
    }

    private void bindKeyboard() {
        for (char digit = '0'; digit <= '9'; digit++) {
            char current = digit;
            Runnable enterDigit = () -> {
                if (modes.getSelectedIndex() == 0) {
                    basic.digit(current);
                } else {
                    advanced.append(current);
                }
            };
            bind(KeyStroke.getKeyStroke(KeyEvent.VK_0 + digit - '0', 0),
                    "digit-" + current, enterDigit);
            bind(KeyStroke.getKeyStroke(KeyEvent.VK_NUMPAD0 + digit - '0', 0),
                    "numpad-" + current, enterDigit);
        }
        for (char letter = 'A'; letter <= 'F'; letter++) {
            char current = letter;
            Runnable enterLetter = () -> {
                if (modes.getSelectedIndex() == 1) {
                    advanced.append(current);
                }
            };
            bind(KeyStroke.getKeyStroke(KeyEvent.VK_A + letter - 'A', 0),
                    "letter-" + current, enterLetter);
            bind(KeyStroke.getKeyStroke(KeyEvent.VK_A + letter - 'A', KeyEvent.SHIFT_DOWN_MASK),
                    "shift-letter-" + current, enterLetter);
        }
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_ADD, 0), "add-numpad", () -> basicOnly("+"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, KeyEvent.SHIFT_DOWN_MASK),
                "add-shift", () -> basicOnly("+"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_MINUS, 0), "subtract", () -> basicOnly("−"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_SUBTRACT, 0), "subtract-numpad", () -> basicOnly("−"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_MULTIPLY, 0), "multiply", () -> basicOnly("×"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_8, KeyEvent.SHIFT_DOWN_MASK),
                "multiply-shift", () -> basicOnly("×"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_SLASH, 0), "divide", () -> basicOnly("÷"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_DIVIDE, 0), "divide-numpad", () -> basicOnly("÷"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_PERIOD, 0), "decimal", () -> basicOnly("."));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_DECIMAL, 0), "decimal-numpad", () -> basicOnly("."));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_COMMA, 0), "decimal-comma", () -> basicOnly("."));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_EQUALS, 0), "equals", () -> basicOnly("="));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0), "enter", () -> basicOnly("="));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_BACK_SPACE, 0), "backspace", () -> modeAction("←", "←"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0), "delete", () -> modeAction("C", "Borrar"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "escape", () -> modeAction("C", "Borrar"));
        bind(KeyStroke.getKeyStroke(KeyEvent.VK_F9, 0), "sign", () -> modeAction("±", "±"));
    }

    private void basicOnly(String label) {
        if (modes.getSelectedIndex() == 0) {
            basicAction(label);
        }
    }

    private void modeAction(String basicLabel, String advancedLabel) {
        if (modes.getSelectedIndex() == 0) {
            basicAction(basicLabel);
        } else {
            advancedAction(advancedLabel);
        }
    }

    private void bind(KeyStroke stroke, String name, Runnable action) {
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(stroke, name);
        getRootPane().getActionMap().put(name, new AbstractAction() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
                action.run();
                refresh();
            }
        });
    }

    private JButton button(String label, Runnable action) {
        JButton button = new JButton(label);
        button.setFont(button.getFont().deriveFont(Font.PLAIN, 17f));
        button.setFocusable(false);
        button.addActionListener(event -> {
            action.run();
            refresh();
        });
        return button;
    }

    private static JTextField displayField() {
        JTextField field = new JTextField("0");
        field.setEditable(false);
        field.setHorizontalAlignment(SwingConstants.RIGHT);
        field.setFont(field.getFont().deriveFont(Font.PLAIN, 21f));
        return field;
    }

    private static JPanel paddedPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        return panel;
    }
}
