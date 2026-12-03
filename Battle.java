import java.util.InputMismatchException;
import java.util.Scanner;

public class Battle {
    private Player player;
    private Dragon dragon;
    private Scanner input;

    // Tracks number of conversations with Roxalion
    private int talkCount = 0;
    private final int MAX_TALK = 3;
    private final int TALK_HEALTH_REWARD = 10;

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
        System.out.println("4. Check health");
        System.out.println("5. Run");
    }

    private int getPlayerChoice() {
        while (true) {
            displayActions();

            System.out.print("Enter your choice (1-5): ");

            try {
                int choice = input.nextInt();

                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.println("Please enter a valid number from 1 to 5.");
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
            /* System.out.println(player.name + " Health: " + player.health + "/" + player.maxHealth);
            System.out.println(dragon.name + " Health: " + dragon.health + "/" + dragon.maxHealth); 
            
            player should utilize the check i think*/

            int choice = getPlayerChoice();

            // Determines whether the dragon gets a turn
            boolean dragonResponds = true;

            switch (choice) {
                case 1:
                    fight();
                    break;

                case 2:
                    /* player won't get penalized for talking */
                    dragonResponds = talk();
                    continue;

                case 3:
                    heal();
                    break;

                case 4:
                    checkHealth();
                    dragonResponds = false;
                    continue;

                case 5:
                    escaped = run();
                    break;
            }

            if (dragonResponds && !escaped
                    && player.health > 0 && dragon.health > 0) {
                dragonTurn();
            }
        }

        if (escaped) {
            System.out.println("You escaped from the dragon!");
        } else if (player.health <= 0) {
            System.out.println("You have been defeated!");
        } else if (dragon.health <= 0) {
            System.out.println("\nCongratulations! You defeated Roxalion.");
            chooseEnding();
        }
    }

    private void fight() {
        int damage = player.attack();

        dragon.health = Math.max(0, dragon.health - damage);

        System.out.println("You dealt " + damage + " damage.");
    }

     private boolean talk() {

    	if (talkCount >= MAX_TALK) {
    		System.out.println("\nYou have already talked to Roxalion three times.");
    		System.out.println("You cannot talk to her again.");
    		return false;
    	}

    	talkCount++;

    	System.out.println("\nAttempt to talk to Roxalion.");

    	// Each conversation has a different dialogue.
    	if (talkCount == 1) {
    		System.out.println("\"Why do we have to fight?\" you ask.");
    		System.out.println("Roxalion hisses. \"Because humans never know when to leave a dragon alone!\"");
    	}
    	else if (talkCount == 2) {
    		System.out.println("\"Have you ever considered anger management?\" you ask.");
    		System.out.println("Roxalion snarls. \"I AM perfectly calm!\"");
    		System.out.println("Roxalion breathes fire in frustration.");
    	}
    	else if (talkCount == 3) {
    		System.out.println("\"What if I told you that you're a very beautiful dragon?\" you say.");
    		System.out.println("Roxalion pauses and tilts her head with a puzzled expression. \"Wait... Are you trying to flatter me?\"");
    	}

    	/* int previousHealth = player.health;

    	player.health = Math.min(player.maxHealth,player.health + TALK_HEALTH_REWARD);
    			
    	int healthRestored = player.health - previousHealth;

    	System.out.println("You restored " + healthRestored + " health."); 
        
        player will be rewarded with extra health!*/
        System.out.println();
        System.out.println(player.name + " gained health for attempting to be peaceful.");
		player.health = player.health + 10;

    	System.out.println("Conversations remaining: " + (MAX_TALK - talkCount));

    	return true;
    }

    private void heal() {
        int previousHealth = player.health;

        player.health = Math.min(player.maxHealth, player.health + 20);

        int healthRestored = player.health - previousHealth;

        System.out.println("\nYou are healing!");
        System.out.println("You restored " + healthRestored + " health.");
    }

    // Health check feature
    private void checkHealth() {
        System.out.println("\n--- CHARACTER HEALTH CHECK ---");

        displayCharacterHealth(player);
        displayCharacterHealth(dragon);
    }

    // Displays the character's description based on their health.
    private void displayCharacterHealth(Character character) {
        double healthPercentage =
            (double) character.health / character.maxHealth;

        System.out.println("\n" + character.name + ": "
            + character.health + "/" + character.maxHealth + " health");

        if (character.health <= 0) {
            System.out.println(character.name + " has been defeated!");
        } else if (healthPercentage <= 0.25) {
            System.out.println(character.lowHealthDesc);
        } else if (healthPercentage <= 0.50) {
            System.out.println(character.midHealthDesc);
        } else {
            System.out.println(character.description);
        }
    }

    private boolean run() {
        System.out.println("\nYou decided to escape Roxalion!");
        return true;
    }

    private void dragonTurn() {
        int damage = dragon.attack();

        player.health = Math.max(0, player.health - damage);

        System.out.println("Roxalion dealt " + damage + " damage.");
    }

    // Choosing what happens to Roxalion.
    private void chooseEnding() {
        input.nextLine();

        while (true) {
            System.out.println("\nRoxalion collapses and falls to the ground with a BOOM!");
		    System.out.println("She eyes " + player.name + "'s approach and tilts her head to you, accepting that she has been beaten.");
		    System.out.println("As " + player.name + "'s sword gleams in the light, you begin to wonder what you could do. The king did say you had to get rid of the dragon, but must it be so bloody? After all, you two did just fight. It could be a lesson learned for everyone!");
            System.out.println("\nWhat will you do with Roxalion?");
            System.out.println("1. Spare Roxalion");
            System.out.println("2. Kill Roxalion");
            System.out.print("Enter your choice (1-2): ");

            try {
                int choice = input.nextInt();

                if (choice == 1) {
                    System.out.println("\nYou chose to spare Roxalion.");
                    System.out.println("She gets back up with a confused expression, but wastes no time. She scrambles to the entrance, her claws leaving scratches on the floor, and flies away.");
                    System.out.println("She will never be seen again.");
                    System.out.println("Roxalion can live!");
                    break;

                } else if (choice == 2) {
                    System.out.println("\nYou chose to kill Roxalion.");
                    System.out.println("Without any hesitation, " + player.name + " chops her head off with the sword.");
                    System.out.println("Roxalion's story comes to an end!");
                    break;

                } else {
                    System.out.println("Please enter choice 1 or 2.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            }
        }
    }
}

	
	
		
	
	
	
		
	
