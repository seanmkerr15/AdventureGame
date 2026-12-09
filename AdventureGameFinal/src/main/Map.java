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
	private Room room4;
	private Player player;


	//create hashmaps with descriptions
	//FIX THE ROOMS
	public Map() {
		//KEY DOES NOT WORK ON KEYHOLE(INTENTIONAL)
		//ONLY CARRY TWO ITEMS
		//CHECK IF PLAYER IS IN BEDROOM TO USE CROWBAR ON WINDOW.

		//AI Helped me here
		Inventory bedroomItems = new Inventory();
		bedroomItems.prepend(new Treasure("Sandwich", "An old sandwich, wrapped in a dozen layers of saran wrap.", 1));
		bedroomItems.prepend(new Treasure("Nightstand", "The nightstand is open, there is nothing in it", 0, false));
		bedroomItems.prepend(new Treasure("Window", "The window is boarded with nails that extend deep within the studs",0, false));

		Inventory hallwayItems = new Inventory();
		hallwayItems.prepend(new Treasure("Painting", "A painting of the hallway painted with geometric abstraction." , 0, false));

		Inventory kitchenItems = new Inventory();
		kitchenItems.prepend(new Treasure("Apple", "A suspiciously ripe apple", 1));
		kitchenItems.prepend(new Treasure("Knife", "The blade had sunk into the counter", 0, false));
		kitchenItems.prepend(new Treasure("Key", "There is a key, just sitting there?", 0));

		Inventory doorItems = new Inventory();
		doorItems.prepend(new Treasure("keyhole", "A place to insert a key", 0));
		
		Inventory storageItems = new Inventory();
		storageItems.prepend(new Treasure("Crowbar", "There is a crowbar resting.", 0));

		//move this to CSV file
		//All the rooms
		room0 = new Room("Bedroom", "A wooden room with a shabby carpet. There is a door south of you.\n Items:", Rooms.NOEXIT, Rooms.Hallway, Rooms.NOEXIT, Rooms.NOEXIT, bedroomItems); //????? ARRAY???
		room1 = new Room("Hallway", "A long stretch of walk that has tiles along the floor and wooden walls. There is light west of you.\n Items:", Rooms.Bedroom, Rooms.NOEXIT, Rooms.Kitchen, Rooms.NOEXIT, hallwayItems);
		room2 = new Room("Kitchen", "Bright fluorescent lights illuminate the carpet floors and wooden countertops. There is a Door South of you\n Items:", Rooms.NOEXIT, Rooms.Door, Rooms.NOEXIT, Rooms.Hallway, kitchenItems);
		room3 = new Room("Door", "A metal door that was installed wrong as the keyhole faces you. There is a room to the east of you.\n Items:", Rooms.Kitchen, Rooms.NOEXIT, Rooms.NOEXIT, Rooms.Storage, doorItems);
		room4 = new Room("Storage", "A small carpet-filled closet with white shelving that begins from the floor and continues until they touch the roof.\n Items:", Rooms.NOEXIT, Rooms.NOEXIT, Rooms.Door, Rooms.NOEXIT, storageItems);

		//enter hashmaps into map.
		//FIX THE ROOMS
		map.put(Rooms.Bedroom, room0);
		map.put(Rooms.Hallway, room1);
		map.put(Rooms.Kitchen, room2);
		map.put(Rooms.Door, room3);
		map.put(Rooms.Storage, room4);


		//attains value using a key
		/*for (Entry<Rooms, Room> m : map.entrySet()) {
			System.out.println(m.getKey() + " : " + m.getValue().getDescription());
			
		} */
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