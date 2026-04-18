package controllers;

import core.Controller;
import models.SchedulerIO;
import views.RemoveEventView;
import java.util.Vector;

public class RemoveEventController extends Controller{

    private RemoveEventView removeEventView;
    private SchedulerIO io;

    public RemoveEventController(){
        this.io = new SchedulerIO();
    }

    @Override
    public void run(){
        removeEventView = new RemoveEventView(this);
    }

    public Vector<Vector<Object>> obtenerDatosReales(){
        try{
            return io.getEvents();
        } catch (Exception e){
            return new Vector<>();
        }
    }

    public void confirmarEliminacion(Vector<Vector<Object>> datos){
        try{
            io.updateEvents(datos);
        } catch (Exception e) {
            System.out.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void addNewRow(Object[] values){

        Object[] filaConCheckbox = new Object[6];
        filaConCheckbox[0] = values[0];
        filaConCheckbox[1] = values[1];
        filaConCheckbox[2] = values[2];
        filaConCheckbox[3] = values[3];
        filaConCheckbox[4] = values[4];
        filaConCheckbox[5] = false;

        removeEventView.addNewRow(filaConCheckbox);
    }
    public RemoveEventView getView(){
        return removeEventView;
    }
}