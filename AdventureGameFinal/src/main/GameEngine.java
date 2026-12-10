package main;

import java.io.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameEngine {

	private boolean win = false;
	private Rooms currentRoom = Rooms.Bedroom;

	private Map gameMap = new Map();
	private Player player = gameMap.getPlayer();

	Inventory inventory = new Inventory();
	Inventory playerInventory = new Inventory();

	public List<String> wordList(String input) {
		//breaks down words or sentences that contain delimiter and throws away the delimiter
		//Where to split the string 
		String delims = "[ \t,.:;?!\"']+";
		List<String> strList = new ArrayList<>();
		String[] words = input.split(delims);

		for (String word : words) {
			strList.add(word);
		}
		return strList;
	}

	public void parseCommand(List<String>wordList) {

		String verb;
		String noun;
		//two lists that contains command (verbs) and objects (nouns)
		List<String> commands = new ArrayList<>(Arrays.asList("take", "drop", "n", "north", "south", "s", "w", "west", "e", "east", "look", "use", "map", "inventory")); //enter more words
		List<String> objects = new ArrayList<>(Arrays.asList("sandwich", "window", "nightstand", "painting", "knife", "apple", "crowbar", "keyhole", "key")); //enter more words
		
		if (wordList.isEmpty()) {
			System.out.println("-> You must enter a command.");
			return;
		}
		
		verb = wordList.get(0);
		if(wordList.size() == 1) {
			if(wordList.get(0).equals("take")||wordList.get(0).equals("drop")) {
				System.out.println("-> " + wordList.get(0) + " must be a two word command!");
			}
			else {
				switch (verb) {
				case "n":
				case "north":
					//AI helped me here.
					MovePlayer((player.getLocation().getN()));
					break;
				case "s":
				case "south":
					MovePlayer((player.getLocation().getS()));
					break;
				case "w":
				case "west":
					MovePlayer((player.getLocation().getW()));
					break;
				case "e":
				case "east":
					MovePlayer((player.getLocation().getE()));
					break;
				case "look":
					look();
					break;
				case "map":
					getMap();
					break;
				case "inventory":
					getInventory();
					break;
				default:
					System.out.println("-> " + verb + " not understood");
					break;

				}
			}

		}

		//if it exceeds more than 2 words then it'll display an 'error' message
		else if (wordList.size() !=2) {
			System.out.println("-> Only 2 word commands are allowed!");
		} else {
			//grabs first and then second word
			noun = wordList.get(1);
			//uses contains function to check if these words are familiar
			if(!commands.contains(verb)) {
				System.out.println("-> " + verb + " is not a known verb!");
			}
			else if (!objects.contains(noun)) {
				System.out.println("-> " + noun + " is not a known noun!");
			}
			else {
				switch (verb) {
				case "take":
					takeOb(noun);
					break;
				case "drop":
					dropOb(noun);
					break;
				case "use":
					useOb(noun);
					break;
				default:
					System.out.println("-> How did you get past all my previous checks?");
					break;
				}
			}

		}
	}

	public String runCommand(String inputStr) {
		List<String> wl;
		//trims and set string to lower case
		String lowStr = inputStr.trim().toLowerCase();
		String s = "";
		if(!lowStr.equals("q")) {
			//if string is not q then checks other cases
			if(lowStr.equals("")) {
				System.out.println("-> You must enter a command"); 
			} else {
				//the code will run if neither of the above are true
				wl = wordList(lowStr);
				//after wordList is ran then it returns strList into parseCommand
				parseCommand(wl);
			}
		}
		return s;
	}

	private void MovePlayer(Rooms newpos) {
		if(newpos == Rooms.NOEXIT) {
			System.out.println("-> There is no exit in that direction.");
		}
		else {
			player.setLocation(gameMap.roomAt(newpos));
			currentRoom = newpos;
			look();
		}
	}
	//Easy access to display current room and description. 
	public void look() {
		System.out.println("\n-> You are in " + currentRoom + ": " + player.getLocation().getDescription());
		//AI helped me here.
		player.getLocation().getItems().list();

	}

	public void takeOb(String obName) {	
		//method performs checks to see if item can be picked up and then removes it from room then adds to playerInventory.
		Treasure item = player.getLocation().getItems().find(obName);
		if (item == null) {
			System.out.println("-> " + obName + " isn't in this room.");
			return;
		}
		//checks if item is takeable
		if(!item.getCanTake()) {
			System.out.println("-> The " + obName + " cannot be picked up.");
			return;
		}
		//if playerInventory is more than 2 items then they're inventory is full.
		if (playerInventory.CheckInvenSize() >= 2) {
			System.out.println("-> Your inventory is full");
			return;
		}
		else {
			//if everything else fails then the code finally runs.
			if (item.getName().equalsIgnoreCase("keyhole")) {
				//placer
			}
			player.getLocation().getItems().remove(obName);
			playerInventory.prepend(item);
			System.out.println("-> You have picked up " + obName + ".");
		}

	}

	public void dropOb(String obName) {
		Treasure item = playerInventory.find(obName);

		//if method returns null then they do not posses object
		if (item == null) {
			System.out.println("-> You are not carrying " + obName + ".");
			return;
		}
		else {
			//puts object in current location and removes from inventory.
			playerInventory.remove(obName);
			player.getLocation().getItems().prepend(item);
			System.out.println("-> You have dropped " + obName + ".");
		}
	}

	public void useOb(String obName) {
		Treasure item = playerInventory.find(obName);

		if (item == null) {
			System.out.println("-> You are not carrying " + obName + ".");
			return;
		}

		if (item.getValue() == 1) {
			playerInventory.remove(obName);
			System.out.println("-> You have ate " + obName + ". You feel as if you may regret it within a few hours.");
			return;
		}

		if (item.getName().equalsIgnoreCase("crowbar") && currentRoom == Rooms.Bedroom) {
			setWin(true);
			System.out.println("-> You pry the nails out of the window with the crowbar. After the boards fall to the ground you attempt to open the window.");
			System.out.println("->The window refuses to open so you break the glass and attempt to clear glass from the window as best as you can.");
			System.out.println("-> You eventually climb out the window, cutting yourself in the process anyway. You escape into the forest leaving a faint trail of blood behind.");
			System.out.println("\n-> Thank you for playing my game.");
			return;
		}


		if(item.getName().equalsIgnoreCase("key") && playerInventory.find("keyhole") != null) {
			System.out.println("-> The key does not fit.");
			return;
		}
		if(item.getName().equalsIgnoreCase("key") && currentRoom == Rooms.Door) {
			System.out.println("-> The key does not fit. The keyhole falls to the floor, seemingly poorly glued onto the door.");
			return;
		}
		else {
			System.out.println("-> " + obName + " cannot be used.");
		}
	}

	public void getMap() {
		System.out.println("              Bedroom");
		System.out.println("                 |");
		System.out.println("Kitchen-------Hallway");
		System.out.println(" |");
		System.out.println("Door--Storage");
		look();
	}
	public void setWin(boolean input) {
		win = input;
	}
	public boolean getWin() {
		return win;
	}
	
	//Ai helped me.
	public void getInventory() {
		if (playerInventory.CheckInvenSize() == 0) {
			System.out.println("-> Your inventory is empty.");
			return;
		}
		System.out.println("You are carrying:");
		playerInventory.list();
	}



}//end main
