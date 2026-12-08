package main;

import java.io.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GameEngine {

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
		List<String> commands = new ArrayList<>(Arrays.asList("take", "drop", "n", "north", "south", "s", "w", "west", "e", "east", "look", "use")); //enter more words
		List<String> objects = new ArrayList<>(Arrays.asList("key", "sandwich", "window", "nightstand", "painting", "knife", "apple", "crowbar", "keyhole")); //enter more words

		verb = wordList.get(0);
		if(wordList.size() == 1) {
			if(wordList.get(0).equals("take")||wordList.get(0).equals("drop")) {
				System.out.println(wordList.get(0) + " must be a two word command!");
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
				default:
					System.out.println(verb + " not understood");
					break;

				}
			}

		}

		//if it exceeds more than 2 words then it'll display an 'error' message
		else if (wordList.size() !=2) {
			System.out.println("Only 2 word commands are allowed!");
		} else {
			//grabs first and then second word
			noun = wordList.get(1);
			//uses contains function to check if these words are familiar
			if(!commands.contains(verb)) {
				System.out.println(verb + " is not a known verb!");
			}
			else if (!objects.contains(noun)) {
				System.out.println(noun + " is not a known noun!");
			}
			else {
				switch (verb) {
				case "take":
					System.out.println("You are taking this object: " + noun);
					takeOb(noun);
					//Call takeOb method
					break;
				case "drop":
					System.out.println("You are dropping this object: " + noun); //Call dropOb method
					break;
				case "use":
					System.out.println("You are using this object: " + noun); //Call useOb method
					break;
				default:
					System.out.println("How did you get past all my previous checks?");
					break;
				}
			}

		}
	}

	public String runCommand(String inputStr) {
		List<String> wl;
		String s = "\nok";
		//trims and set string to lower case
		String lowStr = inputStr.trim().toLowerCase();

		if(!lowStr.equals("q")) {
			//if string is not q then checks other cases
			if(lowStr.equals("")) {
				s = "You must enter a command";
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
			System.out.println("There is no exit in that direction.");
		}
		else {
			player.setLocation(gameMap.roomAt(newpos));
			currentRoom = newpos;
			look();
		}
	}
	//Easy access to display current room and description. 
	public void look() {
		System.out.println("\n You are in " + currentRoom + ": " + player.getLocation().getDescription());
		//AI helped me here.
		player.getLocation().getItems().list();

	}
	
	public void takeOb(String obName) {	
		//Need to check if object is in same room as player location. Need to iterate through the things inside a room to find the name of the object.
		//Need to change CanTake of treasure to false.
		//Need to add it to a player inventory.
		
	}


}//end main
