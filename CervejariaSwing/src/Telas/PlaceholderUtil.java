package Telas;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;

/**
 * Remove textos indicativos dos campos quando eles recebem o foco.
 * O texto digitado pelo usuário não é apagado em cliques posteriores.
 */
public class PlaceholderUtil {

    public static void limparAoSelecionar(final JTextField campo, final String textoIndicativo) {
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                limparSePlaceholder(campo, textoIndicativo);
            }
        });
    }

    public static void limparSePlaceholder(JTextField campo, String textoIndicativo) {
        if (campo.getText() != null
                && campo.getText().trim().equals(textoIndicativo.trim())) {
            campo.setText("");
        }
    }
}
