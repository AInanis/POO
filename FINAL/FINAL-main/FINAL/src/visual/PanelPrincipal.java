package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelPrincipal extends JPanel {

	private static final long serialVersionUID = 1L;

	public PanelPrincipal(JFrame marco){
		setBackground(new Color(237, 202, 238));
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Censo CABA ");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(212, 118, 286, 68);
		add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Comuna");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PanelTablaComuna(marco));
				marco.validate();
			}
		});
		btnNewButton.setBounds(131, 203, 105, 38);
		add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Barrio");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PanelTablaBarrio(marco));
				marco.validate();
			}
		});
		btnNewButton_1.setBounds(335, 203, 94, 38);
		add(btnNewButton_1);
		JButton btnNewButton_2 = new JButton("Persona");
		btnNewButton_2.setBounds(242, 271, 89, 38);
		add(btnNewButton_2);
		

	}
}
