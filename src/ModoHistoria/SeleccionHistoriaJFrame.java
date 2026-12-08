package ModoHistoria;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

import Clases.Historia;
import Clases.Personaje;
import PantallaInicio.PantallaInicioJFrame;

public class SeleccionHistoriaJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private Personaje jugadorSeleccionado;
	private JLabel lbl_seleccion;
	private JLabel lbl_info;
	private JButton btn_comenzar;

	public SeleccionHistoriaJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		getContentPane().setLayout(null);

		if (PantallaInicioJFrame.personajes.size() == 0) {
			PantallaInicioJFrame.cargarpersonajes();
		}

		JLabel lbl_titulo = new JLabel("");
		lbl_titulo.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_titulo.setForeground(new Color(255, 165, 0));
		lbl_titulo.setFont(new Font("Tahoma", Font.BOLD, 22));
		lbl_titulo.setBounds(330, 160, 365, 35);
		getContentPane().add(lbl_titulo);

		lbl_seleccion = new JLabel("Pulsa la foto de tu luchador");
		lbl_seleccion.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_seleccion.setForeground(Color.WHITE);
		lbl_seleccion.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbl_seleccion.setBounds(270, 200, 485, 30);
		getContentPane().add(lbl_seleccion);

		lbl_info = new JLabel("Selecciona un personaje para ver sus datos");
		lbl_info.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_info.setForeground(Color.WHITE);
		lbl_info.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lbl_info.setVerticalAlignment(SwingConstants.TOP);
		lbl_info.setBounds(80, 410, 860, 40);
		getContentPane().add(lbl_info);

		crearBotonesIniciales();

		btn_comenzar = new JButton("COMENZAR HISTORIA");
		btn_comenzar.setEnabled(false);
		btn_comenzar.setBackground(new Color(170, 0, 0));
		btn_comenzar.setForeground(Color.WHITE);
		btn_comenzar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_comenzar.setFocusPainted(false);
		btn_comenzar.setBounds(390, 455, 255, 38);
		btn_comenzar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				comenzarHistoria();
			}
		});
		getContentPane().add(btn_comenzar);

		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(SeleccionHistoriaJFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
		btn_atras.setToolTipText("Volver al menú principal");
		btn_atras.getAccessibleContext().setAccessibleName("Volver al menú principal");
		btn_atras.setBounds(405, 510, 193, 28);
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				volverAlMenu();
			}
		});
		getContentPane().add(btn_atras);

		JLabel lbl_fondo = new JLabel("");
		lbl_fondo.setIcon(new ImageIcon(SeleccionHistoriaJFrame.class.getResource("/Imagenes/ELEGIR_PERSONAJES.png")));
		lbl_fondo.setBounds(0, 0, 1022, 548);
		getContentPane().add(lbl_fondo);
		getContentPane().setComponentZOrder(lbl_fondo, getContentPane().getComponentCount() - 1);

		setResizable(false);
	}

	private void crearBotonesIniciales() {
		ArrayList<Personaje> disponibles = Historia.obtenerPersonajesDisponibles(PantallaInicioJFrame.personajes);
		for (int i = 0; i < disponibles.size(); i++) {
			Personaje personaje = disponibles.get(i);
			JButton boton = crearBotonPersonaje(personaje, i);
			getContentPane().add(boton);
		}
	}

	private JButton crearBotonPersonaje(final Personaje personaje, int posicion) {
		JButton boton = new JButton("");
		ImageIcon iconoOriginal = new ImageIcon(SeleccionHistoriaJFrame.class.getResource(obtenerImagen(personaje.getNombre())));
		Image imagen = iconoOriginal.getImage().getScaledInstance(55, 53, Image.SCALE_SMOOTH);
		boton.setIcon(new ImageIcon(imagen));
		int columna = posicion % 5;
		int fila = posicion / 5;
		boton.setBounds(335 + columna * 70, 240 + fila * 58, 55, 53);
		boton.setToolTipText(personaje.getNombre());
		boton.getAccessibleContext().setAccessibleName(personaje.getNombre());
		boton.setFocusPainted(false);
		boton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				jugadorSeleccionado = personaje;
				lbl_seleccion.setText("Seleccionado: " + personaje.getNombre());
				lbl_info.setText(obtenerResumen(personaje));
				btn_comenzar.setEnabled(true);
				JOptionPane.showMessageDialog(SeleccionHistoriaJFrame.this, obtenerInformacion(personaje), "Información del personaje", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		return boton;
	}

	private String obtenerImagen(String nombre) {
		if (nombre.equalsIgnoreCase("RYU")) {
			return "/Imagenes/RYU_borde_rojo_84x81.png";
		} else if (nombre.equalsIgnoreCase("KEN")) {
			return "/Imagenes/KEN_fondo_morado_borde_rojo_84x81.png";
		} else if (nombre.equalsIgnoreCase("GUILE")) {
			return "/Imagenes/GUILE_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("CHUN-LI")) {
			return "/Imagenes/CHUN_LI_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("HONDA")) {
			return "/Imagenes/HONDA_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("DHALSIM")) {
			return "/Imagenes/DHALSIM_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("BLANKA")) {
			return "/Imagenes/BLANKA_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("VEGA")) {
			return "/Imagenes/VEGA_borde_rojo_84x81.png";
		} else if (nombre.equalsIgnoreCase("ZANGIEF")) {
			return "/Imagenes/ZANGIEF_borde_rojo_84x81.png";
		} else if (nombre.equalsIgnoreCase("DEE JAY")) {
			return "/Imagenes/DEE_JAY_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("T.HAWK")) {
			return "/Imagenes/T_HAWK_borde_rojo_84x81.png";
		} else if (nombre.equalsIgnoreCase("CAMMY")) {
			return "/Imagenes/CAMMY_borde_exterior_84x81.png";
		} else if (nombre.equalsIgnoreCase("BALROG")) {
			return "/Imagenes/BALROG_boton_84x81.png";
		} else if (nombre.equalsIgnoreCase("SAGAT")) {
			return "/Imagenes/SAGAT_borde_rojo_84x81.png";
		}
		return "/Imagenes/BISON_bordes_rojos_84x81.png";
	}

	private String obtenerInformacion(Personaje personaje) {
		String descripcion = personaje.getDescripcion();
		descripcion = descripcion.replace("color:white", "color:black");
		descripcion = descripcion.replace("color: white", "color:black");
		return "<html><center><b>" + personaje.getNombre() + "</b> | " + personaje.getNacionalidad()
				+ " | Edad: " + personaje.getEdad() + " | Estatura: " + personaje.getEstatura()
				+ " | Peso: " + personaje.getPeso() + " | Potencia: " + personaje.getPotencia()
				+ " | Velocidad: " + personaje.getVelocidad() + " | Físico: " + personaje.getFisico()
				+ "<br>" + descripcion + "</center></html>";
	}

	private String obtenerResumen(Personaje personaje) {
		return "<html><center>" + personaje.getNombre() + " | " + personaje.getNacionalidad()
				+ " | Potencia: " + personaje.getPotencia() + " | Velocidad: " + personaje.getVelocidad()
				+ " | Físico: " + personaje.getFisico() + "</center></html>";
	}

	private void comenzarHistoria() {
		if (jugadorSeleccionado != null) {
			Historia historia = new Historia(PantallaInicioJFrame.personajes, jugadorSeleccionado);
			Personaje rival = historia.getRivalActual();
			if (rival != null) {
				CombateJFrame combate = new CombateJFrame(jugadorSeleccionado, rival, historia);
				dispose();
				combate.setVisible(true);
			}
		}
	}

	private void volverAlMenu() {
		PantallaInicioJFrame inicio = new PantallaInicioJFrame();
		dispose();
		inicio.setVisible(true);
	}
}
