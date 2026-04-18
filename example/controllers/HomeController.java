package controllers;

import core.Controller;
import views.*;

public class HomeController extends Controller{
	//-----------------------------------------------------------------------
	//		Attributes
	//-----------------------------------------------------------------------
	private HomeView homeView;

	private EventListController eventListController = new EventListController();
	private RemoveEventController removeEventController = new RemoveEventController();
	private NewEventController newEventController = new NewEventController(eventListController, removeEventController);

	private InvitadoListController invitadoListController = new InvitadoListController();
	private RegistrarInvitadoController registrarInvitadoController = new RegistrarInvitadoController(invitadoListController);
	//-----------------------------------------------------------------------
	//		Methods
	//-----------------------------------------------------------------------
	@Override
	public void run(){
		// Initializes others controllers
		eventListController.run();
		newEventController.run();
		removeEventController.run();

		invitadoListController.run();
		registrarInvitadoController.run();

		// Initializes HomeView
		homeView = new HomeView(this, mainFrame);
		addView("HomeView", homeView);

		mainFrame.setVisible(true);
	}


	//-----------------------------------------------------------------------
	//		Getters
	//-----------------------------------------------------------------------
	public EventListView getEventListView(){
		return eventListController.getView();
	}

	public NewEventView getNewEventView(){
		return newEventController.getView();
	}

	public RemoveEventView getRemoveEventView(){
		return removeEventController.getView();
	}

	public RegistrarInvitadoView getRegistrarInvitadoView(){
		return registrarInvitadoController.getView();
	}

	public InvitadoListView getInvitadoListView(){
		return invitadoListController.getView();
	}
}
