package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrioListe l = new PrioListe();
		Patient p1 = new Patient("A", 1);
		Patient p2 = new Patient("B", 10);
		Patient p3 = new Patient("C", 5);
		l.addPatient(p1);
		l.addPatient(p2);
		l.addPatient(p3);
		Patient p4 = new Patient("D",7);
		l.addPatient(p4);
		Patient next = l.getNextPatient();
		for (Patient x : l.myList) {
			System.out.print(x.name);
		}
		System.out.print(l.getPosition(p4));
	}

}
