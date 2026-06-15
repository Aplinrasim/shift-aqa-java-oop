package homework22;

public class Autobot extends Transformer implements Action {
    private String teamName;
    private final String eyeColor;
    private boolean kindness;

    public Autobot(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "blue";
        this.kindness = true;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getEyeColor() {
        return eyeColor;
    }

    public boolean isKindness() {
        return kindness;
    }

    // СЕТТЕР для изменения kindness
    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }

    @Override
    public void transform() {
        System.out.println(getName() + "трансформируется в транспортное средство");
    }

    @Override
    public void fire() {
        System.out.println(getName() + " is firing");
    }

    @Override
    public void charge() {
        System.out.println(getName() + " is charging");
    }

    @Override
    public void run() {
        System.out.println(getName() + " бежит");
    }
}
