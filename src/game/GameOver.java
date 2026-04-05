package game;

import java.awt.Component;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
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
import javax.swing.JTextField;

public class GameOver extends JFrame {

    private JPanel panel;
    
	// Colores
	private Color opaqueGreen = new Color(151,141,98);
	private Color darkGreen = new Color(39, 37, 32);

    public GameOver(JFrame previousWindow, int finalScore) {
    	previousWindow.dispose();
    	
        setTitle("La Culebra - Game Over");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600); 
        setResizable(false);
        setLocationRelativeTo(null);
        
        try {
            Image icon = new ImageIcon(getClass().getResource("/images/Apple.png")).getImage();
            setIconImage(icon);
        } catch (Exception ex) {
            System.out.println("No se pudo cargar el icono");
        }
        
        panel = new JPanel();
        panel.setBackground(darkGreen);
        setContentPane(panel);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        
        panel.add(Box.createVerticalGlue());

        // Label con el texto principal de la ventana
        JLabel lblTitle = new JLabel("GAME OVER");
        lblTitle.setFont(new Font("Arcade", Font.BOLD, 100));
        lblTitle.setForeground(opaqueGreen); 
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTitle);
        
        panel.add(Box.createVerticalStrut(10)); 

        // Label que muestra la puntación final
        JLabel lblScore = new JLabel("SCORE: " + finalScore);
        lblScore.setFont(new Font("Arcade", Font.BOLD, 50));
        lblScore.setForeground(opaqueGreen);
        lblScore.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblScore);
        
        panel.add(Box.createVerticalStrut(40)); 

        // Botón para reiniciar el juego
        JButton btnRestart = new JButton("PLAY AGAIN");
        btnRestart.setBackground(opaqueGreen);
        btnRestart.setFont(new Font("Arcade", Font.BOLD, 24));
        btnRestart.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRestart.setFocusPainted(false);
        btnRestart.addActionListener(e -> {
            dispose();
            new GameFrame(); 
        });
        
        // Invertir colores del boton al pasar el mouse por encima
        btnRestart.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				changeBackground(btnRestart);
			}
			
			public void mouseExited(MouseEvent e) {
				resetBackground(btnRestart);
			}
		});
        
        panel.add(btnRestart);
        
        panel.add(Box.createVerticalStrut(15)); 

        // Botón para salir del juego
        JButton btnExit = new JButton("EXIT");
        btnExit.setBackground(opaqueGreen);
        btnExit.setFont(new Font("Arcade", Font.BOLD, 24));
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
    }
    
    //Métodos para el cambio de color al pasar el mouse en los botones
	private void changeBackground(JComponent c) {
		c.setBackground(darkGreen);
		c.setForeground(opaqueGreen);
	}
	
	private void resetBackground(JComponent c) {
		c.setBackground(opaqueGreen);
		c.setForeground(darkGreen);
	}
}