package PantallaInicio;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import InformacionyAyuda.InformacionyAyudaJFrame;

import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PantallaInicioJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaInicioJFrame frame = new PantallaInicioJFrame();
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
	public PantallaInicioJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_historia = new JButton("MODO HISTORIA");
		btn_historia.setFont(new Font("Tahoma", Font.BOLD, 18));
		btn_historia.setBounds(62, 206, 298, 70);
		contentPane.add(btn_historia);
		
		JButton btn_enfrentamiento = new JButton("ENFRENTAMIENTO");
		btn_enfrentamiento.setFont(new Font("Tahoma", Font.BOLD, 18));
		btn_enfrentamiento.setBounds(62, 286, 298, 70);
		contentPane.add(btn_enfrentamiento);
		
		JButton btn_descripcion = new JButton("Descripcion de Personajes");
		btn_descripcion.setFont(new Font("Tahoma", Font.BOLD, 16));
		btn_descripcion.setBounds(62, 366, 298, 70);
		contentPane.add(btn_descripcion);
		
		JButton btn_informacion = new JButton("Informacion o Ayuda");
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
		lblNewLabel.setIcon(new ImageIcon(PantallaInicioJFrame.class.getResource("/Imagenes/Ryu_y_M_Bison_1022x548.png")));
		lblNewLabel.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel);
		
		setResizable(false);

	}
}
