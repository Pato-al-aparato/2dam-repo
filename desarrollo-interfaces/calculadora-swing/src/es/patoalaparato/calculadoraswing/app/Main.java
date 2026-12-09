package es.patoalaparato.calculadoraswing.app;

import es.patoalaparato.calculadoraswing.ui.CalculadoraFrame;
import javax.swing.SwingUtilities;

/** Punto de entrada de la aplicación Swing. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraFrame().setVisible(true));
    }
}
