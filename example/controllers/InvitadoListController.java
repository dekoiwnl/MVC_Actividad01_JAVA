package controllers;

import java.util.Vector;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import core.Controller;
import models.SchedulerIO;
import views.InvitadoListView;

public class InvitadoListController extends Controller{
    //-----------------------------------------------------------------------
    //    Attributes
    //-----------------------------------------------------------------------
    private InvitadoListView invitadoListView;
    private JTable table;

    //-----------------------------------------------------------------------
    //    Methods
    //-----------------------------------------------------------------------
    @Override
    public void run(){
        table = new JTable(getDataColumns(), getNameColumns());
        invitadoListView = new InvitadoListView(this, table);
    }

    public void addNewRow(Object[] values){
        ((DefaultTableModel) table.getModel()).addRow(values);
    }

    //-----------------------------------------------------------------------
    //    Getters
    //-----------------------------------------------------------------------
    public InvitadoListView getView(){
        return invitadoListView;
    }

    public Vector<String> getNameColumns(){
        Vector<String> nameColumns = new Vector<String>();
        nameColumns.add("Nombre");
        nameColumns.add("Celular");
        nameColumns.add("Género");
        nameColumns.add("Fecha Nac.");
        nameColumns.add("Dirección");
        return nameColumns;
    }

    public Vector<Vector<Object>> getDataColumns(){
        Vector<Vector<Object>> dataColumns = null;
        try{
            SchedulerIO schedulerIO = new SchedulerIO();
            schedulerIO.attach(invitadoListView);
            dataColumns = schedulerIO.getGuests(); // LEER INVITADOS
        }
        catch (Exception ex){
        }

        return dataColumns;
    }
}