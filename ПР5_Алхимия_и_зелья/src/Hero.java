public class Hero {
    private String name;
    private int strength;
    private int intelligence;

    public Hero(String name, int strength, int intelligence) {
        this.name = name;
        setStrength(strength);
        setIntelligence(intelligence);
    }

    public String getName() {
        return name;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        if (strength < 0) {
            this.strength = 0;
        } else if (strength > 100) {
            this.strength = 100;
        } else {
            this.strength = strength;
        }
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(int intelligence) {
        if (intelligence < 0) {
            this.intelligence = 0;
        } else if (intelligence > 100) {
            this.intelligence = 100;
        } else {
            this.intelligence = intelligence;
        }
    }
}
