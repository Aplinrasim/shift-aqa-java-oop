public class main {
    public static void main(String[] args) {

        Autobot optimus = new Autobot("Оптимус Прайм", "Автоботы");

        Decepticon megatron = new Decepticon("Мегатрон", "Десептиконы");

        //Автобот
        System.out.println("=== АВТОБОТ ===");
        System.out.println("Имя: " + optimus.name);
        System.out.println("Команда: " + optimus.teamName);
        System.out.println("Цвет глаз: " + optimus.eyeColor);
        System.out.println("Добрый: " + optimus.kindness);
        System.out.println();

        optimus.run();
        optimus.fire();
        optimus.charge();
        optimus.transform();

        //Десептикон
        System.out.println("\n=== ДЕСЕПТИКОН ===");
        System.out.println("Имя: " + megatron.name);
        System.out.println("Команда: " + megatron.teamName);
        System.out.println("Цвет глаз: " + megatron.eyeColor);
        System.out.println("Добрый: " + megatron.kindness);
        System.out.println();

        megatron.run();
        megatron.fire();
        megatron.charge();
        megatron.transform();
    }
}
