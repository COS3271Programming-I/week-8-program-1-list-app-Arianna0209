package week8;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class ListAPP {

	// This program allows the user to create and edit a list.
	
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		
		// Tell the user what the program does:
		System.out.println("This program allows you to create a list and then add, remove, or edit any item.");
		
		// Ask the user to enter the number of items they want initially in their list:
		System.out.println("How many items would you like to start with in your list? ");
		int initialLength = userinput.nextInt();
		userinput.nextLine();
		
		// Create the list:
		List<Object> userList = new ArrayList<>();
		
		// Have the user input the items:
		int count;
		System.out.println("\nEnter the items. Press enter after each one.");
		for (count = 0; count < initialLength; count++) {
			userList.add(userinput.nextLine());
		}
			
		// Show the user their list:
		System.out.println("\nHere is your list:");
		System.out.println(userList);
		
		// Ask the user if they would like to change something:
		System.out.println("\nWould you like to change anything? Type \"add\" to add a new item, "
				+ "\"edit\" to edit an item, \"delete\" to delete an item, or \"no\" if you're happy "
				+ "with your list. ");
		String action = userinput.nextLine();
		action = action.toLowerCase();
		
		Boolean change = false;
		if (!action.equals("no")) {change = true;}
		while (change) {
			if (action.equals("add") || action.equals("edit") || action.equals("delete")) {
				// Add, edit, or delete an item:
				if (action.equals("add")) {
					// Have the user enter what they want to add:
					System.out.println("\nEnter the item you would like to add to the list: ");
					userList.add(userinput.nextLine());
				}
				else if (action.equals("edit")) {
					// Ask the user what they would like to edit:
					System.out.println("\nEnter the index number of the item you would like to edit (starting at 0): ");
					int index = userinput.nextInt();
					userinput.nextLine();
					
					// Ask the user what they would like to change it to: 
					System.out.println("\nWhat would you like to change " + userList.get(index) + " to? ");
					
					// Delete the item the user would like to change:
					userList.remove(index);
					
					// Add the new item:
					userList.add(index, userinput.nextLine());
					
				}
				else if (action.equals("delete")) {
					// Ask the user what they would like to delete and then delete it:
					System.out.println("\nEnter the index number of the item you would like to delete (starting at 0): ");
					int index = userinput.nextInt();
					userinput.nextLine();
					System.out.println(userList.get(index) + " removed.");
					userList.remove(index);
				}
				
				// Show the user their list:
				System.out.println("\nHere is your new list:");
				System.out.println(userList);
				
				// Ask the user if they would like to change anything else: 
				System.out.println("\nWould you like to change anything else? Type \"add\" to add a new item, "
						+ "\"edit\" to edit an item, \"delete\" to delete an item, or \"no\" if you're happy "
						+ "with your list. ");
				action = userinput.nextLine();
				action = action.toLowerCase();
				if (action.equals("no")) {change = false;}
			}
			
			else {
				// Tell the user their input was invalid and to try again.
				System.out.println("\nYour input was invalid. You must enter \"add\", \"edit\", \"delete\", or \"no\".");
				System.out.println("Try again entering your preferred action: ");
				action = userinput.nextLine();
				action = action.toLowerCase();
				if (action.equals("no")) {change = false;}
			}

		}
		
		// Tell the user the program has ended.
		System.out.println("\nThe program has ended.");

	}

}
