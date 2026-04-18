package models;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import core.Model;
import core.View;

public class SchedulerIO implements Model{
	//-----------------------------------------------------------------------
	//    Attributes
	//-----------------------------------------------------------------------
	private static final String DIRECTORY = ".";
	private static final String FILE_EVENTS = "events.txt";
	private static final String FILE_GUESTS = "invitados.txt";
	private List<View> views = new ArrayList<>();
	private String notice;

	//-----------------------------------------------------------------------
	//    Model Methods (Observer Pattern)
	//-----------------------------------------------------------------------
	@Override
	public void attach(View view){
		views.add(view);
	}

	@Override
	public void detach(View view){
		views.remove(view);
	}

	@Override
	public void notifyViews(){
		for (View v : views){
			v.update(this, notice);
		}
	}

	//-----------------------------------------------------------------------
	//    Event Methods
	//-----------------------------------------------------------------------

	public void saveEvent(SchedulerEvent event) throws Exception{
		try{
			BufferedWriter writer = new BufferedWriter(new FileWriter(new File(DIRECTORY, FILE_EVENTS), true));
			writer.write(event.toString(), 0, event.toString().length());
			writer.newLine();
			writer.close();
		}
		catch (Exception ex){
			notice = "Error while writing the event file";
			notifyViews();
		}
	}

	public Vector<Vector<Object>> getEvents() throws Exception {
		Vector<Vector<Object>> response = new Vector<Vector<Object>>();
		try{
			BufferedReader reader = new BufferedReader(new FileReader(new File(DIRECTORY, FILE_EVENTS)));
			String line = reader.readLine();

			while (line != null){
				Vector<Object> eventInfo = new Vector<Object>();
				String[] tokens = line.split(";");

				eventInfo.add(tokens[0]);
				eventInfo.add(tokens[1]);
				eventInfo.add(Frequency.valueOf(tokens[2]));
				eventInfo.add(tokens[3]);
				eventInfo.add(tokens[4].equals("1") ? "ON" : "OFF");

				response.add(eventInfo);
				line = reader.readLine();
			}
			reader.close();
		}
		catch (FileNotFoundException fnfe){
		}

		catch (Exception ex){
			notice = "There was a problem reading the event file";
			notifyViews();
		}
		return response;
	}

	public void updateEvents(Vector<Vector<Object>> remainingData) throws Exception {
		try{
			BufferedWriter writer = new BufferedWriter(new FileWriter(new File(DIRECTORY, FILE_EVENTS), false));
			for (Vector<Object> row : remainingData) {
				String alarm = row.get(4).equals("ON") ? "1" : "0";
				String line = row.get(0) + ";" + row.get(1) + ";" + row.get(2) + ";" + row.get(3) + ";" + alarm;
				writer.write(line);
				writer.newLine();
			}
			writer.close();
		}
		catch (Exception ex){
			notice = "Error updating the event file";
			notifyViews();
		}
	}

	//-----------------------------------------------------------------------
	//    Guest Methods
	//-----------------------------------------------------------------------

	public void saveGuest(String guestLine) throws Exception {

		try{
			BufferedWriter writer = new BufferedWriter(new FileWriter(new File(DIRECTORY, FILE_GUESTS), true));
			writer.write(guestLine);
			writer.newLine();
			writer.close();
		}
		catch (Exception ex){
			notice = "Error while writing the guest file";
			notifyViews();
		}
	}

	public Vector<Vector<Object>> getGuests() throws Exception {
		Vector<Vector<Object>> response = new Vector<Vector<Object>>();
		try{
			BufferedReader reader = new BufferedReader(new FileReader(new File(DIRECTORY, FILE_GUESTS)));
			String line = reader.readLine();

			while (line != null){
				Vector<Object> info = new Vector<Object>();
				String[] tokens = line.split(";");

				for (String token : tokens){
					info.add(token);
				}

				response.add(info);
				line = reader.readLine();
			}
			reader.close();
		}
		catch (FileNotFoundException fnfe){
		}

		catch (Exception ex){
			notice = "There was a problem reading the guest file";
			notifyViews();
		}
		return response;
	}
}