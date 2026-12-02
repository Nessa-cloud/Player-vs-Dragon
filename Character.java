import java.util.Random;

public class Character {
        /* these are going to be features that
        the player and the dragon will share, so
        that means we only really need to add
        anything new to the profiles for the dragon
        and the player */

        String name;
        String description;
        /* some more descriptions for when you are losing or winning */
        String midHealthDesc;
        String lowHealthDesc;
        /* numbers */
        int health;
        int maxHealth;
        int minDamage;
        int maxDamage;

        /* the player and the dragon will be doing
        random amounts of damage, so use character to roll 
        the amount of damage they will be doing */
        Random random = new Random();

        public int rollDamage() {
            return random.nextInt(maxDamage - minDamage + 1) + minDamage;
        }

        /* this will make it so the player and the dragon have their own 
        unique attacks */
        public abstract void attack();
}
