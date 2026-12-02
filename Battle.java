import java.util.InputMismatchException;
import java.util.Scanner;

public class Battle {
	private Player player;
	private Dragon dragon;
	private Scanner input;
	
	public Battle(Player player, Dragon dragon, Scanner input) {
		this.player = player;
		this.dragon = dragon;
		/* we don't need to create a new scanner since main will
		be handling character customization */
		this.input = input;
	}
	
	private void displayActions() {
		System.out.println("\nWhat would you like to do?");
		System.out.println("1. Fight");
		System.out.println("2. Talk");
		System.out.println("3. Heal");
		System.out.println("4. Run");
	}
	
	private int getPlayerChoice() {
		while (true) {
			displayActions();
			
			System.out.print("Enter your choice (1-4): ");
			
			try {
				int choice = input.nextInt();
				
				if (choice >= 1 && choice <= 4) {
					return choice;
				} else {
					System.out.println("Please enter a valid number from 1 to 4.");
				}
				
			} catch (InputMismatchException e) {
				System.out.println("Invalid input. Please enter a number.");
				input.nextLine();
			}
		}
	}
	
	public void startBattle() {
		boolean escaped = false;
		
		while (player.health > 0 && dragon.health > 0 && !escaped) {
			System.out.println("\n--- BATTLE STATUS ---");
			System.out.println(player.name + " Health: " + player.health + "/" + player.maxHealth);
			
			System.out.println(dragon.name + " Health: " + dragon.health + "/" + dragon.maxHealth);
			
			int choice = getPlayerChoice();
			
			switch (choice) {
				case 1:
					fight();
					break;
				
				case 2:
					talk();
					break;
					
				case 3:
					heal();
					break;
					
				case 4:
					escaped = run();
					break;
			}
			
			if (!escaped && player.health > 0 && dragon.health > 0) {
				dragonTurn();
			}
		}
		
		if (escaped) {
			System.out.println("You escaped from the dragon!");
		} else if (player.health <= 0) {
			System.out.println("You have been defeated!");
		} else if (dragon.health <= 0) {
			System.out.println("Congratulation! You defeated Roxalion");
		}
	}
	
	private void fight() {
		
		int damage = player.rollDamage();
		
		dragon.health = Math.max(0, dragon.health - damage);
		
		System.out.println("\nYou attacked Roxalion!");
		System.out.println("You dealt " + damage + " damage.");
	}
	
	private void talk() {
		System.out.println("Attempt to talk to Roxalion.");
		System.out.println("\"Why do we have to fight?\" you ask.");
	}
	
	private void heal() {
		int previousHealth = player.health;
		
		player.health = Math.min(player.maxHealth, player.health + 20);
		
		int healthRestored = player.health - previousHealth;
		
		System.out.println("\nYou are healing!");
		System.out.println("You restored " + healthRestored + " health.");
	}
	
	private boolean run() {
		System.out.println("\nYou decided to escape Roxalion!");
		return true;
	}
	
	private void dragonTurn() {
		int damage = dragon.rollDamage();
		
		player.health = Math.max(0,player.health - damage);
		
		System.out.println("\nRoxalion is attacking!");
		System.out.println("The dragon dealt " + damage + " damage.");
	}

}
