package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelDetalleComuna extends JPanel {

	private static final long serialVersionUID = 1L;

	/**
	 * Create the panel.
	 */
	public PanelDetalleComuna(JFrame marco) {
		setBackground(new Color(192, 192, 192));
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Detalle comuna");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 23));
		lblNewLabel.setBounds(39, 11, 183, 33);
		add(lblNewLabel);
		
		JButton btnNewButton = new JButton("VOLVER");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PanelTablaComuna(marco));
				marco.validate();
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNewButton.setBounds(24, 349, 89, 23);
		add(btnNewButton);
		
		JLabel lblNewLabel_1 = new JLabel("Sede comunal");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(39, 72, 101, 14);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("cantidad barrios: ");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabel_2.setBounds(39, 128, 134, 14);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("barrios c/ criticidad:");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_3.setBounds(39, 189, 134, 14);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("de atencion prioridad :");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_4.setBounds(39, 256, 216, 14);
		add(lblNewLabel_4);

	}

}
