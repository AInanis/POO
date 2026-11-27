
package visual;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JTable;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import dao.DAO_Barrio;

import modelo.Barrio;
import modelo.ComplejoHabitacional;
import modelo.TrazadoFormal;
import modelo.UrbanizacionPlanificada;

import java.util.ArrayList;

public class PanelTablaBarrio extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTable table;
    private ArrayList<Barrio> barrios;
    private DefaultTableModel modelo;

    public PanelTablaBarrio(JFrame marco) {
        setBackground(new Color(237, 202, 238));
        setLayout(null);
        JLabel lblNewLabel = new JLabel("Barrios");
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 22));
        lblNewLabel.setBounds(20, 11, 162, 31);
        add(lblNewLabel);

        JButton btnNewButton = new JButton("Crear");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelAltaBarrio(marco));
                marco.validate();
            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnNewButton.setBounds(446, 69, 89, 23);
        add(btnNewButton);

        JButton btnModificar = new JButton("Modificar");
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	 Barrio b = seleccionado();
                 if (b == null) {
                     JOptionPane.showMessageDialog(null, "Seleccione un barrio");
                     return;
                 }
                 marco.setContentPane(new PanelModificarBarrio(marco, b));
                 marco.validate();
            }
        });
        btnModificar.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnModificar.setBounds(446, 112, 89, 23);
        add(btnModificar);
        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnEliminar.setBounds(446, 156, 89, 23);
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
        btnVolver.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnVolver.setBounds(20, 340, 89, 23);
        add(btnVolver);
        JButton btnNewButton_1 = new JButton("ver detalle");
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                marco.setContentPane(new PanelDetalleBarrio(marco));
                marco.validate();
            }
        });
        btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnNewButton_1.setBounds(446, 208, 89, 23);
        add(btnNewButton_1);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 58, 399, 245);
        add(scrollPane);
        table = new JTable();
        modelo = new DefaultTableModel(
            new Object[][] {},
            new String[] {"nombre", "Tipo", "Comuna", "hectareas"}
        );
        table.setModel(modelo);
        scrollPane.setViewportView(table);
        llenarTabla();
    }

    public void llenarTabla() {
        modelo.setRowCount(0);
        DAO_Barrio dao = new DAO_Barrio();
        barrios = dao.consultarBarrio();

        for (Barrio b : barrios) {
            String tipo = "";
            if (b instanceof TrazadoFormal) {
                tipo = "Trazado formal";
            } else if (b instanceof UrbanizacionPlanificada) {
                tipo = "UrbanizaciPlanificada";
            } else if (b instanceof ComplejoHabitacional) {
                tipo = "Complejo habitacional";
            }
            modelo.addRow(new Object[] { b.getNombre(),tipo, b.getComuna().getNumeroComuna(),b.getSuperficieHectareas()
            });
        }
    }

    public Barrio seleccionado() {
        int fila = table.getSelectedRow();
        if (fila == -1) {
            return null;
        }
        return barrios.get(fila);
    }
    public void eliminar() {
        Barrio b = seleccionado();
        if (b == null) {
            JOptionPane.showMessageDialog(null, "selecccione u  barrio");
            return;
        }
        DAO_Barrio dao = new DAO_Barrio();
        dao.eliminarPorParametro(b);

        llenarTabla();
    }
}
