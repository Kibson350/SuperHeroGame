public class Superhero {
  private String name;
  private String costume;
  private String weapon;
  private boolean life;
  private int weaponStrength;

  // Part 3, step 1: default constructor
  public Superhero() {
    this.name = "No name";
    this.costume = "a t-shirt";
    this.weapon = "fist";
    this.life = true;
    this.weaponStrength = 0;
  }

  // Part 2, step 1: random weapon strength from 1 to 10
  public Superhero(String name, String costume, String weapon) {
    this.name = name;
    this.costume = costume;
    this.weapon = weapon;
    this.life = true;
    this.weaponStrength = (int) (Math.random() * 10) + 1;
  }

  // Part 2, step 2: choose the weapon strength yourself
  public Superhero(String name, String costume, String weapon, int weaponStrength) {
    this.name = name;
    this.costume = costume;
    this.weapon = weapon;
    this.life = true;
    this.weaponStrength = weaponStrength;
  }

  public String getName() {
    return name;
  }

  public String getWeapon() {
    return weapon;
  }

  public int getWeaponStrength() {
    return weaponStrength;
  }

  public boolean isAlive() {
    return life;
  }

  public void loseLife() {
    life = false;
  }

  // Part 3, step 2a: weaponStrength plus a random number from 1 to powerLevel
  public int specialAttack(int powerLevel) {
    return weaponStrength + (int) (Math.random() * powerLevel) + 1;
  }

  // Part 3, step 2b: set weaponStrength to a random number from 1 to 10
  public void setWeaponStrength() {
    this.weaponStrength = (int) (Math.random() * 10) + 1;
  }

  // Part 3, step 2c: set weaponStrength to a given value
  public void setWeaponStrength(int weaponStrength) {
    this.weaponStrength = weaponStrength;
  }

  public String toString() {
    String superHeroDetails = name + " wearing a " + costume + " with " + weapon
        + " (strength " + weaponStrength + ")";
    if (!life) {
      superHeroDetails += " [defeated]";
    }
    return superHeroDetails;
  }
}
