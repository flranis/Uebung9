package h1;

import java.util.ArrayList;

public class PrioListe {

	public ArrayList<Patient> myList = new ArrayList<Patient>();

	public void addPatient(Patient p) {
		boolean a = false;
		
		for (int i = 0; i < myList.size(); i++) {
			if (myList.get(i).prio > p.prio) {
				myList.add(i, p);
				a = true;
				break;
			}
		}
		if(!a)
			myList.add(p);
	}
	
	public Patient getNextPatient() {
		return myList.remove(0);
	}
	
	public int getPosition(Patient p) {
		return myList.indexOf(p);
	}

	public ArrayList<Patient> getMyList() {
		return myList;
	}

	public void setMyList(ArrayList<Patient> myList) {
		this.myList = myList;
	}

}