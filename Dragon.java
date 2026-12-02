public class Dragon extends Character {
    /* this is our dragon! this will describe 
    everything for her

     our dragon should be hardcoded and not customizable. */

     public Dragon() {
        name = "Roxalion";
        /* health and max health will be separate, as
        maxHealth will appear during a check and health is
        what the dragon will currently have */
        health = 120;
        maxHealth = 120;
        minDamage = 5;
        maxDamage = 15;
        description = "A lithe dragon with void black scales and beautiful sapphire eyes. Quite impressive, really.";
        /* dragon descriptions when she is weaker */
        midHealthDesc = "A lithe dragon with black scales and sapphire eyes. She has some cuts and is bleeding a little.";
        lowHealthDesc = "A pitiful dragon with black scales and sapphire eyes. She is bleeding quite a lot, and is breathing heavily.";
     }

      /* list of attacking flavor text */
      String[] attacks = {
         " swipes with her talons!",
         " breathes fire!",
         " whips her tail!",
         " counters!",
         " swings her wings!",
         " snaps her teeth!",
         " stomps her talons!",
         " pounds!",
         " tackles!",
         " slams her tail!",
         " smashes!"
      };

      /* this will randomly pick an attack line */
      int index = random.nextInt(attacks.length);
}
