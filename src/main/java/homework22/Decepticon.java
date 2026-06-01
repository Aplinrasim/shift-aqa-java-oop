package homework22;

public class Decepticon extends Transformer implements Action {
    public String teamName;
    public final String eyeColor;
    public boolean kindness;
    public Decepticon(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "red";
        this.kindness = false;
    }
    // СЕТТЕР для изменения kindness
    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }
    public void transform() {
        System.out.println(name + " трансформируется в наземный транспорт, воздушный транспорт, оружие или технику");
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
