package tmUserInterface.tmFrom;

import javax.swing.*;
import java.awt.*;
import tmUserInterface.tmResource.tmIAStyle;

public class tmMainPanel extends JPlane {
	public tmMainPanel() {
		setLayout(new GridBagLayout());
		setBackground(Color.WHITE);
		JLabel img = new JLabel(new ImageIcon(tmIAStyle.URL_MAIN));
		add(img);
	}
}
