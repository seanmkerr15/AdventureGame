package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Room {


	private static String name;
	private static String description;
	public static Rooms n, s, w, e;
	

	public  Room(String aName, String aDescription, Rooms aN, Rooms aS, Rooms aW, Rooms aE) {
		name = aName;
		description = aDescription;
		n = aN;
		s = aS;
		w = aW;
		e = aE;
	}

	public static Rooms getN() {
		return n;
	}

	public static void setN(Rooms n) {
		Room.n = n;
	}

	public static Rooms getS() {
		return s;
	}

	public static void setS(Rooms s) {
		Room.s = s;
	}

	public static Rooms getW() {
		return w;
	}

	public static void setW(Rooms w) {
		Room.w = w;
	}

	public static Rooms getE() {
		return e;
	}

	public static void setE(Rooms e) {
		Room.e = e;
	}

	public String getDescription() {
		return description;
	}
	



}