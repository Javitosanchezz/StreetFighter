package ModoHistoria;

import java.awt.EventQueue;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.JTextArea;

import Clases.Combate;
import Clases.Historia;
import Clases.Personaje;
import PantallaInicio.PantallaInicioJFrame;

public class CombateJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private Combate combate;
	private JLabel lbl_vidaJugador;
	private JLabel lbl_vidaRival;
	private JLabel lbl_cansancioJugador;
	private JLabel lbl_cansancioRival;
	private JLabel lbl_mensaje;
	private JLabel lbl_estadoJugador;
	private JLabel lbl_estadoRival;
	private JTextArea txt_historial;
	private JProgressBar barraVidaJugador;
	private JProgressBar barraVidaRival;
	private JProgressBar barraCansancioJugador;
	private JProgressBar barraCansancioRival;
	private JButton btn_atacar;
	private JButton btn_defender;
	private JButton btn_descansar;
	private JButton btn_volver;
	private Random random;
	private Historia historia;
	private int turnos;
	private int danoTotalJugador;
	private int danoTotalRival;
	private int danoBloqueadoJugador;
	private int danoBloqueadoRival;
	private String accionesUsadas;

	public CombateJFrame(Personaje jugador, Personaje rival) {
		this(jugador, rival, null);
	}

	public CombateJFrame(Personaje jugador, Personaje rival, Historia historia) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		getContentPane().setLayout(null);

		combate = new Combate(jugador, rival);
		random = new Random();
		this.historia = historia;
		this.turnos = 0;
		this.danoTotalJugador = 0;
		this.danoTotalRival = 0;
		this.danoBloqueadoJugador = 0;
		this.danoBloqueadoRival = 0;
		this.accionesUsadas = "";

		JLabel lbl_jugador = new JLabel(jugador.getNombre());
		lbl_jugador.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_jugador.setForeground(Color.WHITE);
		lbl_jugador.setFont(new Font("Tahoma", Font.BOLD, 20));
		lbl_jugador.setBounds(80, 15, 300, 35);
		getContentPane().add(lbl_jugador);

		JLabel lbl_rival = new JLabel(rival.getNombre() + " (CPU)");
		lbl_rival.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_rival.setForeground(Color.WHITE);
		lbl_rival.setFont(new Font("Tahoma", Font.BOLD, 20));
		lbl_rival.setBounds(650, 15, 300, 35);
		getContentPane().add(lbl_rival);

		JLabel lbl_fotoJugador = new JLabel("");
		lbl_fotoJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_fotoJugador.setIcon(new ImageIcon(CombateJFrame.class.getResource(obtenerImagen(jugador.getNombre()))));
		lbl_fotoJugador.setBounds(188, 55, 84, 81);
		getContentPane().add(lbl_fotoJugador);

		JLabel lbl_fotoRival = new JLabel("");
		lbl_fotoRival.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_fotoRival.setIcon(new ImageIcon(CombateJFrame.class.getResource(obtenerImagen(rival.getNombre()))));
		lbl_fotoRival.setBounds(758, 55, 84, 81);
		getContentPane().add(lbl_fotoRival);

		JLabel lbl_vidaJugadorTexto = new JLabel("Vida");
		lbl_vidaJugadorTexto.setForeground(Color.WHITE);
		lbl_vidaJugadorTexto.setBounds(80, 145, 100, 25);
		getContentPane().add(lbl_vidaJugadorTexto);

		barraVidaJugador = new JProgressBar(0, 100);
		barraVidaJugador.setBounds(80, 170, 300, 25);
		getContentPane().add(barraVidaJugador);

		lbl_vidaJugador = new JLabel("100 / 100");
		lbl_vidaJugador.setForeground(Color.WHITE);
		lbl_vidaJugador.setBounds(390, 170, 100, 25);
		getContentPane().add(lbl_vidaJugador);

		JLabel lbl_vidaRivalTexto = new JLabel("Vida");
		lbl_vidaRivalTexto.setForeground(Color.WHITE);
		lbl_vidaRivalTexto.setBounds(650, 145, 100, 25);
		getContentPane().add(lbl_vidaRivalTexto);

		barraVidaRival = new JProgressBar(0, 100);
		barraVidaRival.setBounds(650, 170, 300, 25);
		getContentPane().add(barraVidaRival);

		lbl_vidaRival = new JLabel("100 / 100");
		lbl_vidaRival.setForeground(Color.WHITE);
		lbl_vidaRival.setBounds(540, 170, 100, 25);
		getContentPane().add(lbl_vidaRival);

		JLabel lbl_cansancioJugadorTexto = new JLabel("Cansancio");
		lbl_cansancioJugadorTexto.setForeground(Color.WHITE);
		lbl_cansancioJugadorTexto.setBounds(80, 215, 100, 25);
		getContentPane().add(lbl_cansancioJugadorTexto);

		barraCansancioJugador = new JProgressBar(0, 100);
		barraCansancioJugador.setBounds(80, 240, 300, 25);
		getContentPane().add(barraCansancioJugador);

		lbl_cansancioJugador = new JLabel("100 / 100");
		lbl_cansancioJugador.setForeground(Color.WHITE);
		lbl_cansancioJugador.setBounds(390, 240, 100, 25);
		getContentPane().add(lbl_cansancioJugador);

		JLabel lbl_cansancioRivalTexto = new JLabel("Cansancio");
		lbl_cansancioRivalTexto.setForeground(Color.WHITE);
		lbl_cansancioRivalTexto.setBounds(650, 215, 100, 25);
		getContentPane().add(lbl_cansancioRivalTexto);

		barraCansancioRival = new JProgressBar(0, 100);
		barraCansancioRival.setBounds(650, 240, 300, 25);
		getContentPane().add(barraCansancioRival);

		lbl_cansancioRival = new JLabel("100 / 100");
		lbl_cansancioRival.setForeground(Color.WHITE);
		lbl_cansancioRival.setBounds(540, 240, 100, 25);
		getContentPane().add(lbl_cansancioRival);

		lbl_mensaje = new JLabel("El combate comienza");
		lbl_mensaje.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_mensaje.setForeground(Color.WHITE);
		lbl_mensaje.setFont(new Font("Tahoma", Font.BOLD, 16));
		lbl_mensaje.setBounds(130, 305, 780, 25);
		getContentPane().add(lbl_mensaje);

		txt_historial = new JTextArea("");
		txt_historial.setEditable(false);
		txt_historial.setLineWrap(true);
		txt_historial.setWrapStyleWord(true);
		txt_historial.setForeground(Color.WHITE);
		txt_historial.setOpaque(false);
		txt_historial.setFont(new Font("Tahoma", Font.BOLD, 12));
		txt_historial.setBounds(130, 330, 780, 100);
		getContentPane().add(txt_historial);

		lbl_estadoJugador = new JLabel("");
		lbl_estadoJugador.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_estadoJugador.setForeground(Color.WHITE);
		lbl_estadoJugador.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_estadoJugador.setBounds(80, 275, 300, 30);
		getContentPane().add(lbl_estadoJugador);

		lbl_estadoRival = new JLabel("");
		lbl_estadoRival.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_estadoRival.setForeground(Color.WHITE);
		lbl_estadoRival.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_estadoRival.setBounds(650, 275, 300, 30);
		getContentPane().add(lbl_estadoRival);

		btn_atacar = new JButton("ATACAR");
		btn_atacar.setBackground(new Color(170, 0, 0));
		btn_atacar.setForeground(Color.WHITE);
		btn_atacar.setBounds(250, 440, 150, 45);
		btn_atacar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				realizarAccion("ATACAR");
			}
		});
		getContentPane().add(btn_atacar);

		btn_defender = new JButton("DEFENDER");
		btn_defender.setBackground(new Color(170, 0, 0));
		btn_defender.setForeground(Color.WHITE);
		btn_defender.setBounds(443, 440, 150, 45);
		btn_defender.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				realizarAccion("DEFENDER");
			}
		});
		getContentPane().add(btn_defender);

		btn_descansar = new JButton("DESCANSAR");
		btn_descansar.setBackground(new Color(170, 0, 0));
		btn_descansar.setForeground(Color.WHITE);
		btn_descansar.setBounds(636, 440, 150, 45);
		btn_descansar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				realizarAccion("DESCANSAR");
			}
		});
		getContentPane().add(btn_descansar);

		btn_volver = new JButton("VOLVER AL MENU");
		btn_volver.setBackground(new Color(70, 0, 70));
		btn_volver.setForeground(Color.WHITE);
		btn_volver.setBounds(410, 505, 215, 30);
		btn_volver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finalizarCombate();
			}
		});
		getContentPane().add(btn_volver);

		actualizarPantalla();

		JLabel lbl_fondo = new JLabel("");
		lbl_fondo.setIcon(new ImageIcon(CombateJFrame.class.getResource("/Imagenes/FONDO_BATALLA.png")));
		lbl_fondo.setBounds(0, 0, 1022, 548);
		getContentPane().add(lbl_fondo);
		getContentPane().setComponentZOrder(lbl_fondo, getContentPane().getComponentCount() - 1);
		setResizable(false);
	}

	private void realizarAccion(String accionJugador) {
		if (combate.haTerminado()) {
			return;
		}

		String accionRival = obtenerAccionCPU();
		combate.realizarTurno(accionJugador, accionRival);
		turnos = turnos + 1;
		danoTotalJugador = danoTotalJugador + combate.getDanoJugador();
		danoTotalRival = danoTotalRival + combate.getDanoRival();
		danoBloqueadoJugador = danoBloqueadoJugador + combate.getDanoBloqueadoJugador();
		danoBloqueadoRival = danoBloqueadoRival + combate.getDanoBloqueadoRival();
		accionesUsadas = accionesUsadas + "J:" + obtenerAbreviatura(accionJugador) + " CPU:" + obtenerAbreviatura(accionRival) + " | ";
		actualizarPantalla();

		if (combate.haTerminado()) {
			String ganador = combate.obtenerGanador();
			if (historia != null && ganador.equals(historia.getJugador().getNombre())) {
				historia.registrarVictoria();
				if (historia.haTerminado()) {
					historia.guardarDesbloqueadosPermanentes();
					lbl_mensaje.setText("Ganador: " + ganador + " - " + historia.obtenerFinalHistoria());
					btn_volver.setText("FINALIZAR HISTORIA");
				} else {
					lbl_mensaje.setText("Ganador: " + ganador + " | Combate ganado. Pulsa para continuar");
					btn_volver.setText("SIGUIENTE COMBATE");
				}
			} else if (historia != null) {
				lbl_mensaje.setText("Ganador: " + ganador + " | Has perdido. La historia vuelve a empezar");
			} else {
				lbl_mensaje.setText("Ganador: " + ganador);
			}
			mostrarHistorial();
			if (combate.getVidaJugador() <= 0) {
				lbl_estadoJugador.setText("DERROTADO");
			}
			if (combate.getVidaRival() <= 0) {
				lbl_estadoRival.setText("DERROTADO");
			}
			btn_atacar.setEnabled(false);
			btn_defender.setEnabled(false);
			btn_descansar.setEnabled(false);
		}
	}

	private String obtenerAccionCPU() {
		int numero = random.nextInt(3);
		if (numero == 0) {
			return "ATACAR";
		}
		if (numero == 1) {
			return "DEFENDER";
		}
		return "DESCANSAR";
	}

	private String obtenerAbreviatura(String accion) {
		if (accion.equals("ATACAR")) {
			return "ATQ";
		}
		if (accion.equals("DEFENDER")) {
			return "DEF";
		}
		return "DES";
	}

	private void actualizarPantalla() {
		int vidaJugador = combate.getVidaJugador();
		int vidaRival = combate.getVidaRival();
		int cansancioJugador = combate.getCansancioJugador();
		int cansancioRival = combate.getCansancioRival();

		barraVidaJugador.setValue(vidaJugador);
		barraVidaRival.setValue(vidaRival);
		barraCansancioJugador.setValue(cansancioJugador);
		barraCansancioRival.setValue(cansancioRival);
		lbl_vidaJugador.setText(vidaJugador + " / 100");
		lbl_vidaRival.setText(vidaRival + " / 100");
		lbl_cansancioJugador.setText(cansancioJugador + " / 100");
		lbl_cansancioRival.setText(cansancioRival + " / 100");
		lbl_mensaje.setText(combate.getMensaje());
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

	private void volverAlMenu() {
		PantallaInicioJFrame inicio = new PantallaInicioJFrame();
		dispose();
		inicio.setVisible(true);
	}

	private void mostrarHistorial() {
		String texto = "Turnos: " + turnos
				+ " | Daño jugador: " + danoTotalJugador
				+ " | Daño CPU: " + danoTotalRival
				+ " | Daño bloqueado jugador: " + danoBloqueadoJugador
				+ " | Daño bloqueado CPU: " + danoBloqueadoRival
				+ "\nAcciones: " + accionesUsadas;
		txt_historial.setText(texto);
	}

	private void finalizarCombate() {
		if (historia != null && combate.obtenerGanador().equals(historia.getJugador().getNombre()) && !historia.haTerminado()) {
			Personaje siguienteRival = historia.getRivalActual();
			CombateJFrame siguiente = new CombateJFrame(historia.getJugador(), siguienteRival, historia);
			dispose();
			siguiente.setVisible(true);
			return;
		}
		if (historia != null && !combate.obtenerGanador().equals(historia.getJugador().getNombre())) {
			SeleccionHistoriaJFrame seleccion = new SeleccionHistoriaJFrame();
			dispose();
			seleccion.setVisible(true);
			return;
		}
		volverAlMenu();
	}

	public static void mostrar(Personaje jugador, Personaje rival) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				CombateJFrame frame = new CombateJFrame(jugador, rival);
				frame.setVisible(true);
			}
		});
	}
}
