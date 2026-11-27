package visual;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JTextField;

import dao.DAO_Comuna;
import modelo.Comuna;

import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class PanelAltaComuna extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	public PanelAltaComuna(JFrame marco) {
		setBackground(new Color(192, 192, 192));
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Crear comuna");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 27));
		lblNewLabel.setBounds(25, 11, 278, 42);
		add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(177, 83, 86, 20);
		add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(177, 144, 86, 20);
		add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(177, 212, 86, 20);
		add(textField_2);
		textField_2.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Numero comuna");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(25, 81, 142, 20);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Sede Comunal");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_2.setBounds(25, 144, 130, 17);
		add(lblNewLabel_2);
		
		JButton btnNewButton = new JButton("VOLVER");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PanelTablaComuna(marco));
				marco.validate();
			}
		});
		btnNewButton.setBounds(289, 317, 89, 23);
		add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("GUARDAR");
		btnNewButton_1.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        int numero = Integer.parseInt(textField.getText());
		        String sede = textField_1.getText();
		        int cantidad = Integer.parseInt(textField_2.getText());

		        Comuna c = new Comuna(numero, sede, cantidad);

		        DAO_Comuna dao = new DAO_Comuna();
		        dao.agregarComuna(c);
		        JOptionPane.showMessageDialog(null, "comuna guardada correctamente");
		        marco.setContentPane(new PanelTablaComuna(marco));
		        marco.validate();
		    }
		});

		btnNewButton_1.setBounds(400, 317, 89, 23);
		add(btnNewButton_1);
		btnNewButton_1.setBounds(400, 317, 89, 23);
		add(btnNewButton_1);
		
		JLabel lblNewLabel_3 = new JLabel("Cantidad barrios");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(24, 212, 118, 17);
		add(lblNewLabel_3);
	
	}
	
}
