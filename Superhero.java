public class Superhero {
  private String name;
  private String costume;
  private String weapon;
  private boolean life;
  private int weaponStrength;

  // Step 1: weapon strength is a random number from 1 to 10
  public Superhero(String name, String costume, String weapon) {
    this.name = name;
    this.costume = costume;
    this.weapon = weapon;
    this.life = true;
    this.weaponStrength = (int) (Math.random() * 10) + 1;
  }

  // Step 2: choose the weapon strength yourself
  public Superhero(String name, String costume, String weapon, int weaponStrength) {
    this.name = name;
    this.costume = costume;
    this.weapon = weapon;
    this.life = true;
    this.weaponStrength = weaponStrength;
  }

  // Step 3: accessors needed by superheroFight()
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

  public String toString() {
    String superHeroDetails = name + " wearing a " + costume + " with " + weapon
        + " (strength " + weaponStrength + ")";
    if (!life) {
      superHeroDetails += " [defeated]";
    }
    return superHeroDetails;
  }
}
