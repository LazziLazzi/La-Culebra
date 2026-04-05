package game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.URL;
import java.util.LinkedList;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class GamePanel extends JPanel {
	
	private Font generalFont = new Font("Arcade", Font.BOLD, 60);
	private Font gameFont = new Font("Arcade", Font.BOLD, 90);
	
	// Images
	public Image appleIcon;
	public Image snakeHeadIconR;
	public Image snakeHeadIconL;
	public Image snakeHeadIconU;
	public Image snakeHeadIconD;
	public Image snakeBodyIcon;
	
	// Dimensiones del área de juego
	static final int WIDTH = 600;
	static final int HEIGHT = 650;

	// Tamaño de cada celda del tablero (grid)
	static final int UNIT_SIZE = 25;

	// Timer que controla el ciclo del juego
	Timer timer;
	int milliS = 250;
	
	// Coordenadas de la cabeza de la serpiente
	int snakeX;
	int snakeY;

	// Dirección actual de movimiento de la serpiente
	// U = Up, D = Down, L = Left, R = Right
	char direction;
	char pause;

	// Lista enlazada que almacena todas las posiciones del cuerpo de la serpiente
	LinkedList<Point> snakeBody;

	// Posición de la manzana
	int appleX;
	int appleY;
	
	// Puntuación inicial
	int score = 0;
	
	// Colores
	private Color opaqueGreen = new Color(151,141,98);
	private Color darkGreen = new Color(39, 37, 32);
	
	JFrame gameWindow;
	
	// Estado del timer. True = timer activo, False = timer pausado
	boolean timerStatus = true;
	
	public GamePanel(JFrame window) {
		this.gameWindow = window;
		
		// Posición inicial de la cabeza de la serpiente
		snakeX = 250;
		snakeY = 200;
		
		// Cargar imagenes
		snakeHeadIconR = uploadIcon("/images/snakeHeadR.png");
		snakeHeadIconL = uploadIcon("/images/snakeHeadL.png");
		snakeHeadIconU = uploadIcon("/images/snakeHeadU.png");
		snakeHeadIconD = uploadIcon("/images/snakeHeadD.png");
		snakeBodyIcon = uploadIcon("/images/snakeBody.png");
		appleIcon = uploadIcon("/images/Apple.png");
		
		
		// Dirección inicial de movimiento
		direction = 'R';

		// Crear la lista que almacenará el cuerpo de la serpiente
		snakeBody = new LinkedList<Point>();

		// Agregar los primeros segmentos de la serpiente
		snakeBody.add(new Point(250, 200));
		snakeBody.add(new Point(225, 200));
		snakeBody.add(new Point(200, 200));		
		
		createApple();
		
		// Configurar tamaño del panel
		this.setPreferredSize(new Dimension(WIDTH, HEIGHT));

		// Color de fondo verde opaco
		this.setBackground(opaqueGreen);

		// Permitir que el panel reciba eventos de teclado
		this.setFocusable(true);

		// Evita que las teclas de navegación (como el TAB) cambien el foco entre componentes
		setFocusTraversalKeysEnabled(false);

		// Solicitar el foco cuando el panel ya esté visible
		SwingUtilities.invokeLater(() -> requestFocusInWindow());

		// Listener para detectar las teclas presionadas
		this.addKeyListener(new KeyAdapter() {

			@Override
			public void keyPressed(KeyEvent e) {
				
				// Cambiar la dirección dependiendo de la tecla presionada
				switch (e.getKeyCode()) {
				case KeyEvent.VK_LEFT:
					if(direction != 'R') {
						direction = 'L';
					}
					break;

				case KeyEvent.VK_RIGHT:
					if(direction != 'L') {
						direction = 'R';
					}
					break;

				case KeyEvent.VK_UP:
					if(direction != 'D') {
						direction = 'U';
					}
					break;

				case KeyEvent.VK_DOWN:
					if(direction != 'U') {
						direction = 'D';
					}
					break;
				
				case KeyEvent.VK_P:
					//pause = 'P';
					pause();
					break;
				}
			}
		});

		// Timer que ejecuta el ciclo del juego cada 150 ms
		timer = new Timer(milliS, e -> {
			move();     // Actualiza la posición de la serpiente
			repaint();  // Redibuja el panel (se ejecuta paintComponent)
			confirmCollisions(); // Agrupa todos los métodos de comprobación de colisiones
		});                                          
		timer.start(); // Inicia el timer
	}
	
	// Checar para que funcione que pause como metodo
//	public boolean pause() {
//		if(pause == 'P') {
//			timer();
//			return true;
//		}
//		return false;
//	}
	
	// Método que se encarga de iniciar o pausar el timer
	/*public void timer() {
		if(timerStatus == true) {
			timer.stop();
			timerStatus = false;
			repaint();
		} else {
			timer.start();
			timerStatus = true;
		}
	}*/
	
	// Metodo para pausar
	public boolean pause() {
	    if (timer.isRunning()) {
	        timer.stop();
	        timerStatus = false;
	        repaint(); 
	        return true;
	    } else {
	        timer.start();
	        timerStatus = true;
	        repaint();
	        return false;
	    }
	}
	
	// Método encargado de dibujar los elementos del juego
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		// Barra oscura donde va la puntuación
		g.setColor(darkGreen);
		g.fillRect(0, 0, WIDTH, 50);
		
		// Dibujar la puntuación
		g.setColor(opaqueGreen);
	    g.setFont(generalFont);
	    int textY = 50;
	    g.drawString("SCORE", 20, textY);
	    
	    String scoreString = String.valueOf(score);
	    FontMetrics metrics = g.getFontMetrics(generalFont);
	    
	    int scoreX = WIDTH - metrics.stringWidth(scoreString) - 20;
	    
	    g.drawString(scoreString, scoreX, textY);
		
		// Recorrer todas las partes de la serpiente
		for (int i = 0; i < snakeBody.size(); i++) {

			// La cabeza se dibuja depende la dirección a la que vaya la serpiente
			if (i == 0) {
				switch(direction) {
				case 'R':
					g.drawImage(snakeHeadIconR,
							snakeBody.get(i).x,
							snakeBody.get(i).y,
							UNIT_SIZE, UNIT_SIZE,
							this);
					break;
					
				case 'L':
					g.drawImage(snakeHeadIconL,
							snakeBody.get(i).x,
							snakeBody.get(i).y,
							UNIT_SIZE, UNIT_SIZE,
							this);
					break;
					
				case 'U':
					g.drawImage(snakeHeadIconU,
							snakeBody.get(i).x,
							snakeBody.get(i).y,
							UNIT_SIZE, UNIT_SIZE,
							this);
					break;
				case 'D':
					g.drawImage(snakeHeadIconD,
							snakeBody.get(i).x,
							snakeBody.get(i).y,
							UNIT_SIZE, UNIT_SIZE,
							this);
					break;
					
				}
			}
			
			// El resto del cuerpo se dibuja
			else {
				g.drawImage(snakeBodyIcon,
						snakeBody.get(i).x,
						snakeBody.get(i).y,
						UNIT_SIZE, UNIT_SIZE,
						this);
			}

		}
		
		// Dibujar la manzana
		g.drawImage(appleIcon, appleX, appleY, UNIT_SIZE, UNIT_SIZE, this);
		
		if(timerStatus == false) {
			g.setColor(darkGreen);
			g.setFont(gameFont);
			metrics = g.getFontMetrics(gameFont);
			int x = (WIDTH - metrics.stringWidth("PAUSE")) / 2;
			int y = HEIGHT / 2;
			g.drawString("PAUSE",x,y);
		}
	}
	
	// Carga las imagenes que se le pasan como string
	public Image uploadIcon(String source) {
		try {
			return new ImageIcon(getClass().getResource(source)).getImage(); 
		} catch(Exception ex) {
			System.out.println("Sin imágen encontrada.");
			return null;
		}
	}
	
	// Manda a la ventana de Game Over y reproduce un sonido
	public void gameOver() {
		playSound("/sounds/gameOver.wav");
		timer.stop();
		GameOver finalWindow = new GameOver(gameWindow, score);
		finalWindow.setVisible(true);
	}
	
	// Método que actualiza la posición de la serpiente
	public void move() {

		// Cambiar la posición de la cabeza dependiendo de la dirección
		switch (direction) {
		case 'U':
			snakeY -= UNIT_SIZE;			
			break;

		case 'D':
			snakeY += UNIT_SIZE;
			break;

		case 'L':
			snakeX -= UNIT_SIZE;
			break;

		case 'R':
			snakeX += UNIT_SIZE;
			break;
		}

		// Agregar una nueva cabeza en la posición actual
		snakeBody.addFirst(new Point(snakeX, snakeY));

		// Eliminar el último elemento para mantener el mismo tamaño
		snakeBody.removeLast();
	}
	
	// Crea la coordenadas de la comida en un espacio aleatorio del panel y evita que aparezca
	// en el cuerpo de la serpiente
	public void createApple() {	
		appleX = ((int) (Math.random()* 23) + 1) * 25;
		appleY = ((int) (Math.random()* 23) + 2) * 25;
		
		// Se recorre el cuerpo de la serpiente
		for(int i = 0; i < snakeBody.size(); i++) {
			
			// Se compara las coordenadas de la comida con las coordenadas del cuerpo
			// de la serpiente
			if((appleX == snakeBody.get(i).x) && (appleY == snakeBody.get(i).y)) {
				System.out.println("Se reubicó la manzana.");
				// Se vuelve a llamar el método para que genere otras coordenadas
				// aleatorias para la comida
				createApple();
			}
		}
	}
	
	// Confirma todas las colisiones
	public void confirmCollisions() {
		if(confirmCollisionApple() == true && milliS > 70) {
			milliS *= 0.95;
			timer.setDelay(milliS);
			timer.setInitialDelay(milliS);
			timer.restart();
		}
		
		if(confirmWallCollision() == true || confirmBodyCollision()) {
			gameOver(); // Se cierra el programa si la cabeza de la serpiente colisiona con pared
		}
	}
	
	// Confirma si la cabeza colisiona con la manzana y hace 1 espacio mas grande a la vibora
	public boolean confirmCollisionApple() {
		if((snakeX == appleX) && (snakeY == appleY)) {
			playSound("/sounds/getApple.wav");
			createApple();
			snakeBody.add(new Point(snakeBody.get(snakeBody.size() - 1))); // Agrega el nuevo punto al final de la lista
			score += 5;
			return true;
		} else {
			return false;
		}
	}
	
	// Confirma si la serpiente colisiona con una pared
	public boolean confirmWallCollision() {
		if(snakeX < 0 || snakeX == WIDTH) {
			return true;
		} else if (snakeY < 50 || snakeY == HEIGHT) {
			return true;
		}
		return false;
	}
	
	// Confirma si la cabeza colisiona con el resto del cuerpo
	// No se toman los puntos, se toman las coordenadas para poder comparar
	public boolean confirmBodyCollision() {
		for(int i = 1; i < snakeBody.size(); i++) {
			if((snakeX == snakeBody.get(i).x) && (snakeY == snakeBody.get(i).y)) {
				return true;
			}
		}
		return false;
	}
	
	// Método para reproducir los sonidos
	public void playSound(String urlSound) {
		
        URL soundURL = getClass().getResource(urlSound);
        try {
        	 if (soundURL != null) {
                 AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundURL);
                 Clip clip = AudioSystem.getClip();
                 clip.open(audioIn);
                 clip.start(); // Reproduce el sonido una vez
             } else {
                 System.out.println("No se encontró el sonido");
             }
        } catch (Exception e) {
        	System.out.println("No se pudo reproducir el sonido");
        }
       
	}
}
