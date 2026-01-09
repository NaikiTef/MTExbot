package tmUserInterface.tmFrom;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPlane {
    public LoginPanel() {
        setLayout(new GridBagLayout());
        setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.LINE_END;

        JLabel lblUser = new JLabel("Username:");
        JLabel lblPass = new JLabel("Password:");
        JTextField txtUser = new JTextField(10);
        JPasswordField txtPass = new JPasswordField(10);
        JButton btnLogin = new JButton("Login");
        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setEnabled(false);

        gbc.gridx = 0; gbc.gridy = 0;
        add(lblUser, gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(txtUser, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.LINE_END;
        add(lblPass, gbc);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(txtPass, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(btnLogin, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        gbc.anchor = GridBagConstraints.LINE_START;
        add(lblDireccion, gbc);
    }
}
