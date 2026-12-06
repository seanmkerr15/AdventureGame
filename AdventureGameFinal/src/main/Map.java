package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map.Entry;

public class Map {
	private HashMap<Rooms, Room> map = new HashMap<>();
	private Room room0;
	private Room room1;
	private Room room2;
	private Room room3;
	private Player player;


	//create hashmaps with descriptions
	//FIX THE ROOMS
	public Map() {
		
		LinkedList room1List = new LinkedList();
		
		//move this to CSV file
		room0 = new Room("Room1", "A Room1", Rooms.NOEXIT, Rooms.ROOM2, Rooms.NOEXIT, Rooms.ROOM1); //????? ARRAY???
		room1 = new Room("Room2", "A Room2", Rooms.NOEXIT, Rooms.NOEXIT, Rooms.ROOM0, Rooms.NOEXIT);
		room2 = new Room("Room3", "A Room3", Rooms.ROOM0, Rooms.NOEXIT, Rooms.NOEXIT, Rooms.ROOM3);
		room3 =new Room("Room4", "A Room4", Rooms.NOEXIT, Rooms.NOEXIT, Rooms.ROOM2, Rooms.NOEXIT);

		//enter hashmaps into map.
		//FIX THE ROOMS
		map.put(Rooms.ROOM0, room0);
		map.put(Rooms.ROOM1, room1);
		map.put(Rooms.ROOM2, room2);
		map.put(Rooms.ROOM3, room3);


		//attains value using a key
		for (Entry<Rooms, Room> m : map.entrySet()) {
			System.out.println(m.getKey() + " : " + m.getValue().getDescription());
			//how do I print out exits?? FIXME
		}
		player = new Player("You", "The Player", room0);
   
	}
	
	//returns current rooms id
	public Room roomAt(Rooms newpos) {
		return map.get(newpos);
	}

	public Player getPlayer() {
		return player;
	}

}