package tmUserInterface.tmFrom;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.Component;
import java.awt.Color;
import tmUserInterface.tmResource.tmIAStyle;

public class MenuPanel extends JPanel {
    public JButton btnHome = new JButton("Home");
    public JButton btnLogin = new JButton("Login");
    public JButton btnSexo = new JButton("Sexo");
    public JButton btnLocalidad = new JButton("Localidad");
    public JButton btnTest = new JButton("Test");

    public MenuPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);

        // Logo arriba (puedes cambiar el icono por el tuyo)
        JLabel logo = new JLabel(new javax.swing.ImageIcon(tmIAStyle.URL_LOGO));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(logo);

        add(Box.createVerticalStrut(10));

        JButton[] botones = {btnHome, btnLogin, btnSexo, btnLocalidad, btnTest};
        for (JButton btn : botones) {
            btn.setAlignmentX(Component.CENTER_ALIGNMENT);
            btn.setBackground(Color.WHITE);
                btn.setForeground(Color.BLACK); // Negro
            btn.setFont(tmIAStyle.FONT_BOLD);
            btn.setBorderPainted(false);
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setOpaque(false);
            add(btn);
            add(Box.createVerticalStrut(10));
        }
    }
}
