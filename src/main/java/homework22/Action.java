package homework22;
public interface Action {
    void fire();

    void charge();

    default void run() {
        System.out.println("Трансформер бежит");
    }
}