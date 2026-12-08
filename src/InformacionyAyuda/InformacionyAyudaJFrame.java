package InformacionyAyuda;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import PantallaInicio.PantallaInicioJFrame;

import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class InformacionyAyudaJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InformacionyAyudaJFrame frame = new InformacionyAyudaJFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InformacionyAyudaJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lbl_info = new JLabel();

		lbl_info.setVerticalAlignment(SwingConstants.TOP);

		lbl_info.setText("<html>"
		    + "<div style='width:900px; color:white; text-align:center;'>"
		
		    + "<h2 style='color:#FFA500; margin:4px;'>INFORMACIÓN Y AYUDA</h2>"
		
		    + "<h3 style='color:#FFA500; margin:5px;'>1. OBJETIVO DEL JUEGO</h3>"
		    + "Street Fighter es un juego de lucha en el que tendrás que enfrentarte a diferentes rivales.<br>"
		    + "Utiliza las habilidades de tu personaje para derrotar a tus oponentes y convertirte en campeón."
		
		    + "<h3 style='color:#FFA500; margin:5px;'>2. MODOS DE JUEGO</h3>"
		
		    + "<b>MODO HISTORIA</b><br>"
		    + "- Elige uno de los personajes disponibles.<br>"
		    + "- Enfréntate a cinco rivales aleatorios.<br>"
		    + "- Derrota finalmente al jefe final, M. Bison.<br>"
		    + "- Desbloquea nuevos personajes consiguiendo victorias.<br>"
		
		    + "<b>MODO ENFRENTAMIENTO</b><br>"
		    + "- Selecciona tu propio luchador.<br>"
		    + "- Elige al rival al que quieres enfrentarte.<br>"
		    + "- Disfruta de un combate individual contra la CPU."
		
		    + "<h3 style='color:#FFA500; margin:5px;'>3. ACCIONES DE COMBATE</h3>"
		
		    + "<b>ATACAR:</b> Realiza un golpe al rival utilizando tu atributo de potencia. Consumirás energía al atacar.<br>"
		    + "<b>DEFENDER:</b> Intenta bloquear o esquivar el ataque del contrario utilizando tu velocidad.<br>"
		    + "<b>DESCANSAR:</b> Recupera energía utilizando tu atributo físico, pero quedarás expuesto a los ataques del rival."
		
		    + "<h3 style='color:#FFA500; margin:5px;'>5. REGLAS DEL COMBATE</h3>"
		    + "Los dos luchadores empiezan con 100 de vida y 100 de cansancio.<br>"
		    + "El valor de cada acción se calcula aleatoriamente entre el 50% y el 100% del atributo correspondiente.<br>"
		    + "Si atacas, gastas el valor obtenido de tu cansancio y haces ese daño al rival si está descansando.<br>"
		    + "Si el rival se defiende, el daño es la diferencia entre ataque y defensa; si el ataque no supera la defensa, no hay daño.<br>"
		    + "Defender gasta la mitad de la velocidad, redondeando hacia arriba. Descansar recupera cansancio hasta 100.<br>"
		    + "Si no tienes cansancio suficiente para atacar o defender, pierdes ese turno. La CPU elige su acción automáticamente.<br>"
		    + "Si los dos luchadores mueren en el mismo turno, gana quien haya hecho más daño en ese turno; si empatan, gana el jugador."
		
		    + "<h3 style='color:#FFA500; margin:5px;'>4. ATRIBUTOS DE LOS PERSONAJES</h3>"
		
		    + "<b>POTENCIA:</b> Determina la fuerza de los ataques.<br>"
		    + "<b>VELOCIDAD:</b> Determina la capacidad de defensa.<br>"
		    + "<b>FÍSICO:</b> Determina la capacidad de recuperación de energía."
		
		    + "<h3 style='color:#FFA500; margin:5px;'>¡CONVIÉRTETE EN EL CAMPEÓN!</h3>"
		    + "Administra bien tu energía, combina ataques y defensas y aprovecha los momentos adecuados para descansar."
		
		    + "</div></html>");

		lbl_info.setToolTipText("");
		lbl_info.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_info.setBounds(-61, 10, 1098, 478);
		contentPane.add(lbl_info);
		
		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(InformacionyAyudaJFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
		btn_atras.setFont(new Font("Tahoma", Font.BOLD, 11));
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				PantallaInicioJFrame inicio = new PantallaInicioJFrame();
				
				dispose();
				inicio.setVisible(true);
			}
		});
		btn_atras.setBounds(418, 498, 193, 28);
		contentPane.add(btn_atras);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(InformacionyAyudaJFrame.class.getResource("/Imagenes/FONDO.png")));
		lblNewLabel.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel);
		
		setResizable(false);

	}
}
