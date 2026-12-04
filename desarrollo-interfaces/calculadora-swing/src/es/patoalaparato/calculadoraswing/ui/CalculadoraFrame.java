package es.patoalaparato.calculadoraswing.ui;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/** Ventana inicial; los controles se definirán tras recibir las instrucciones. */
public final class CalculadoraFrame extends JFrame {

    public CalculadoraFrame() {
        super("Calculadora Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(new JLabel("Práctica pendiente de implementar", SwingConstants.CENTER),
                BorderLayout.CENTER);
        setSize(440, 240);
        setLocationRelativeTo(null);
    }
}
