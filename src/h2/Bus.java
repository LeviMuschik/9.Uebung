package h2;

import java.util.ArrayList;

public class Bus {
	ArrayList<Passenger> passengers = new ArrayList<>();
	public Bus() {
		this.passengers = new ArrayList<>();
	}
	public void enterBus(Passenger p) {
		this.passengers.add(p);
	}
	private void exitBus() {
		for (int y = 0; y < this.passengers.size(); y++) {
			Passenger x = this.passengers.get(y);
			if (x.planned == x.visited) {
				this.passengers.remove(x);
			}
		}
	}
	public void nextStop(Passenger[] boarding) {
		for (int y = 0; y < this.passengers.size(); y++) {
			this.passengers.get(y).visited = this.passengers.get(y).visited +1;
		}
		this.exitBus();
		for (int y = 0; y < boarding.length; y++) {
			this.passengers.add(boarding[y]);
		}
	}
	public void nextStop() {
		for (int y = 0; y < this.passengers.size(); y++) {
			this.passengers.get(y).visited = this.passengers.get(y).visited +1;
		}
		this.exitBus();
	}
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		ArrayList<Passenger> withoutticket = new ArrayList<>();
		for(int y = 0; y < this.passengers.size(); y++) {
			if (!(this.passengers.get(y).ticket)) {
				withoutticket.add(this.passengers.get(y));
			}
		}
		return withoutticket;
	}
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		for (int i = 0; i < passengerNames.length; i++) {
			for (int y = 0; y < this.passengers.size(); y++) {
				if (passengerNames[i] == this.passengers.get(y).name) {
					otherBus.passengers.add(this.passengers.get(y));
					this.passengers.remove(this.passengers.get(y));
				}
			}
		}
	}
}
