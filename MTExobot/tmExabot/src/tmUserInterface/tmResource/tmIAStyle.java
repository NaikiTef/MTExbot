package tmUserInterface.tmResource;

import java.awt.Color;
import java.awt.Font;
import java.awt.Cursor;
import java.net.URL;

import javax.swing.border.CompoundBorder;
import javax.swing.BorderFactory;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;

public abstract class tmIAStyle {
    public static final Color COLOR_FRONT = new Color(200, 100, 50);
    public static final Color COLOR_FRONT_LIGHT = new Color(100,100,100);
    public static final Color COLOR_CURSOR = Color.black;
    public static final Color COLOR_BORDER = Color.lightGray;
    public static final Font  FONT = new Font("JetBrains Mono", Font.PLAIN, 14);
    public static final Font  FONT_BOLD = new Font("JetBrains Mono", Font.BOLD, 14);
    public static final Font  FONT_SMALL = new Font("JetBrains Mono", Font.PLAIN, 10);

    public static final int ALIGNMENT_LEFT = SwingConstants.LEFT;
    public static final int ALIGNMENT_RIGHT = SwingConstants.RIGHT;
    public static final int ALIGNMENT_CENTER = SwingConstants.CENTER;

    public static final Cursor CURSOR_HAND = new Cursor(Cursor.HAND_CURSOR);
    public static final Cursor CURSOR_DEFAULT = new Cursor(Cursor.DEFAULT_CURSOR);

    public static final URL URL_MAIN = tmIAStyle.class.getResource("/tmUserInterface/tmResource/tmImg/tmMain.jpg");
    public static final URL URL_LOGO = tmIAStyle.class.getResource("/tmUserInterface/tmResource/tmImg/tmLogo.jpg");
    public static final URL URL_SPLASH = tmIAStyle.class.getResource("/tmUserInterface/tmResource/tmImg/tmSplash.jpg");

    public static final CompoundBorder createBorderRect(){
        return BorderFactory.createCompoundBorder( new LineBorder(Color.lightGray),
                                                    new EmptyBorder(5,5,5,5)
        );
    }

    public static void showMsgError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

}
