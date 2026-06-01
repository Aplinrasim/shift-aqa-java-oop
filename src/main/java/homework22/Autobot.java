package homework22;

public class Autobot extends Transformer implements Action {
    public String teamName;
    public final String eyeColor;
    public boolean kindness;

    public Autobot(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "blue";
        this.kindness = true;
    }
    // СЕТТЕР для изменения kindness
    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }

    public void transform() {
        System.out.println(name + "трансформируется в транспортное средство");
    }

    public String getName() {
        return this.name;
    }
    public void fire() {
        System.out.println(name + " is firing");
    }
    public void charge() {
        System.out.println(name + " is charging");
    }
}
