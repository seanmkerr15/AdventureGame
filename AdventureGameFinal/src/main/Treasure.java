package main;

public class Treasure {
	//Holds the objects that you can pick up or not.

	private int value;
	private String name;
	private String description;

	private boolean canTake = true;

	public Treasure(String aName, String aDescription, int aValue) {
		this.name = aName;
		this.description = aDescription;
		this.value = aValue;
	}

	public Treasure(String aName, String aDescription, int aValue, boolean aCanTake) {
		this.name = aName;
		this.description = aDescription;
		this.value = aValue;
		this.canTake = aCanTake;
	}

	public int getValue() {
		return value;
	}

	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public void setCanTake(boolean condition) {
		this.canTake = condition;
	}

	public boolean getCanTake() {
		return canTake;
	}

}
