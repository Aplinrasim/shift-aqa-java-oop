package homework22;
public class main {
    public static void main(String[] args) {

        Autobot optimus = new Autobot("Оптимус Прайм", "Автоботы");

        Decepticon megatron = new Decepticon("Мегатрон", "Десептиконы");

        //Автобот
        System.out.println("Имя: " + optimus.name);
        System.out.println("Команда: " + optimus.teamName);
        System.out.println("Цвет глаз: " + optimus.eyeColor);

        //По умолчанию автобот является добрым, если нужно изменить используем СЕТТЕР
        // optimus.setKindness(false);
        System.out.println("Добрый:" + optimus.kindness);

        optimus.run();
        optimus.fire();
        optimus.charge();
        optimus.transform();
        System.out.println();

        //Десептикон
        System.out.println("Имя: " + megatron.name);
        System.out.println("Команда: " + megatron.teamName);
        System.out.println("Цвет глаз: " + megatron.eyeColor);

        //По умолчанию десептикон является злым, если нужно изменить используем СЕТТЕР
        // megatron.setKindness(true);
        System.out.println("Добрый: " + megatron.kindness);

        megatron.run();
        megatron.fire();
        megatron.charge();
        megatron.transform();
        System.out.println();

        System.out.println("СПИСОК ТРАНСФОРМЕРОВ");
        java.util.ArrayList<String> names = new java.util.ArrayList<>();
        names.add(optimus.name);
        names.add(megatron.name);

        for (String name : names) {
            System.out.println(name);
        }
    }
}
