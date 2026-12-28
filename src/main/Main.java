
package main;

import javax.swing.SwingUtilities;
import ui.HomeScreen;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            HomeScreen home = new HomeScreen();

            home.setVisible(true);

        });
    }
}
