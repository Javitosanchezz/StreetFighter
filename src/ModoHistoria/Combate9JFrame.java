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

public class Combate9JFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Combate9JFrame frame = new Combate9JFrame();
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
	public Combate9JFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(Combate9JFrame.class.getResource("/Imagenes/ATRAS_AYUDA.png")));
		btn_atras.setFont(new Font("Tahoma", Font.BOLD, 11));
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				ElegirPersonajeJFrame elegir = new ElegirPersonajeJFrame();
				
				dispose();
				elegir.setVisible(true);
			}
		});
		btn_atras.setBounds(418, 498, 193, 28);
		contentPane.add(btn_atras);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(Combate9JFrame.class.getResource("/Imagenes/HONDA_ataque_184x287_EXACTO.png")));
		lblNewLabel.setBounds(169, 68, 208, 540);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("New label");
		lblNewLabel_1.setIcon(new ImageIcon(Combate9JFrame.class.getResource("/Imagenes/escenario_barrio_chino_nocturno_1022x548_EXACTO.png")));
		lblNewLabel_1.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel_1);
		
		setResizable(false);

	}
}
