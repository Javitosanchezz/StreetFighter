package Enfrentamiento;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import Clases.Personaje;
import ModoHistoria.CombateJFrame;
import PantallaInicio.PantallaInicioJFrame;

public class SeleccionEnfrentamientoJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private Personaje jugadorSeleccionado;
	private Personaje rivalSeleccionado;
	private JLabel lbl_seleccion;
	private JButton btn_comenzar;

	public SeleccionEnfrentamientoJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		getContentPane().setLayout(null);

		if (PantallaInicioJFrame.personajes.size() == 0) {
			PantallaInicioJFrame.cargarpersonajes();
		}

		JLabel lbl_titulo = new JLabel();
		lbl_titulo.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_titulo.setForeground(new Color(255, 165, 0));
		lbl_titulo.setFont(new Font("Tahoma", Font.BOLD, 22));
		lbl_titulo.setBounds(290, 150, 445, 35);
		getContentPane().add(lbl_titulo);

		lbl_seleccion = new JLabel("Pulsa una foto para elegir tu luchador");
		lbl_seleccion.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_seleccion.setForeground(Color.WHITE);
		lbl_seleccion.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbl_seleccion.setBounds(260, 185, 505, 30);
		getContentPane().add(lbl_seleccion);

		crearBotonesPersonajes();

		JLabel lbl_aviso = new JLabel("Cuando elijas jugador y rival, pulsa COMENZAR COMBATE");
		lbl_aviso.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_aviso.setForeground(Color.WHITE);
		lbl_aviso.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbl_aviso.setBounds(245, 425, 530, 25);
		getContentPane().add(lbl_aviso);

		btn_comenzar = new JButton("COMENZAR COMBATE");
		btn_comenzar.setEnabled(false);
		btn_comenzar.setBackground(new Color(170, 0, 0));
		btn_comenzar.setForeground(Color.WHITE);
		btn_comenzar.setFont(new Font("Tahoma", Font.BOLD, 14));
		btn_comenzar.setFocusPainted(false);
		btn_comenzar.setBounds(390, 455, 255, 38);
		btn_comenzar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				comenzarCombate();
			}
		});
		getContentPane().add(btn_comenzar);

		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(SeleccionEnfrentamientoJFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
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
		lbl_fondo.setIcon(new ImageIcon(SeleccionEnfrentamientoJFrame.class.getResource("/Imagenes/ELEGIR_PERSONAJES.png")));
		lbl_fondo.setBounds(0, 0, 1022, 548);
		getContentPane().add(lbl_fondo);
		getContentPane().setComponentZOrder(lbl_fondo, getContentPane().getComponentCount() - 1);

		setResizable(false);
	}

	private void crearBotonesPersonajes() {
		for (int i = 0; i < PantallaInicioJFrame.personajes.size(); i++) {
			Personaje personaje = PantallaInicioJFrame.personajes.get(i);
			JButton boton = crearBotonPersonaje(personaje, i);
			getContentPane().add(boton);
		}
	}

	private JButton crearBotonPersonaje(final Personaje personaje, int posicion) {
		JButton boton = new JButton("");
		ImageIcon iconoOriginal = new ImageIcon(SeleccionEnfrentamientoJFrame.class.getResource(obtenerImagen(personaje.getNombre())));
		Image imagen = iconoOriginal.getImage().getScaledInstance(65, 63, Image.SCALE_SMOOTH);
		boton.setIcon(new ImageIcon(imagen));
		int columna = posicion % 5;
		int fila = posicion / 5;
		boton.setBounds(330 + columna * 75, 220 + fila * 68, 65, 63);
		boton.setToolTipText(personaje.getNombre());
		boton.getAccessibleContext().setAccessibleName(personaje.getNombre());
		boton.setFocusPainted(false);
		boton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				seleccionarPersonaje(personaje);
			}
		});
		return boton;
	}

	private void seleccionarPersonaje(Personaje personaje) {
		if (jugadorSeleccionado == null) {
			jugadorSeleccionado = personaje;
			lbl_seleccion.setText("Jugador: " + personaje.getNombre() + " | Ahora pulsa el rival");
			return;
		}

		rivalSeleccionado = personaje;
		lbl_seleccion.setText("Jugador: " + jugadorSeleccionado.getNombre() + " | Rival: " + personaje.getNombre());
		btn_comenzar.setEnabled(true);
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

	private void comenzarCombate() {
		if (jugadorSeleccionado != null && rivalSeleccionado != null) {
			CombateJFrame combate = new CombateJFrame(jugadorSeleccionado, rivalSeleccionado);
			dispose();
			combate.setVisible(true);
		}
	}

	private void volverAlMenu() {
		PantallaInicioJFrame inicio = new PantallaInicioJFrame();
		dispose();
		inicio.setVisible(true);
	}
}
