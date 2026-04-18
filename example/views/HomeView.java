package views;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.border.EmptyBorder;

import controllers.HomeController;
import core.Model;
import core.View;


public class HomeView extends JPanel implements View{
	//-----------------------------------------------------------------------
	//		Attributes
	//-----------------------------------------------------------------------
	private HomeController homeController;
	private JFrame mainFrame;
	private final static int MAIN_FRAME_WIDTH = 500;
	private final static int MAIN_FRAME_HEIGHT = 350;
	private final static int MAIN_FRAME_X = 100;
	private final static int MAIN_FRAME_Y = 100;

	//-----------------------------------------------------------------------
	//		Constructor
	//-----------------------------------------------------------------------

	public HomeView(HomeController homeController, JFrame mainFrame){
		this.homeController = homeController;
		this.mainFrame = mainFrame;

		make_mainFrame();
		make_tabs();
	}

	//-----------------------------------------------------------------------
	//		Methods
	//-----------------------------------------------------------------------
	@Override
	public void update(Model model, Object data){
	}

	private void make_mainFrame(){

		mainFrame.setOpacity(1.0f);
		mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		mainFrame.setBounds(MAIN_FRAME_X, MAIN_FRAME_Y, MAIN_FRAME_WIDTH, MAIN_FRAME_HEIGHT);
		mainFrame.setMinimumSize(new Dimension(MAIN_FRAME_WIDTH, MAIN_FRAME_HEIGHT));

		setBorder(new EmptyBorder(5, 5, 5, 5));
		setLayout(new BorderLayout(0, 0));
	}

	private void make_tabs(){
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.addTab("Nuevo Evento", homeController.getNewEventView());
		tabbedPane.addTab("Eventos", homeController.getEventListView());
		tabbedPane.addTab("Remover Evento", homeController.getRemoveEventView());
		tabbedPane.addTab("Registrar Invitado", homeController.getRegistrarInvitadoView());
		tabbedPane.addTab("Lista de invitados", homeController.getInvitadoListView());
		add(tabbedPane, BorderLayout.CENTER);
	}
}
