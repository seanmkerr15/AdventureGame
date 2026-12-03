package main;

public class Player {
	//static means only one of something(they all share it)
	private static Room location; //Room where player is currently at
	private static String aName;
	private static String aDescription;
	
	
	public Player(String aName, String aDescription, Room aRoom) {
		aName = aName;
		aDescription = aDescription;
		location = aRoom;
		
	}


	public static Room getLocation() {
		return location;
	}


	public static void setLocation(Room newpos) {
		location = newpos;
	}


	public static String getaName() {
		return aName;
	}



	public static String getaDescription() {
		return aDescription;
	}
	
	


	
	

}
