package main;

public class Player {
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
		this.location = newpos;
	}


	public String getaName() {
		return aName;
	}



	public String getaDescription() {
		return aDescription;
	}
	
	private void MovePlayer(Rooms newpos) {
		if(newpos == Rooms.NOEXIT) {
			System.out.println("There is no exit in that direction.");
		}
		else {
			setLocation(newpos);
		}
	}


	
	

}
