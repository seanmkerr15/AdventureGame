package main;

public class Player {
	//static means only one of something(they all share it)
	private Room location; //Room where player is currently at
	private String aName;
	private String aDescription;
	
	
	public Player(String aName, String aDescription, Room aRoom) {
		this.aName = aName;
		this.aDescription = aDescription;
		this.location = aRoom;
		
	}


	public Room getLocation() {
		return location;
	}


	public void setLocation(Room newpos) {
		location = newpos;
	}


	public String getaName() {
		return aName;
	}



	public String getaDescription() {
		return aDescription;
	}
	
	


	
	

}
