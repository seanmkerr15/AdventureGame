package main;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map.Entry;

public class Room {
	private String name;
	private String description;
	public Rooms n, s, w, e;
	private Inventory items;
	

	public  Room(String aName, String aDescription, Rooms aN, Rooms aS, Rooms aW, Rooms aE, Inventory aItem) {
		name = aName;
		description = aDescription;
		n = aN;
		s = aS;
		w = aW;
		e = aE;
		this.items = aItem;
	}
	
	public Inventory getItems() {
		return items;
	}

	public Rooms getN() {
		return n;
	}

	public void setN(Rooms n) {
		this.n = n;
	}

	public Rooms getS() {
		return s;
	}

	public void setS(Rooms s) {
		this.s = s;
	}

	public Rooms getW() {
		return w;
	}

	public void setW(Rooms w) {
		this.w = w;
	}

	public Rooms getE() {
		return e;
	}

	public void setE(Rooms e) {
		this.e = e;
	}

	public String getDescription() {
		return description;
	}
	
	



}