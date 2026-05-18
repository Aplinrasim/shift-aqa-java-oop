public class Decepticon extends Transformer{
    public String teamName;
    public final String eyeColor;
    public boolean kindness;
    public Decepticon(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "red";
        this.kindness = false;
    }
    public void transform() {
        System.out.println(name + " трансформируется в наземный транспорт, воздушный транспорт, оружие или технику");
    }
}
