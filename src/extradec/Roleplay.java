package extradec;

public class  Roleplay{
    public static void main(String[] args) {
        GameCharacter[] team = {
            new Warrior("Draco"), new Mage("Aurelia")
        };
        team[0].takeDamage(30);
        System.out.println(team[0].getHp());
        for (GameCharacter member : team) {
            member.showSkill();
        }
    }
}

abstract class GameCharacter {
    private final String name;
    private int hp = 100;

    protected GameCharacter(String name) {
        this.name = name;
    }

    public final int getHp() {
        return hp;
    }

    public final void takeDamage(int damage) {
        if (damage > 0) {
            hp = Math.max(0, hp - damage);
        }
    }

    public abstract String skill();

    public final void showSkill() {
        System.out.println(name + " -> " + skill());
    }
}

class Warrior extends GameCharacter {
    public Warrior(String name) { super(name); }

    @Override
    public String skill() { return "Sword Slash"; }
}

class Mage extends GameCharacter {
    public Mage(String name) { super(name); }

    @Override
    public String skill() { return "Fireball"; }
}
