package Enfrentamiento;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ModoHistoria.Combate10JFrame;
import ModoHistoria.Combate11JFrame;
import ModoHistoria.Combate12JFrame;
import ModoHistoria.Combate13JFrame;
import ModoHistoria.Combate14JFrame;
import ModoHistoria.Combate15JFrame;
import ModoHistoria.Combate1JFrame;
import ModoHistoria.Combate2JFrame;
import ModoHistoria.Combate3JFrame;
import ModoHistoria.Combate4JFrame;
import ModoHistoria.Combate5JFrame;
import ModoHistoria.Combate6JFrame;
import ModoHistoria.Combate7JFrame;
import ModoHistoria.Combate8JFrame;
import ModoHistoria.Combate9JFrame;
import PantallaInicio.PantallaInicioJFrame;

import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ElegirPersonajeEnfrentamientoJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ElegirPersonajeEnfrentamientoJFrame frame = new ElegirPersonajeEnfrentamientoJFrame();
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
	public ElegirPersonajeEnfrentamientoJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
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
		
		JButton btn_balrog = new JButton("");
		btn_balrog.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate1JFrame combate = new Combate1JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_balrog.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/BALROG_boton_84x81.png")));
		btn_balrog.setBounds(264, 222, 84, 81);
		contentPane.add(btn_balrog);
		
		JButton btn_deejay = new JButton("");
		btn_deejay.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate6JFrame combate = new Combate6JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_deejay.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/CAMMY_borde_exterior_84x81.png")));
		btn_deejay.setBounds(264, 316, 84, 81);
		contentPane.add(btn_deejay);
		
		JButton btn_ryu = new JButton("");
		btn_ryu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate11JFrame combate = new Combate11JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_ryu.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/RYU_borde_rojo_84x81.png")));
		btn_ryu.setBounds(264, 413, 84, 81);
		contentPane.add(btn_ryu);
		
		JButton btn_bison = new JButton("");
		btn_bison.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate2JFrame combate = new Combate2JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_bison.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/CHUN_LI_borde_exterior_84x81.png")));
		btn_bison.setBounds(358, 222, 84, 81);
		contentPane.add(btn_bison);
		
		JButton btn_dhalsim = new JButton("");
		btn_dhalsim.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate7JFrame combate = new Combate7JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_dhalsim.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/DHALSIM_borde_exterior_84x81.png")));
		btn_dhalsim.setBounds(358, 316, 84, 81);
		contentPane.add(btn_dhalsim);
		
		JButton btn_sagat = new JButton("");
		btn_sagat.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate12JFrame combate = new Combate12JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_sagat.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/SAGAT_borde_rojo_84x81.png")));
		btn_sagat.setBounds(358, 413, 84, 81);
		contentPane.add(btn_sagat);
		
		JButton btn_blanka = new JButton("");
		btn_blanka.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate3JFrame combate = new Combate3JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_blanka.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/BLANKA_borde_exterior_84x81.png")));
		btn_blanka.setBounds(452, 222, 84, 81);
		contentPane.add(btn_blanka);
		
		JButton btn_guile = new JButton("");
		btn_guile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate8JFrame combate = new Combate8JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_guile.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/GUILE_borde_exterior_84x81.png")));
		btn_guile.setBounds(452, 316, 84, 81);
		contentPane.add(btn_guile);
		
		JButton btn_thawk = new JButton("");
		btn_thawk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate13JFrame combate = new Combate13JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_thawk.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/T_HAWK_borde_rojo_84x81.png")));
		btn_thawk.setBounds(452, 413, 84, 81);
		contentPane.add(btn_thawk);
		
		JButton btn_cammy = new JButton("");
		btn_cammy.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate4JFrame combate = new Combate4JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_cammy.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/DEE_JAY_borde_exterior_84x81.png")));
		btn_cammy.setBounds(547, 222, 84, 81);
		contentPane.add(btn_cammy);
		
		JButton btn_honda = new JButton("");
		btn_honda.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate9JFrame combate = new Combate9JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_honda.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/HONDA_borde_exterior_84x81.png")));
		btn_honda.setBounds(546, 316, 84, 81);
		contentPane.add(btn_honda);
		
		JButton btn_vega = new JButton("");
		btn_vega.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate14JFrame combate = new Combate14JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_vega.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/VEGA_borde_rojo_84x81.png")));
		btn_vega.setBounds(547, 413, 84, 81);
		contentPane.add(btn_vega);
		
		JButton btn_chunli = new JButton("");
		btn_chunli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate5JFrame combate = new Combate5JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_chunli.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/BISON_borde_exterior_84x81.png")));
		btn_chunli.setBounds(641, 222, 84, 81);
		contentPane.add(btn_chunli);
		
		JButton btn_ken = new JButton("");
		btn_ken.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate10JFrame combate = new Combate10JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_ken.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/KEN_fondo_morado_borde_rojo_84x81.png")));
		btn_ken.setBounds(640, 316, 84, 81);
		contentPane.add(btn_ken);
		
		JButton btn_zangief = new JButton("");
		btn_zangief.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Combate15JFrame combate = new Combate15JFrame();
				
				dispose();
				combate.setVisible(true);
			}
		});
		btn_zangief.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/ZANGIEF_borde_rojo_84x81.png")));
		btn_zangief.setBounds(641, 413, 84, 81);
		contentPane.add(btn_zangief);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(ElegirPersonajeEnfrentamientoJFrame.class.getResource("/Imagenes/ELEGIR_PERSONAJES.png")));
		lblNewLabel.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel);
		
		setResizable(false);

	}
}
