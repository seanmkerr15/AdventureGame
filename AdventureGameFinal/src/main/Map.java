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
		room0 = new Room("Bedroom", "A Room1", Rooms.NOEXIT, Rooms.Hallway, Rooms.NOEXIT, Rooms.NOEXIT); //????? ARRAY???
		room1 = new Room("Hallway", "A Room2", Rooms.Bedroom, Rooms.NOEXIT, Rooms.Kitchen, Rooms.NOEXIT);
		room2 = new Room("Kitchen", "A Room3", Rooms.NOEXIT, Rooms.Door, Rooms.NOEXIT, Rooms.Hallway);
		room3 =new Room("Car", "A Room4", Rooms.NOEXIT, Rooms.NOEXIT, Rooms.Kitchen, Rooms.NOEXIT);

		//enter hashmaps into map.
		//FIX THE ROOMS
		map.put(Rooms.Bedroom, room0);
		map.put(Rooms.Hallway, room1);
		map.put(Rooms.Kitchen, room2);
		map.put(Rooms.Door, room3);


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