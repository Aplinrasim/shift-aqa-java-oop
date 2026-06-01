package homework22;
public interface Action {
    String getName();
    void fire();

    void charge();

    default void run() {
        System.out.println(getName() + " is running");
    }
}