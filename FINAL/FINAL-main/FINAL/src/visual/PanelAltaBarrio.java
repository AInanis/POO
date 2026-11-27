package visual;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTextField;

import dao.DAO_Barrio;
import dao.DAO_Comuna;
import modelo.Barrio;
import modelo.ComplejoHabitacional;
import modelo.Comuna;
import modelo.TrazadoFormal;
import modelo.UrbanizacionPlanificada;

import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JFrame;

public class PanelAltaBarrio extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldNombre;
	private JTextField textFieldHectareas;
	private JTextField textFieldNumLey;
	private JTextField textFieldEdificiosPh;
	private JTextField textFieldAsfalto;
	private JComboBox<Integer> comboBoxComuna;
	private JComboBox<String> comboBoxTipoBarrio; 
	private JCheckBox checkBoxAgua;
	private JTextField Monoblock;
	private JCheckBox checkBoxConsorcio; 
    private ArrayList<Comuna> comunas;

	public PanelAltaBarrio(JFrame marco) {
		setBackground(new Color(192, 192, 192));
		setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Crear Barrio");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(22, 11, 270, 29);
		add(lblNewLabel);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setBounds(95, 51, 86, 20);
		add(textFieldNombre);
		textFieldNombre.setColumns(10);
		
		textFieldHectareas = new JTextField();
		textFieldHectareas.setBounds(95, 111, 86, 20);
		add(textFieldHectareas);
		textFieldHectareas.setColumns(10);
		
		comboBoxComuna = new JComboBox<>();
		comboBoxComuna.setBounds(95, 170, 86, 22);
		add(comboBoxComuna);
		
		comboBoxTipoBarrio = new JComboBox<>();
		comboBoxTipoBarrio.addItem("Trazado formal");
		comboBoxTipoBarrio.addItem("UrbanizaciPlanificada");
		comboBoxTipoBarrio.addItem("Complejo Habitacional");
		comboBoxTipoBarrio.setBounds(95, 230, 150, 22);
		add(comboBoxTipoBarrio);
		
		JLabel lblNewLabel_1 = new JLabel("nombre");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(22, 54, 56, 14);
		add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("hectareas");
		lblNewLabel_2.setBounds(22, 114, 60, 14);
		add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("comuna");
		lblNewLabel_3.setBounds(22, 174, 56, 14);
		add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("tipo barrio");
		lblNewLabel_4.setBounds(22, 234, 70, 14);
		add(lblNewLabel_4);
		
		textFieldNumLey = new JTextField();
		textFieldNumLey.setBounds(358, 158, 86, 20);
		add(textFieldNumLey);
		textFieldNumLey.setColumns(10);
		
		textFieldEdificiosPh = new JTextField();
		textFieldEdificiosPh.setBounds(358, 51, 86, 20);
		add(textFieldEdificiosPh);
		textFieldEdificiosPh.setColumns(10);
		
		textFieldAsfalto = new JTextField();
		textFieldAsfalto.setBounds(358, 108, 86, 20);
		add(textFieldAsfalto);
		textFieldAsfalto.setColumns(10);
		
		checkBoxAgua = new JCheckBox("conexion agua");
		checkBoxAgua.setBounds(347, 251, 120, 23);
		checkBoxAgua.setOpaque(false);
		add(checkBoxAgua);
		
		checkBoxConsorcio = new JCheckBox("consorcio activo");
		checkBoxConsorcio.setBounds(347, 291, 120, 23);
		checkBoxConsorcio.setOpaque(false);
		add(checkBoxConsorcio);
		
		JLabel lblNewLabel_5 = new JLabel("edificios ph");
		lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_5.setBounds(270, 51, 78, 14);
		add(lblNewLabel_5);
		
		JLabel lblNewLabel_6 = new JLabel("%Asfalto");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_6.setBounds(270, 112, 78, 14);
		add(lblNewLabel_6);
		
		JButton btnGuardar = new JButton("GUARDAR");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 if (guardar()) {
					 	marco.setContentPane(new PanelTablaBarrio(marco));
				        marco.validate();
				    }
			}
		});
		btnGuardar.setBounds(143, 342, 100, 23);
		add(btnGuardar);
		
		JButton btnVolver = new JButton("VOLVER");
		btnVolver.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				marco.setContentPane(new PanelTablaBarrio(marco));
				marco.validate();
			}
		});
		btnVolver.setBounds(22, 342, 89, 23);
		add(btnVolver);
		
		JLabel lblNewLabel_1_1 = new JLabel("NumLey");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1_1.setBounds(270, 159, 56, 14);
		add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Monoblock");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabel_1_2.setBounds(270, 203, 78, 14);
		add(lblNewLabel_1_2);
		
        Monoblock = new JTextField();
		Monoblock.setColumns(10);
		Monoblock.setBounds(358, 202, 86, 20);
		add(Monoblock);
		comunas = new DAO_Comuna().consultarComuna();
		if (comunas != null) {
			for (Comuna c : comunas) {
				comboBoxComuna.addItem(c.getNumeroComuna());
			}
		}
	}

public Barrio capturarDatos() {

    String nombre = textFieldNombre.getText();
    String tipo = (String) comboBoxTipoBarrio.getSelectedItem();
//comprobcion d por si, esta vacio
    if (nombre.equals("") || textFieldHectareas.getText().equals("")) {
        return null;
    }
    Comuna comuna = null;

    if (comboBoxComuna.getSelectedItem() == null) {
        return null;
    }

    int numeroComuna = (Integer) comboBoxComuna.getSelectedItem();
    for (Comuna c : comunas) {
        if (c.getNumeroComuna() == numeroComuna) {
        	comuna = c;
            break;
        }
    }
    if (comuna == null) {
        return null;
    }
    try {
        double hectareas = Double.parseDouble(textFieldHectareas.getText());
        Barrio nuevo = null;

        switch (tipo) {

            case "Trazado formal":
                if (textFieldEdificiosPh.getText().equals("") ||
                    textFieldAsfalto.getText().equals("")) {
                    return null;
                }
                int ph = Integer.parseInt(textFieldEdificiosPh.getText());
                double asfalto = Double.parseDouble(textFieldAsfalto.getText());
                nuevo = new TrazadoFormal(nombre, hectareas, ph, asfalto, comuna);
                break;
            case "UrbanizaciPlanificada":
                if (textFieldNumLey.getText().equals("")) {
                    return null;
                }
                int ley = Integer.parseInt(textFieldNumLey.getText());
                boolean agua = checkBoxAgua.isSelected();
                nuevo = new UrbanizacionPlanificada(nombre, hectareas, ley, agua, comuna);
                break;
            case "Complejo Habitacional":
                if (Monoblock.getText().equals("")) {
                    return null;
                }
                int monoblocks = Integer.parseInt(Monoblock.getText());
                boolean consorcio = checkBoxConsorcio.isSelected();
                nuevo = new ComplejoHabitacional(nombre, hectareas, monoblocks, consorcio, comuna);
                break;
        }
        return nuevo;

    } catch (NumberFormatException e) {
        return null;
    }
}
	public boolean  guardar() {
		Barrio nuevo = capturarDatos();
		if (nuevo == null) {
			return false;
		}
		DAO_Barrio dao = new DAO_Barrio();
		dao.agregarBarrio(nuevo);
		return true;
	}
}