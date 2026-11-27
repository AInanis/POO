
package visual;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

import dao.DAO_Comuna;
import modelo.Comuna;

import java.util.ArrayList;

public class PanelTablaComuna extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTable table;
    private ArrayList<Comuna> comunas;
    private DefaultTableModel modelo;

    public PanelTablaComuna(JFrame marco) {

        setBackground(new Color(255, 206, 206));
        setLayout(null);
        JLabel lblNewLabel = new JLabel("Comunas");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 23));
        lblNewLabel.setBounds(21, 11, 176, 41);
        add(lblNewLabel);
        JButton btnNewButton = new JButton("Crear");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelAltaComuna(marco));
                marco.validate();
            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnNewButton.setBounds(422, 63, 89, 23);
        add(btnNewButton);
        JButton btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Comuna c = seleccionado();
                if (c == null) {
                    JOptionPane.showMessageDialog(null, "Seleccione una comuna");
                    return;
                }
                marco.setContentPane(new PanelModificarComuna(marco,c ));
                marco.validate();
            }
        });
        btnModificar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnModificar.setBounds(422, 110, 89, 23);
        add(btnModificar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnEliminar.setBounds(422, 159, 89, 23);
        add(btnEliminar);

        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminar();
            }
        });

        JButton btnVolver = new JButton("VOLVER");
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelPrincipal(marco));
                marco.validate();
            }
        });
        btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnVolver.setBounds(21, 323, 103, 23);
        add(btnVolver);

        JButton btnVerdatalle = new JButton("VerDatalle");
        btnVerdatalle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelDetalleComuna(marco));
                marco.validate();
            }
        });
        btnVerdatalle.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnVerdatalle.setBounds(422, 209, 89, 23);
        add(btnVerdatalle);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(31, 63, 345, 229);
        add(scrollPane);
        table = new JTable();
        modelo = new DefaultTableModel(
            new Object[][] {},
            new String[] {"numero", "sedeComunal", "cantidadBarrios"}
        );

        table.setModel(modelo);
        scrollPane.setViewportView(table);
        llenarTabla();
    }
    public void llenarTabla() {
        modelo.setRowCount(0);
        DAO_Comuna dao = new DAO_Comuna();
        comunas = DAO_Comuna.consultarComuna();
        for (Comuna c : comunas) {
            modelo.addRow(new Object[] {
                c.getNumeroComuna(),
                c.getSedeComunal(),
                c.getCantidadBarrios()
            });
        }
    }

    public Comuna seleccionado() {
        int fila = table.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return comunas.get(fila);
    }
    public void eliminar() {
    	Comuna c = seleccionado();
    	if (c == null) {
            JOptionPane.showMessageDialog(null, "selccione una comuna para eliminar");
            return;
        }
    	DAO_Comuna dao = new DAO_Comuna();
        dao.eliminarPorParametro(c);
        llenarTabla();
    }
}

