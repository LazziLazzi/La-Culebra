package game;

import java.awt.Component;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Color;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Menu extends JFrame {

    private JPanel panel;
    
    // Colores
    private Color opaqueGreen = new Color(151,141,98);
    private Color darkGreen = new Color(39, 37, 32);

    public Menu() {
		//Cargar fuente
		uploadFont();
        setTitle("La Culebra");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600); 
        setResizable(false);
        setLocationRelativeTo(null);
        
        // Icono de la ventana
        try {
            Image icon = new ImageIcon(getClass().getResource("/images/Apple.png")).getImage();
            setIconImage(icon);
        } catch (Exception ex) {
            System.out.println("No se pudo cargar el icono");
        }
        
        panel = new JPanel();
        panel.setBackground(opaqueGreen); 
        setContentPane(panel);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        panel.add(Box.createVerticalGlue());

        // Label con el título del juego
        // (Tuve que buscar como "justificar" el texto de un JLabel para evitar hacer dos
        // JLabel distintos)
        JLabel lblTitle = new JLabel("<html><center>LA<br>CULEBRA</center></html>");
        lblTitle.setFont(new Font("Arcade", Font.BOLD, 140));
        lblTitle.setForeground(darkGreen);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        panel.add(lblTitle);
        
        panel.add(Box.createVerticalStrut(10)); 

        // Botón para iniciar el juego
        JButton btnStart = new JButton("START GAME");
        btnStart.setBackground(darkGreen); 
        btnStart.setForeground(opaqueGreen); 
        btnStart.setFont(new Font("Arcade", Font.BOLD, 35));
        btnStart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnStart.setFocusPainted(false); // Quita el recuadro feo al hacer clic
        btnStart.addActionListener(e -> {
            dispose();
            new GameFrame(); 
        });
        
        // Invertir colores del boton al pasar el mouse por encima
        btnStart.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                changeBackground(btnStart);
            }
            
            public void mouseExited(MouseEvent e) {
                resetBackground(btnStart);
            }
        });
        
        panel.add(btnStart);
        
        panel.add(Box.createVerticalStrut(15)); 

        // Botón para salir del juego
        JButton btnExit = new JButton("EXIT");
        btnExit.setBackground(darkGreen);
        btnExit.setForeground(opaqueGreen);
        btnExit.setFont(new Font("Arcade", Font.BOLD, 25));
        btnExit.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExit.setFocusPainted(false);
        btnExit.addActionListener(e -> {
            System.exit(0);
        });
        
        // Invertir colores del boton al pasar el mouse por encima
        btnExit.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                changeBackground(btnExit);
            }
            
            public void mouseExited(MouseEvent e) {
                resetBackground(btnExit);
            }
        });
        
        panel.add(btnExit);     
        panel.add(Box.createVerticalGlue());
        setVisible(true); 
    }
    
    //Métodos para el cambio de color al pasar el mouse en los botones
    private void changeBackground(JComponent c) {
        c.setBackground(opaqueGreen);
        c.setForeground(darkGreen);
    }
    
    private void resetBackground(JComponent c) {
        c.setBackground(darkGreen);
        c.setForeground(opaqueGreen);
    }
    
	// Cargar la fuente
	public void uploadFont() {
		try {
			Font arcadeFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream("/fonts/Arcade.ttf"));
			GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
			ge.registerFont(arcadeFont);
			
		} catch (Exception e){
			System.out.println("No se encontró la fuente");
		}
	}
}