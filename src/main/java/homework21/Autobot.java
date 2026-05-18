public class Autobot extends Transformer {

    public String teamName;
    public final String eyeColor;
    public boolean kindness;

    public Autobot(String name,String teamName){
        super(name);
        this.teamName = teamName;
        this.eyeColor = "blue";
        this.kindness = true;
    }
    public void transform() {
        System.out.println(name + "трансформируется в транспортное средство");
    }

}
