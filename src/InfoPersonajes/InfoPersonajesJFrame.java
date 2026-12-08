package InfoPersonajes;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Clases.Personaje;
import PantallaInicio.PantallaInicioJFrame;

import java.awt.FlowLayout;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JToolBar;
import javax.swing.JScrollPane;
import javax.swing.JComboBox;
import java.awt.Color;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;

public class InfoPersonajesJFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					InfoPersonajesJFrame frame = new InfoPersonajesJFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public InfoPersonajesJFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1036, 585);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(255, 165, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btn_atras = new JButton("");
		btn_atras.setIcon(new ImageIcon(InfoPersonajesJFrame.class.getResource("/Imagenes/ATRAS_PERSONAJES.png")));
		btn_atras.setFont(new Font("Tahoma", Font.BOLD, 11));
		btn_atras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				PantallaInicioJFrame inicio = new PantallaInicioJFrame();
				
				dispose();
				inicio.setVisible(true);
			}
		});
		btn_atras.setBounds(754, 417, 241, 70);
		contentPane.add(btn_atras);
		
		JLabel lbl_foto = new JLabel("");
		lbl_foto.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_foto.setIcon(null);
		lbl_foto.setBounds(719, 47, 303, 265);
		contentPane.add(lbl_foto);
		
		JComboBox cmb_personajes = new JComboBox();
		
		cmb_personajes.setBounds(95, 47, 194, 28);
		contentPane.add(cmb_personajes);
		
		JLabel lblNewLabel_1 = new JLabel("NOMBRE:");
		lblNewLabel_1.setForeground(new Color(255, 165, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabel_1.setBounds(95, 85, 99, 50);
		contentPane.add(lblNewLabel_1);
		
		JLabel lbl_nombre = new JLabel("");
		lbl_nombre.setForeground(new Color(255, 255, 255));
		lbl_nombre.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_nombre.setBounds(204, 85, 157, 50);
		contentPane.add(lbl_nombre);
		
		JLabel lblNewLabel_2 = new JLabel("EDAD:");
		lblNewLabel_2.setForeground(new Color(255, 165, 0));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_2.setBounds(95, 137, 65, 50);
		contentPane.add(lblNewLabel_2);
		
		JLabel lbl_edad = new JLabel("");
		lbl_edad.setForeground(new Color(255, 255, 255));
		lbl_edad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_edad.setBounds(162, 144, 65, 42);
		contentPane.add(lbl_edad);
		
		JLabel lblNewLabel_4 = new JLabel("ESTATURA:");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_4.setForeground(new Color(255, 165, 0));
		lblNewLabel_4.setBounds(237, 137, 105, 50);
		contentPane.add(lblNewLabel_4);
		
		JLabel lbl_estatura = new JLabel("");
		lbl_estatura.setForeground(new Color(255, 255, 255));
		lbl_estatura.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_estatura.setBounds(356, 137, 78, 50);
		contentPane.add(lbl_estatura);
		
		JLabel lblNewLabel_3 = new JLabel("PESO:");
		lblNewLabel_3.setForeground(new Color(255, 165, 0));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_3.setBounds(451, 137, 65, 50);
		contentPane.add(lblNewLabel_3);
		
		JLabel lbl_peso = new JLabel("");
		lbl_peso.setForeground(new Color(255, 255, 255));
		lbl_peso.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_peso.setBounds(513, 137, 78, 50);
		contentPane.add(lbl_peso);
		
		JLabel lblNewLabel = new JLabel("POTENCIA");
		lblNewLabel.setForeground(new Color(255, 165, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel.setBounds(132, 204, 105, 37);
		contentPane.add(lblNewLabel);
		
		JLabel lblVelocidad = new JLabel("VELOCIDAD");
		lblVelocidad.setForeground(new Color(255, 165, 0));
		lblVelocidad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblVelocidad.setBounds(257, 204, 117, 37);
		contentPane.add(lblVelocidad);
		
		JLabel lblFsico = new JLabel("FÍSICO");
		lblFsico.setForeground(new Color(255, 165, 0));
		lblFsico.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblFsico.setBounds(397, 204, 78, 37);
		contentPane.add(lblFsico);
		
		JLabel lbl_potencia = new JLabel("");
		lbl_potencia.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_potencia.setForeground(new Color(255, 255, 255));
		lbl_potencia.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_potencia.setBounds(132, 249, 96, 50);
		contentPane.add(lbl_potencia);
		
		JLabel lbl_velocidad = new JLabel("");
		lbl_velocidad.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_velocidad.setForeground(new Color(255, 255, 255));
		lbl_velocidad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_velocidad.setBounds(257, 251, 117, 50);
		contentPane.add(lbl_velocidad);
		
		JLabel lbl_fisico = new JLabel("");
		lbl_fisico.setHorizontalAlignment(SwingConstants.CENTER);
		lbl_fisico.setForeground(new Color(255, 255, 255));
		lbl_fisico.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_fisico.setBounds(391, 249, 96, 50);
		contentPane.add(lbl_fisico);
		
		JLabel lblNewLabel_5 = new JLabel("DESCRIPCIÓN");
		lblNewLabel_5.setForeground(new Color(255, 165, 0));
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5.setBounds(95, 343, 142, 42);
		contentPane.add(lblNewLabel_5);
		
		JLabel lbl_descripcion = new JLabel("");
		lbl_descripcion.setHorizontalAlignment(SwingConstants.LEFT);
		lbl_descripcion.setForeground(new Color(255, 255, 255));
		lbl_descripcion.setFont(new Font("Tahoma", Font.BOLD, 13));
		lbl_descripcion.setBounds(95, 383, 626, 104);
		contentPane.add(lbl_descripcion);
		
		JLabel lblNewLabel_6 = new JLabel("NACIONALIDAD:");
		lblNewLabel_6.setForeground(new Color(255, 165, 0));
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_6.setBounds(371, 85, 157, 50);
		contentPane.add(lblNewLabel_6);
		
		JLabel lbl_nacionalidad = new JLabel("");
		lbl_nacionalidad.setForeground(new Color(255, 255, 255));
		lbl_nacionalidad.setFont(new Font("Tahoma", Font.BOLD, 18));
		lbl_nacionalidad.setBounds(538, 85, 162, 50);
		contentPane.add(lbl_nacionalidad);
		
		JLabel lblNewLabel_8 = new JLabel("");
		lblNewLabel_8.setIcon(new ImageIcon(InfoPersonajesJFrame.class.getResource("/Imagenes/FONDO.png")));
		lblNewLabel_8.setBounds(0, 0, 1022, 548);
		contentPane.add(lblNewLabel_8);
		
		setResizable(false);
		if (PantallaInicioJFrame.personajes.size() == 0) {
			PantallaInicioJFrame.cargarpersonajes();
		}
		
		DefaultComboBoxModel<Personaje> modelo = new DefaultComboBoxModel<>();

		for (Personaje p : PantallaInicioJFrame.personajes) {
		    modelo.addElement(p);
		}

		cmb_personajes.setModel(modelo);
		cmb_personajes.setSelectedIndex(-1);
		
		cmb_personajes.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        Personaje personaje = (Personaje) cmb_personajes.getSelectedItem();

		        if (personaje != null) {
		            
		        	lbl_nombre.setText(personaje.getNombre());
		        	lbl_nacionalidad.setText(personaje.getNacionalidad());
		        	lbl_edad.setText(String.valueOf(personaje.getEdad()));
		        	lbl_estatura.setText(String.valueOf(personaje.getEstatura()));
		        	lbl_peso.setText(String.valueOf(personaje.getPeso()));
		        	lbl_potencia.setText(String.valueOf(personaje.getPotencia()));
		        	lbl_velocidad.setText(String.valueOf(personaje.getVelocidad()));
		        	lbl_fisico.setText(String.valueOf(personaje.getFisico()));
		        	lbl_descripcion.setText(personaje.getDescripcion());
		        	
		        	if (lbl_nombre.getText().equalsIgnoreCase("RYU")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/RYU.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("KEN")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/KEN.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("GUILE")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/GUILE.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("CHUN-LI")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/CHUN_LI.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("HONDA")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/HONDA.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("DHALSIM")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/DHALSIM.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("BLANKA")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/BLANKA.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("VEGA")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/VEGA.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("ZANGIEF")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/ZANGIEF.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("DEE JAY")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/DEE_JAY.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("T.HAWK")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/T.HAWK.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("CAMMY")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/CAMMY.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("BALROG")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/BALROG.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("SAGAT")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/SAGAT.png")));
		        	}
		        	else if (lbl_nombre.getText().equalsIgnoreCase("M.BISON")) {
		        	    lbl_foto.setIcon(new ImageIcon(getClass().getResource("/Imagenes/BISON.png")));
		        	}
		        }
		    }
		});

	}
	
	
	
	
}
