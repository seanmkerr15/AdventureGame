package main;

class Node {
	Treasure data;
	Node next;

	Node(Treasure data) {
		this.data = data;
		this.next = null;
	}
}

public class Inventory {
	private Node head;

	public void prepend(Treasure t) {
		prependNode(new Node(t));
	}
	private void prependNode(Node newT) {
		if (head == null) {
			head = newT;
		}
		else {
			newT.next = head;
			head = newT;
		}
	}

	public Treasure find(String name) {
		Node currentNode = head;
		while (currentNode != null) {
			if (currentNode.data.getName().equalsIgnoreCase(name)) {
				return currentNode.data;
			}
			currentNode = currentNode.next;
		}
		return null;
	}

	public void list() {
		Node currentNode = head;
		while (currentNode != null) {
			System.out.println("\n" + currentNode.data.getName() + ": "  + currentNode.data.getDescription() + ", ");
			currentNode = currentNode.next;
		}
	}
	
	public int CheckInvenSize() {
		Node currentNode = head;
		int count = 0;
		while (currentNode != null) {
			count++;
			currentNode = currentNode.next;
		}
		return count;
	}

	private void removeNodeAfter(Node currentNode) {
		if (currentNode == null) {
			Node succeedingNode = head.next;
			head = succeedingNode;
		}
		else if(currentNode.next != null) {
			Node succeedingNode = currentNode.next.next;
			currentNode.next = succeedingNode;
		}
	}

	public String remove(String itemToRemove) {
		Node previous = null;
		Node current = head;
		while(current != null) {
			if(current.data.getName().equalsIgnoreCase(itemToRemove)) {
				removeNodeAfter(previous);
				return itemToRemove + " has been removed from inventory.";
			}
			previous = current;
			current = current.next;
		}
		return "Could not find " + itemToRemove;
	}




}
