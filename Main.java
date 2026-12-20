public class Main {

  public static void main(String[] args) {
    // Part 3, step 3: placeholder from the default constructor
    Superhero placeholder = new Superhero();

    // Part 3, step 4
    Superhero batman = new Superhero("Batman", "Batsuit", "Batarang");
    Superhero spiderman = new Superhero("Spiderman", "Redsuit", "Superweb");

    // Part 3, step 5
    System.out.println(batman);
    System.out.println(spiderman);

    // Part 3, step 6
    System.out.println("The Green Goblin shows up...");
    spiderman.loseLife();
    System.out.println(spiderman);

    // Part 3, step 7
    int batmanSpecial = batman.specialAttack(4);
    int placeHolderSpecial = placeholder.specialAttack(9001);

    // Part 3, step 8
    System.out.println(batman.getName() + " uses his special attack and deals " + batmanSpecial + " damage.");
    System.out.println(placeholder.getName() + " uses his special attack and deals " + placeHolderSpecial + " damage.");
  }

  // Part 2: fight decided by weapon strength
  public static void superheroFight(Superhero hero1, Superhero hero2) {
    System.out.println(hero1.getName() + " (" + hero1.getWeapon() + ", strength "
        + hero1.getWeaponStrength() + ") vs " + hero2.getName() + " ("
        + hero2.getWeapon() + ", strength " + hero2.getWeaponStrength() + ")");

    int strength1 = hero1.getWeaponStrength();
    int strength2 = hero2.getWeaponStrength();

    if (strength1 > strength2) {
      System.out.println(hero1.getName() + " wins!");
      hero2.loseLife();
    } else if (strength2 > strength1) {
      System.out.println(hero2.getName() + " wins!");
      hero1.loseLife();
    } else {
      System.out.println("It's a draw!");
    }
  }
}
