package h1;

import java.util.ArrayList;

public class PrioListe {
    public ArrayList<Patient> myList = new ArrayList<>();
    public void addPatient(Patient p) {
    	if (myList.size() == 0) {
    		myList.add(p);
    	}
    	else {
    		for(int y = 0; y < myList.size(); y++) {
    			Patient x = myList.get(y);
    			if (p.prio < x.prio) {
    				myList.add(myList.indexOf(x), p);
    				break;
    			}
    		}
    		if(!(myList.contains(p))) {
    			myList.add(p);
    		}
    	}
    }
    public Patient getNextPatient() {
    	Patient next = myList.get(0);
    	myList.remove(0);
    	return next;
    }
    public int getPosition(Patient p) {
    	if (!(myList.contains(p))) {
    		return -1;
    	}
    	else {
    		return myList.indexOf(p);
    	}
    }

}
