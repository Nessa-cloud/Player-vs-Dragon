public class Player extends Character {
    /* this is who the player is going to be!
    this will describe everything for our knight

     declared some strings for customization purposes and 
     for flavor text.*/
    String pronouns;
    String houseName;

    /* pronouns for character customization. */
    String possessive;

    /* default profile */
    public Player() {
        name = "Ochre";
        houseName = "Lyell";
        pronouns = "they/them";

        /* health and max health will be separate, as
        maxHealth will appear during a check and health is
        what the player will currently have */
        health = 100;
        maxHealth = 100;
        minDamage = 3;
        maxDamage = 15;
        description = "A brave knight sent to slay a dragon.";

        /* player description when they are weaker */
        midHealthDesc = "A brave knight sent to fight a dragon. Currently is losing to said dragon, with lots of burns and cuts.";
        lowHealthDesc = "A scared knight sent to inconvenience a dragon. Barely worth the fight.";
    }

    // Override the attack method for the player.
    @Override
    public int attack() {

        /* pronouns for character customization. */
        if (pronouns.equals("he/him")) {
            possessive = "his";
        } else if (pronouns.equals("she/her")) {
            possessive = "her";
        } else {
            possessive = "their";
        }

        /* list of attacking flavor text */
        String[] attacks = {
            " swings " + possessive + " sword!",
            " throws treasure at the dragon!",
            " charges with " + possessive + " sword!",
            " counters!",
            " punches!",
            " cuts the dragon with " + possessive + " sword!",
            " flails " + possessive + " sword!",
            " kicks!",
            " thrashes!"
        };

        /* this will randomly pick an attack line */
        int index = random.nextInt(attacks.length);
        System.out.println(name + attacks[index]);

        return rollDamage();
    }
}

       
      

     
