package inventario;

import com.inventario.vista.VentanaLogin;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            // Usar Look and Feel moderno
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            
            // Configurar colores personalizados
            UIManager.put("nimbusBase", new java.awt.Color(41, 128, 185));
            UIManager.put("nimbusBlueGrey", new java.awt.Color(52, 73, 94));
            UIManager.put("control", new java.awt.Color(236, 240, 241));
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            VentanaLogin ventanaLogin = new VentanaLogin();
            ventanaLogin.setVisible(true);
        });
    }
}