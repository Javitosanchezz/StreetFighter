package PantallaInicio;

import java.util.*;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Clases.Personaje;
import Enfrentamiento.SeleccionEnfrentamientoJFrame;
import InfoPersonajes.InfoPersonajesJFrame;
import InformacionyAyuda.InformacionyAyudaJFrame;
import ModoHistoria.SeleccionHistoriaJFrame;

import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.awt.event.ActionEvent;

public class PantallaInicioJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public static ArrayList<Personaje> personajes = new ArrayList<Personaje>();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaInicioJFrame frame = new PantallaInicioJFrame();
					frame.setVisible(true);
					
					cargarpersonajes();
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaInicioJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_historia = new JButton("");
		btn_historia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				SeleccionHistoriaJFrame elegir = new SeleccionHistoriaJFrame();
				
				dispose();
				elegir.setVisible(true);
			}
		});
		btn_historia.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/HISTORIA.png")));
		btn_historia.setToolTipText("Abrir modo historia");
		btn_historia.getAccessibleContext().setAccessibleName("Modo Historia");
		btn_historia.setFont(new Font("Tahoma", Font.BOLD, 18));
		btn_historia.setBounds(62, 206, 298, 70);
		contentPane.add(btn_historia);
		
		JButton btn_enfrentamiento = new JButton("");
		btn_enfrentamiento.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				SeleccionEnfrentamientoJFrame enfrentamiento = new SeleccionEnfrentamientoJFrame();
				
				dispose();
				enfrentamiento.setVisible(true);
			}
		});
		btn_enfrentamiento.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/ENFRENTAMIENTO.png")));
		btn_enfrentamiento.setToolTipText("Abrir modo enfrentamiento");
		btn_enfrentamiento.getAccessibleContext().setAccessibleName("Enfrentamiento");
		btn_enfrentamiento.setFont(new Font("Tahoma", Font.BOLD, 18));
		btn_enfrentamiento.setBounds(62, 286, 298, 70);
		contentPane.add(btn_enfrentamiento);
		
		JButton btn_descripcion = new JButton("");
		btn_descripcion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				InfoPersonajesJFrame personajes = new InfoPersonajesJFrame();
				
				dispose();
				personajes.setVisible(true);
			}
		});
		btn_descripcion.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/PERSONAJES.png")));
		btn_descripcion.setToolTipText("Ver descripción de personajes");
		btn_descripcion.getAccessibleContext().setAccessibleName("Descripción de personajes");
		btn_descripcion.setFont(new Font("Tahoma", Font.BOLD, 16));
		btn_descripcion.setBounds(62, 366, 298, 70);
		contentPane.add(btn_descripcion);
		
		JButton btn_informacion = new JButton("");
		btn_informacion.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/AYUDA.png")));
		btn_informacion.setToolTipText("Abrir información y ayuda");
		btn_informacion.getAccessibleContext().setAccessibleName("Información y Ayuda");
		btn_informacion.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				InformacionyAyudaJFrame info = new InformacionyAyudaJFrame();
				dispose();
				info.setVisible(true);
			}
		});
		btn_informacion.setFont(new Font("Tahoma", Font.BOLD, 16));
		btn_informacion.setBounds(62, 446, 298, 70);
		contentPane.add(btn_informacion);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/PantallaInicio.png")));
		lblNewLabel.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel);
		
		setResizable(false);

	}
	
	public static void cargarpersonajes() {
		
		Path path = Path.of("datos", "personajes.txt");
		personajes.clear();
		
		try (InputStreamReader filereader = new InputStreamReader(new FileInputStream(path.toFile()), StandardCharsets.UTF_8);
				BufferedReader bufferedreader = new BufferedReader(filereader);){
			
			String linea;
			
			while((linea = bufferedreader.readLine()) != null) {
				
				String[] datos = linea.split("\\|", -1);
				
				Personaje personaje1 = new Personaje(datos[0], datos[1], Integer.parseInt(datos[2]), Double.parseDouble(datos[3]), Integer.parseInt(datos[4]), Integer.parseInt(datos[5]), Integer.parseInt(datos[6]), Integer.parseInt(datos[7]), datos[8]);
				personajes.add(personaje1);
				
			}
			
			bufferedreader.close();
			filereader.close();
		
		
		
		
		
	}catch(Exception ex) {
		
		System.out.println("HA HABIDO UN ERROR");
		
	}
		
	}
}
