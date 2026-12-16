package juego;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class Ventana {
Jugador j1 = new Jugador(); 
Enemigo e1 = new Enemigo();
Random alea= new Random ();

	private JFrame JUEGO;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ventana window = new Ventana();
					window.JUEGO.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ventana() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		
		String nombre; 
		do {
		    nombre = JOptionPane.showInputDialog(
		        null,
		        "Introduce tu nombre:",
		        "Registro de Jugador",
		        JOptionPane.PLAIN_MESSAGE
		      
		    );
		    j1.setNombre(nombre);
		} while (!nombre.matches("^[A-ZÁÉÍÓÚÑ][a-záéíóúñ]{2,6}$"));
		
		//Jugador j1= Jugador (nombre);
		
		JUEGO = new JFrame();
		JUEGO.setTitle("JUEGO");
		JUEGO.getContentPane().setBackground(Color.CYAN);
		JUEGO.getContentPane().setLayout(null);
		
		JButton btnCurarte = new JButton("CURARTE");
		btnCurarte.setBounds(580, 96, 125, 27);
		JUEGO.getContentPane().add(btnCurarte);
		
		JButton btnDefender = new JButton("DEFENDERTE");
		btnDefender.setBounds(345, 96, 125, 27);
		JUEGO.getContentPane().add(btnDefender);
		
		JLabel lblNewLabel = new JLabel("Bienvenido al juego, elige 1 de las 3 opciones para comenzar a jugar");
		lblNewLabel.setFont(new Font("IBM Plex Sans Hebrew", Font.BOLD | Font.ITALIC, 15));
		lblNewLabel.setBounds(12, 0, 593, 69);
		JUEGO.getContentPane().add(lblNewLabel);
		
		JButton btnAtaque = new JButton("ATACAR");
		btnAtaque.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				
				
			}
		});
		btnAtaque.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		btnAtaque.setBounds(110, 96, 125, 27);
		JUEGO.getContentPane().add(btnAtaque);
		JUEGO.setBounds(100, 100, 818, 640);
		JUEGO.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}
}
