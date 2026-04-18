package views;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import controllers.InvitadoListController;
import core.Model;
import core.View;

@SuppressWarnings("serial")
public class InvitadoListView extends JPanel implements View{

    private InvitadoListController controller;
    private JTable table;

    public InvitadoListView(InvitadoListController controller, JTable table){
        this.controller = controller;
        this.table = table;
        make_frame();
    }

    @Override
    public void update(Model model, Object data){
    }

    private void make_frame(){
        setLayout(new BorderLayout());
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }
}