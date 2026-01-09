package tmUserInterface.tmFrom;

import java.awt.BorderLayout;
import java.awt.Container;
import javax.swing.JFrame;
import tmUserInterface.tmResource.tmIAStyle;
import tmUserInterface.tmFrom.tmMainPanel;
import tmUserInterface.tmFrom.LoginPanel;
import tmUserInterface.tmFrom.SexoPanel;
import tmUserInterface.tmFrom.tmLocalidadPanel;

public class tmMainForm extends JFrame {
    MenuPanel tmpnlMenu = new MenuPanel();
    JPlane tmpnlMain = new LoginPanel();

    public tmMainForm(String titleApp) {
        customizeComponent(titleApp);
        tmpnlMenu.btnHome.addActionListener(e -> setPanel(new tmMainPanel()));
        tmpnlMenu.btnLogin.addActionListener(e -> setPanel(new LoginPanel()));
        tmpnlMenu.btnSexo.addActionListener(e -> setPanel(new SexoPanel()));
        tmpnlMenu.btnLocalidad.addActionListener(e -> setPanel(new tmLocalidadPanel()));
        // agregar
        tmpnlMenu.btnTest.addActionListener(e -> { tmIAStyle.showMsgError("mensaje de error"); });
    }

    private void setPanel(JPlane formularioPanel) {
        Container container = getContentPane();
        container.remove(tmpnlMain);
        tmpnlMain = formularioPanel;
        container.add(tmpnlMain, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void customizeComponent(String titleApp) {
        setTitle(titleApp);
        setSize(700, 600); // Tamaño reducido
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container container = getContentPane();
        container.setLayout(new BorderLayout());

        container.add(tmpnlMenu, BorderLayout.WEST);
        container.add(tmpnlMain, BorderLayout.CENTER);
        setVisible(true);
    }
}