package views;

import java.awt.Font;
import java.text.ParseException;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;
import controllers.RegistrarInvitadoController;
import core.Model;
import core.View;

@SuppressWarnings("serial")

public class RegistrarInvitadoView extends JPanel implements View{
    private RegistrarInvitadoController controller;
    private JTextField tf_nombre;
    private JTextField tf_celular;
    private JFormattedTextField tf_fechaNac;
    private JRadioButton rbtn_masc;
    private JRadioButton rbtn_fem;
    private JTextField tf_direccion;

    public RegistrarInvitadoView(RegistrarInvitadoController controller){
        this.controller = controller;
        make_frame();
        make_field_nombre();
        make_field_celular();
        make_field_genero();
        make_field_fechaNac();
        make_field_direccion();
        make_btn_save();
        make_btn_clean();
    }

    @Override
    public void update(Model model, Object data){
        if (data != null){
            JOptionPane.showMessageDialog(null, (String) data);
        }
    }

    private void cleanFields(){
        tf_nombre.setText("");
        tf_celular.setText("");
        tf_fechaNac.setText("");
        tf_direccion.setText("");
        rbtn_masc.setSelected(true);
    }

    private void make_frame(){
        setLayout(null);
    }

    private void make_field_nombre(){

        JLabel lbl = new JLabel("Nombre Completo");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 11));
        lbl.setBounds(29, 29, 134, 14);
        add(lbl);

        tf_nombre = new JTextField();
        tf_nombre.setBounds(169, 26, 196, 20);
        add(tf_nombre);
    }

    private void make_field_celular(){

        JLabel lbl = new JLabel("Celular");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 11));
        lbl.setBounds(29, 71, 104, 14);
        add(lbl);

        tf_celular = new JTextField();
        tf_celular.setBounds(169, 68, 196, 20);
        add(tf_celular);
    }

    private void make_field_genero(){

        ButtonGroup group = new ButtonGroup();
        JLabel lbl = new JLabel("Género");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 11));
        lbl.setBounds(29, 119, 78, 14);
        add(lbl);

        rbtn_masc = new JRadioButton("Masculino");
        group.add(rbtn_masc);
        rbtn_masc.setSelected(true);
        rbtn_masc.setBounds(169, 116, 90, 23);
        add(rbtn_masc);

        rbtn_fem = new JRadioButton("Femenino");
        group.add(rbtn_fem);
        rbtn_fem.setBounds(265, 116, 90, 23);
        add(rbtn_fem);
    }

    private void make_field_fechaNac(){

        JLabel lbl = new JLabel("Fecha de nacimiento:");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 11));
        lbl.setBounds(29, 164, 145, 14);
        add(lbl);

        try {
            tf_fechaNac = new JFormattedTextField(new MaskFormatter("##/##/####"));
            tf_fechaNac.setBounds(175, 160, 96, 20);
            add(tf_fechaNac);
        }
        catch (ParseException e){
            e.printStackTrace();
        }
    }

    private void make_field_direccion(){

        JLabel lbl = new JLabel("Dirección");
        lbl.setFont(new Font("Tahoma", Font.BOLD, 11));
        lbl.setBounds(29, 209, 104, 14);
        add(lbl);

        tf_direccion = new JTextField();
        tf_direccion.setBounds(169, 206, 196, 20);
        add(tf_direccion);
    }

    private void make_btn_save(){

        JButton btn = new JButton("Guardar");
        btn.setBounds(127, 260, 89, 23);
        add(btn);

        btn.addActionListener(e -> {
            String genero = rbtn_masc.isSelected() ? "Masculino" : "Femenino";
            controller.addInvitado(tf_nombre.getText(), tf_celular.getText(), genero, tf_fechaNac.getText(), tf_direccion.getText());
            cleanFields();
        });
    }

    private void make_btn_clean(){

        JButton btn = new JButton("Limpiar");
        btn.setBounds(253, 260, 89, 23);
        add(btn);
        btn.addActionListener(e -> cleanFields());
    }
}