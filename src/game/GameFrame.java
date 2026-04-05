package game;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class GameFrame extends JFrame {

    GamePanel panel;

    public GameFrame() {
        panel = new GamePanel(this);
        add(panel);
        setTitle("La Culebra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        try {
            Image icon = new ImageIcon(getClass().getResource("/images/Apple.png")).getImage();
            setIconImage(icon);
        } catch (Exception ex) {
            System.out.println("No se pudo cargar el icono");
        }
        setVisible(true);
        
        // Agregar cuando se haga bien el metodo de pause en el GamePanel
//        addWindowListener(new WindowAdapter() {
//        	@Override
//        	public void windowDeactivated(WindowEvent e) {
//            	panel.pause();
//        	}
//        });
    }
}
