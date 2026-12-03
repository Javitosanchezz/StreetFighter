package ModoHistoria;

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

public class ElegirPersonajeJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ElegirPersonajeJFrame frame = new ElegirPersonajeJFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ElegirPersonajeJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
		btn_atras.setFont(new Font("Tahoma", Font.BOLD, 11));
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				PantallaInicioJFrame inicio = new PantallaInicioJFrame();
				
				dispose();
				inicio.setVisible(true);
			}
		});
		btn_atras.setBounds(405, 510, 193, 28);
		contentPane.add(btn_atras);
		
		JButton btnNewButton = new JButton("");
		btnNewButton.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/BALROG_boton_84x81.png")));
		btnNewButton.setBounds(264, 222, 84, 81);
		contentPane.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("");
		btnNewButton_1.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/DEE_JAY_borde_exterior_84x81.png")));
		btnNewButton_1.setBounds(264, 316, 84, 81);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("");
		btnNewButton_2.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/RYU_borde_rojo_84x81.png")));
		btnNewButton_2.setBounds(264, 413, 84, 81);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("");
		btnNewButton_3.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/BISON_borde_exterior_84x81.png")));
		btnNewButton_3.setBounds(358, 222, 84, 81);
		contentPane.add(btnNewButton_3);
		
		JButton btnNewButton_4 = new JButton("");
		btnNewButton_4.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/DHALSIM_borde_exterior_84x81.png")));
		btnNewButton_4.setBounds(358, 316, 84, 81);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("");
		btnNewButton_5.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/SAGAT_borde_rojo_84x81.png")));
		btnNewButton_5.setBounds(358, 413, 84, 81);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("");
		btnNewButton_6.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/BLANKA_borde_exterior_84x81.png")));
		btnNewButton_6.setBounds(452, 222, 84, 81);
		contentPane.add(btnNewButton_6);
		
		JButton btnNewButton_7 = new JButton("");
		btnNewButton_7.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/GUILE_borde_exterior_84x81.png")));
		btnNewButton_7.setBounds(452, 316, 84, 81);
		contentPane.add(btnNewButton_7);
		
		JButton btnNewButton_8 = new JButton("");
		btnNewButton_8.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/T_HAWK_borde_rojo_84x81.png")));
		btnNewButton_8.setBounds(452, 413, 84, 81);
		contentPane.add(btnNewButton_8);
		
		JButton btnNewButton_9 = new JButton("");
		btnNewButton_9.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/CAMMY_borde_exterior_84x81.png")));
		btnNewButton_9.setBounds(547, 222, 84, 81);
		contentPane.add(btnNewButton_9);
		
		JButton btnNewButton_10 = new JButton("");
		btnNewButton_10.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/HONDA_borde_exterior_84x81.png")));
		btnNewButton_10.setBounds(546, 316, 84, 81);
		contentPane.add(btnNewButton_10);
		
		JButton btnNewButton_11 = new JButton("");
		btnNewButton_11.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/VEGA_borde_rojo_84x81.png")));
		btnNewButton_11.setBounds(547, 413, 84, 81);
		contentPane.add(btnNewButton_11);
		
		JButton btnNewButton_12 = new JButton("");
		btnNewButton_12.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/CHUN_LI_borde_exterior_84x81.png")));
		btnNewButton_12.setBounds(641, 222, 84, 81);
		contentPane.add(btnNewButton_12);
		
		JButton btnNewButton_13 = new JButton("");
		btnNewButton_13.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/KEN_fondo_morado_borde_rojo_84x81.png")));
		btnNewButton_13.setBounds(640, 316, 84, 81);
		contentPane.add(btnNewButton_13);
		
		JButton btnNewButton_14 = new JButton("");
		btnNewButton_14.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/ZANGIEF_borde_rojo_84x81.png")));
		btnNewButton_14.setBounds(641, 413, 84, 81);
		contentPane.add(btnNewButton_14);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(ElegirPersonajeJFrame.class.getResource("/Imagenes/ELEGIR_PERSONAJES.png")));
		lblNewLabel.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel);
		
		setResizable(false);

	}
}
