package views;

import java.awt.BorderLayout;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import controllers.RemoveEventController;
import core.Model;
import core.View;

@SuppressWarnings("serial")
public class RemoveEventView extends JPanel implements View{

    private RemoveEventController removeEventController;
    private JTable table;
    private DefaultTableModel tableModel;
    public RemoveEventView(RemoveEventController removeEventController){
        this.removeEventController = removeEventController;
        make_frame();
    }

    @Override
    public void update(Model model, Object data){
    }

    public void addNewRow(Object[] values){
        tableModel.addRow(values);
    }
    private void make_frame(){
        setLayout(new BorderLayout());

        Vector<String> columnas = new Vector<>();
        columnas.add("Fecha"); columnas.add("Descripcion"); columnas.add("Frecuencia");
        columnas.add("Email"); columnas.add("Alarma"); columnas.add("Eliminar?");

        Vector<Vector<Object>> datosReales = removeEventController.obtenerDatosReales();
        for (Vector<Object> fila : datosReales){
            fila.add(false);
        }

        tableModel = new DefaultTableModel(datosReales, columnas){
            public Class getColumnClass(int columna) {
                return columna == 5 ? Boolean.class : String.class;
            }
        };

        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        JButton btnCancel = new JButton("Cancelar");
        JButton btnRemover = new JButton("Remover");
        JButton btnSelectAll = new JButton("Seleccionar todo");

        panelBotones.add(btnCancel);
        panelBotones.add(btnRemover);
        panelBotones.add(btnSelectAll);

        add(panelBotones, BorderLayout.SOUTH);

        btnSelectAll.addActionListener(e -> {
            for (int i = 0; i < table.getRowCount(); i++){
                table.setValueAt(true, i, 5);
            }
        });

        btnCancel.addActionListener(e -> {
            for (int i = 0; i < table.getRowCount(); i++){
                table.setValueAt(false, i, 5);
            }
        });

        btnRemover.addActionListener(e -> {
            for (int i = table.getRowCount() - 1; i >= 0; i--){
                Boolean marcado = (Boolean) tableModel.getValueAt(i, 5);
                if (marcado != null && marcado){
                    tableModel.removeRow(i);
                }
            }
            Vector datosParaGuardar = tableModel.getDataVector();
            removeEventController.confirmarEliminacion(datosParaGuardar);
            JOptionPane.showMessageDialog(this, "Eventos eliminados correctamente");
        });
    }
}