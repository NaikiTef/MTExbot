package tmUserInterface.tmFrom;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;

import tmUserInterface.tmResource.tmIAStyle;
import javax.swing.ImageIcon;

public abstract class tmSplashScreenForm {
    private static JFrame tmfromSplash;
    private static JProgressBar tmprbloading;
    private static ImageIcon tmiconImage;
    private static JLabel tmlblSplash;

    public static void show() {
        tmiconImage = new ImageIcon(tmIAStyle.URL_SPLASH);
        tmlblSplash = new JLabel(tmiconImage);
        tmprbloading = new JProgressBar(0, 100);

        tmprbloading.setStringPainted(true);

        tmfromSplash = new JFrame();
        tmfromSplash.setUndecorated(true);
        tmfromSplash.getContentPane().setLayout(new java.awt.BorderLayout());
        tmfromSplash.getContentPane().add(tmlblSplash, java.awt.BorderLayout.CENTER);
        tmfromSplash.getContentPane().add(tmprbloading, java.awt.BorderLayout.SOUTH);
        tmfromSplash.setSize(tmiconImage.getIconWidth(), tmiconImage.getIconHeight() + 30);
        tmfromSplash.setLocationRelativeTo(null);

        tmfromSplash.setVisible(true);

        for (int i = 0; i <= 100; i++) {
            try {
                Thread.sleep(50);
                tmprbloading.setValue(i);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        tmfromSplash.setVisible(false);
    }

}
