package game;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

public class GameFrame extends JFrame {

    GamePanel panel;

    public GameFrame() {
        panel = new GamePanel(this);
        add(panel);
        setTitle("La Culebra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        //Crea la barra del menu
        JMenuBar menuBar = new JMenuBar();

        //Crea el menu del juegp
        JMenu juegoMenu = new JMenu("Juego");

        //Crea el item nuevo
        JMenuItem nuevoItem = new JMenuItem("Nuevo");
        //Listener para cuando se pulsa nuevo
        nuevoItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Al hacer clic cierra la ventana
                dispose(); 
                // Y crea otra pantalla
                new GameFrame(); 
            }
        });
        juegoMenu.add(nuevoItem); //Añade nuevo al menu

        //Crea el sub menu de dificultad
        JMenu dificultadSubMenu = new JMenu("Dificultad");
        dificultadSubMenu.setMnemonic('D');
        
        //Crear las opciones de dificultad
        JMenuItem facilItem = new JMenuItem("Fácil");
        JMenuItem medioItem = new JMenuItem("Medio");
        JMenuItem dificilItem = new JMenuItem("Difícil");
        
        //Añade las opciones al submenu
        dificultadSubMenu.add(facilItem);
        dificultadSubMenu.add(medioItem);
        dificultadSubMenu.add(dificilItem);
        
        //Añade el submenu al menu principal juego
        juegoMenu.add(dificultadSubMenu);

        //Crea el item Pausa con el atajo control l
        JMenuItem pausarItem = new JMenuItem("Pausar");
        pausarItem.setMnemonic('P');
        
        pausarItem.setAccelerator(KeyStroke.getKeyStroke("control L"));
        
        // Listener para cuando se pulsa pausa o control l
        pausarItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                panel.pause(); 
            }
        });
        juegoMenu.add(pausarItem); //Añade pausa al menu 

        //Añade el menú juego a la barra de menu
        menuBar.add(juegoMenu);

        setJMenuBar(menuBar);
        
        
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
        addWindowListener(new WindowAdapter() {
	        	@Override
	        	public void windowDeactivated(WindowEvent e) {
	        		if (panel.timerStatus) { 
	                    panel.pause();
	                }
	        	}
        });
    }
}
