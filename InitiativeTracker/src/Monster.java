public class Monster {
    private String name;
    private int initiativeBonus;
    private int initiative;

    public Monster(String name, int initiativeBonus) {
        this.name = name;
        this.initiativeBonus = initiativeBonus;
        this.initiative = 0;
    }

    public String getName() {
        return name;
    }

    public int getInitiativeBonus() {
        return initiativeBonus;
    }

    public int getInitiative() {
        return initiative;
    }

    public void setInitiative(int initiative) {
        this.initiative = initiative;
    }
    

}
