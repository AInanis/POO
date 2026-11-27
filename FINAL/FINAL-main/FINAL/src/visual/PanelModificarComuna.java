package visual;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import modelo.Comuna;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import dao.DAO_Comuna;

public class PanelModificarComuna extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;

    public PanelModificarComuna(JFrame marco, Comuna c) {

        setBackground(new Color(192, 192, 192));
        setLayout(null);

        JLabel lblNewLabel = new JLabel("Modificar comuna");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblNewLabel.setBounds(83, 11, 215, 14);
        add(lblNewLabel);
        JLabel lblNewLabel_1 = new JLabel("Sede comunal");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_1.setBounds(40, 164, 112, 32);
        add(lblNewLabel_1);
        JLabel lblNewLabel_2 = new JLabel("numero comuna:");
        lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_2.setBounds(40, 98, 112, 14);
        add(lblNewLabel_2);
        JLabel lblNewLabel_3 = new JLabel("cantidad Barrios nuevo:");
        lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
        lblNewLabel_3.setBounds(40, 246, 206, 14);
        add(lblNewLabel_3);
        textField = new JTextField();
        textField.setBounds(222, 97, 86, 20);
        add(textField);
        textField.setColumns(10);
        textField_1 = new JTextField();
        textField_1.setBounds(222, 172, 86, 20);
        add(textField_1);
        textField_1.setColumns(10);
        textField_2 = new JTextField();
        textField_2.setBounds(222, 245, 86, 20);
        add(textField_2);
        textField_2.setColumns(10);

       textField.setText(String.valueOf(c.getNumeroComuna()));
        textField_1.setText(c.getSedeComunal());
        textField_2.setText(String.valueOf(c.getCantidadBarrios()));
        JButton btnNewButton = new JButton("VOLVER");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelTablaComuna(marco));
                marco.validate();
            }
        });
        btnNewButton.setBounds(31, 353, 89, 23);
        add(btnNewButton);
        JButton btnNewButton_1 = new JButton("GUARDAR");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                try {
                    String sede = textField_1.getText();
                    int cantidad = Integer.parseInt(textField_2.getText());
                    Comuna nueva = new Comuna(
                        c.getNumeroComuna(),
                        sede,
                        cantidad
                    );

                    DAO_Comuna dao = new DAO_Comuna();
                    dao.actualizarComunaPorParametro(c, nueva);
                    JOptionPane.showMessageDialog(null,"cmuna modificada correctamente");
                    marco.setContentPane(new PanelTablaComuna(marco));
                    marco.validate();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null,
                        "La cantidad de barrios debe ser un número");
                }
            }
        });

        btnNewButton_1.setBounds(188, 353, 89, 23);
        add(btnNewButton_1);
    }
}