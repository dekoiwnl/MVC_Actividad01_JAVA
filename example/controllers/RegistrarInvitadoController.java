package controllers;

import javax.swing.JOptionPane;
import core.Controller;
import models.SchedulerIO;
import views.RegistrarInvitadoView;

public class RegistrarInvitadoController extends Controller{

    //-----------------------------------------------------------------------
    //    Attributes
    //-----------------------------------------------------------------------
    private RegistrarInvitadoView registrarInvitadoView;
    private InvitadoListController invitadoListController;

    //-----------------------------------------------------------------------
    //    Constructor
    //-----------------------------------------------------------------------

    public RegistrarInvitadoController(InvitadoListController invitadoListController){
        this.invitadoListController = invitadoListController;
    }

    //-----------------------------------------------------------------------
    //    Methods
    //-----------------------------------------------------------------------
    @Override
    public void run()
    {
        registrarInvitadoView = new RegistrarInvitadoView(this);
    }

    public void addInvitado(String nombre, String celular, String genero, String fechaNac, String direccion){
        Object[] metadata = new Object[5];
        metadata[0] = nombre;
        metadata[1] = celular;
        metadata[2] = genero;
        metadata[3] = fechaNac;
        metadata[4] = direccion;

        String lineaDatos = nombre + ";" + celular + ";" + genero + ";" + fechaNac + ";" + direccion;

        try{
            SchedulerIO schedulerIO = new SchedulerIO();
            schedulerIO.attach(registrarInvitadoView);
            schedulerIO.saveGuest(lineaDatos);
        }
        catch (Exception e){
            JOptionPane.showMessageDialog(null, "ERROR", e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }

        invitadoListController.addNewRow(metadata);
    }

    //-----------------------------------------------------------------------
    //    Getters
    //-----------------------------------------------------------------------
    public RegistrarInvitadoView getView() {
        return registrarInvitadoView;
    }
}