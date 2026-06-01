package homework22;
public abstract class Transformer {
    public String name;

    public Transformer(String name) {
        this.name = name;
    }

    public abstract void transform();
}
