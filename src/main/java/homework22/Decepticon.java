package homework22;

public class Decepticon extends Transformer implements Action {
    private String teamName;
    private final String eyeColor;
    private boolean kindness;

    public Decepticon(String name, String teamName) {
        super(name);
        this.teamName = teamName;
        this.eyeColor = "red";
        this.kindness = false;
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

    public void setKindness(boolean kindness) {
        this.kindness = kindness;
    }
    @Override
    public void transform() {
        System.out.println(getName() + " трансформируется в наземный транспорт, воздушный транспорт, оружие или технику");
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
