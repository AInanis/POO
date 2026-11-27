
package visual;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dao.DAO_Barrio;
import dao.DAO_Comuna;

import modelo.Barrio;
import modelo.Comuna;
import modelo.TrazadoFormal;
import modelo.UrbanizacionPlanificada;
import modelo.ComplejoHabitacional;

public class PanelModificarBarrio extends JPanel {

    private JTextField textField;
    private JTextField textField_1;
    private JTextField textField_2;
    private JTextField textField_3;
    private JTextField textField_4;
    private JTextField textField_5;

    private JComboBox<Integer> comboBox;
    private JComboBox<String> comboBox_1;

    private JCheckBox chckbxNewCheckBox;
    private JCheckBox chckbxConsorsioactivo;

    private Barrio barrioAntes;
    private ArrayList<Comuna> comunas;

    public PanelModificarBarrio(JFrame marco, Barrio b) {

        barrioAntes = b;

        setBackground(new Color(192, 192, 192));
        setLayout(null);

        JLabel titulo = new JLabel("Modificar Barrio");
        titulo.setFont(new Font("Tahoma", Font.PLAIN, 21));
        titulo.setBounds(23, 11, 200, 28);
        add(titulo);

        JLabel lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(23, 63, 96, 20);
        add(lblNombre);

        textField = new JTextField();
        textField.setBounds(116, 62, 150, 20);
        add(textField);

        JLabel lblHectarea = new JLabel("Hectarea");
        lblHectarea.setBounds(23, 106, 96, 20);
        add(lblHectarea);

        textField_1 = new JTextField();
        textField_1.setBounds(116, 105, 150, 20);
        add(textField_1);

        JLabel lblComuna = new JLabel("Comuna");
        lblComuna.setBounds(23, 152, 96, 20);
        add(lblComuna);

        comboBox = new JComboBox<Integer>();
        comboBox.setBounds(116, 150, 150, 22);
        add(comboBox);

        JLabel lblTipo = new JLabel("Tipo barrio");
        lblTipo.setBounds(23, 200, 96, 20);
        add(lblTipo);

        comboBox_1 = new JComboBox<String>();
        comboBox_1.addItem("Trazado formal");
        comboBox_1.addItem("Urbanizacion Planificada");
        comboBox_1.addItem("Complejo Habitacional");
        comboBox_1.setBounds(116, 198, 180, 22);
        comboBox_1.setEnabled(false);
        add(comboBox_1);

        JLabel lblPH = new JLabel("EdificioPH");
        lblPH.setBounds(309, 65, 96, 20);
        add(lblPH);

        textField_2 = new JTextField();
        textField_2.setBounds(419, 62, 86, 20);
        add(textField_2);

        JLabel lblAsfalto = new JLabel("%Asfalto");
        lblAsfalto.setBounds(309, 106, 96, 20);
        add(lblAsfalto);

        textField_3 = new JTextField();
        textField_3.setBounds(419, 105, 86, 20);
        add(textField_3);

        JLabel lblLey = new JLabel("NumLey");
        lblLey.setBounds(309, 149, 96, 20);
        add(lblLey);

        textField_4 = new JTextField();
        textField_4.setBounds(419, 149, 86, 20);
        add(textField_4);

        JLabel lblMonoblock = new JLabel("Monoblock");
        lblMonoblock.setBounds(309, 195, 96, 20);
        add(lblMonoblock);

        textField_5 = new JTextField();
        textField_5.setBounds(419, 194, 86, 20);
        add(textField_5);

        chckbxNewCheckBox = new JCheckBox("ConexAgua");
        chckbxNewCheckBox.setBounds(309, 236, 120, 23);
        add(chckbxNewCheckBox);

        chckbxConsorsioactivo = new JCheckBox("ConsorcioActivo");
        chckbxConsorsioactivo.setBounds(309, 275, 140, 23);
        add(chckbxConsorsioactivo);
        comunas = new DAO_Comuna().consultarComuna();

        for (Comuna c : comunas) {
            comboBox.addItem(c.getNumeroComuna());
        }
        textField.setText(b.getNombre());
        textField_1.setText(String.valueOf(b.getSuperficieHectareas()));

        if (b.getComuna() != null) {
            comboBox.setSelectedItem(b.getComuna().getNumeroComuna());
        }
        if (b instanceof TrazadoFormal) {

            TrazadoFormal tf = (TrazadoFormal) b;

            comboBox_1.setSelectedItem("Trazado formal");
            textField_2.setText(String.valueOf(tf.getCantidadEdificiosPH()));
            textField_3.setText(String.valueOf(tf.getPorcentajeAsfalto()));

        } else if (b instanceof UrbanizacionPlanificada) {

            UrbanizacionPlanificada up = (UrbanizacionPlanificada) b;

            comboBox_1.setSelectedItem("Urbanizacion Planificada");
            textField_4.setText(String.valueOf(up.getNumeroLeyIntegracion()));
            chckbxNewCheckBox.setSelected(up.isConexionFormalAgua());

        } else if (b instanceof ComplejoHabitacional) {

            ComplejoHabitacional ch = (ComplejoHabitacional) b;

            comboBox_1.setSelectedItem("Complejo Habitacional");
            textField_5.setText(String.valueOf(ch.getCantidadMonoblocks()));
            chckbxConsorsioactivo.setSelected(ch.isConsorcioActivo());
        }
        JButton btnVolver = new JButton("VOLVER");
        btnVolver.setBounds(10, 327, 89, 23);
        add(btnVolver);

        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelPrincipal(marco));
                marco.validate();
            }
        });

        JButton btnGuardar = new JButton("GUARDAR");
        btnGuardar.setBounds(116, 327, 102, 23);
        add(btnGuardar);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificar();
            }
        });
    }


	public void modificar() {
        try {
            String nombre = textField.getText();
            double hectareas = Double.parseDouble(textField_1.getText());

            Comuna comunaSeleccionada = null;

            for (Comuna c : comunas) {
                if (c.getNumeroComuna() == (Integer) comboBox.getSelectedItem()) {
                    comunaSeleccionada = c;
                }
            }

            Barrio barrioNuevo = null;

            if (barrioAntes instanceof TrazadoFormal) {

                barrioNuevo = new TrazadoFormal(
                    nombre, hectareas,
                    Integer.parseInt(textField_2.getText()),
                    Double.parseDouble(textField_3.getText()),
                    comunaSeleccionada
                );

            } else if (barrioAntes instanceof UrbanizacionPlanificada) {

                barrioNuevo = new UrbanizacionPlanificada(
                    nombre, hectareas,
                    Integer.parseInt(textField_4.getText()),
                    chckbxNewCheckBox.isSelected(),
                    comunaSeleccionada
                );

            } else if (barrioAntes instanceof ComplejoHabitacional) {

                barrioNuevo = new ComplejoHabitacional(
                    nombre, hectareas,
                    Integer.parseInt(textField_5.getText()),
                    chckbxConsorsioactivo.isSelected(),
                    comunaSeleccionada
                );
            }

            DAO_Barrio dao = new DAO_Barrio();
            dao.actualizarBarrioPorParametro(barrioAntes, barrioNuevo);

            JOptionPane.showMessageDialog(null, "barrio fue modificado");

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(null,
                "VERIFICA");
        }
    }
	


	
	
	
	
	
	
	
	
}
