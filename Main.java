/* Player vs Dragon

an interactive text game by Bug Barlow and Vanessa Miheso

features:
- choice based gameplay
- random
- classes and objects
- exception handling
- inheritance
- polymorphism */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* make a scanner so the player can make decisions */
        Scanner input = new Scanner(System.in);

        /* initialize our characters */
        Player player = new Player();
        Dragon dragon = new Dragon();

        /* aks the player if they want to customize their
        knight or use the default preset (immersion is fun) */
        while (true) {
            System.out.println("Would you like to customize your character?");
            System.out.println("1. Customzie your knight");
            System.out.println("2. Use preset");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            /* the player should be able to choose what they want. 
            keep asking them until they choose one of the answers*/
            if (choice.equals("1")) {
                customizePlayer(player, input);
                break;
            } else if (choice.equals("2")) {
                break;
            } else {
                System.out.println("Please enter 1 or 2.");
                System.out.println();
            }
        }

        /* introduce the character and story. */
        System.out.println();
        System.out.println("Welcome, brave knight! Press Enter to continue!");
        System.out.println("You are " + player.name + " of House " + player.houseName + ". You have been called by the king to go to Mount Pyre and slay a dragon.");
        input.nextLine();

        System.out.println("You don't know much about this dragon. From everything you've been told, her name is Roxalion and she has been an absolute terror. She's claimed half the kingdom as her territory, has been raiding the nearby villages for food, and has stolen treasure from traders. Even worse-- she's eaten some of the good king's people!");
        input.nextLine();
        System.out.println("After a certain amount of years, the king has decided she cannot be reasoned with and has ordered you to kill her.");
        input.nextLine();
        System.out.println();
        System.out.println("And here you are, inside the dragon's lair. You managed to get in pretty quietly, she was sleeping on top of a mound of treasure, but she wakes when you accidentally knock over a golden goblet.");
        System.out.println("Sensing an intruder, Roxalion wakes and flares her wings. As you prepare to battle, you are struck with the question. What will you do?");
        input.nextLine();


        /* the battle should start after customization and the intro is done.*/
        Battle battle = new Battle(player, dragon, input);
        battle.startBattle();
    }

    public static void customizePlayer(Player player, Scanner input) {
        /* customization for the player to make the game a little
        more immersive. prompts the player to give the knight a name,
        a house name and pronouns. use trim to get rid of whitespace too */
        

        /* this is going to look at the default name and replace it
        with what the player wants, it needs a while loop to 
        ensure the player must say something*/
        while (true) {
            System.out.println();
            System.out.print("What is your knight's name?: ");
            String name = input.nextLine().trim();

            if (name.isBlank()) {
                break;
            } else if (name.matches("[a-zA-Z]+")) {
                /* regex should force the player to use only letters */
                player.name = name;
                break;
            } else {
                System.out.println("You can't have symbols or number in your name!");
            }
        }


        /* house name */

        /* house name should work similarly to the knight's name */
        while (true) {
            System.out.println();
            System.out.print("What house does your knight originate from?: ");
            String houseName = input.nextLine();

            if (houseName.isBlank()) {
                break;
            } else if (houseName.matches("[a-zA-Z]+")) {
                player.houseName = houseName;
                break;
            } else {
                System.out.println("You can't have symbols or number in your name!");
            }
        }

        /* prompt the player to give their knight pronouns */


        while (true) {
            System.out.println("What does your knight go by?");
            System.out.println("1. he/him");
            System.out.println("2. she/her");
            System.out.println("3. they/them");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            /* the player should be able to choose what they want. 
            keep asking them until they choose one of the answers*/
            if (choice.equals("1")) {
                player.pronouns = "he/him";
                break;
            } else if (choice.equals("2")) {
                player.pronouns = "she/her";
                break;
            } else if (choice.equals("3")) {
                player.pronouns = "they/them";
                break;
            } else {
                System.out.println("Please enter 1, 2, or 3.");
                System.out.println();
            }
        }
    }
}
