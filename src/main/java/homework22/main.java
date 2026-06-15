package homework22;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        Autobot optimus = new Autobot("Оптимус Прайм", "Автоботы");

        Decepticon megatron = new Decepticon("Мегатрон", "Десептиконы");

        //Автобот
        System.out.println("Имя: " + optimus.getName());
        System.out.println("Команда: " + optimus.getTeamName());
        System.out.println("Цвет глаз: " + optimus.getEyeColor());

        //По умолчанию автобот является добрым, если нужно изменить используем СЕТТЕР
        // optimus.setKindness(false);
        System.out.println("Добрый:" + optimus.isKindness());

        optimus.run();
        optimus.fire();
        optimus.charge();
        optimus.transform();
        System.out.println();

        //Десептикон
        System.out.println("Имя: " + megatron.getName());
        System.out.println("Команда: " + megatron.getTeamName());
        System.out.println("Цвет глаз: " + megatron.getEyeColor());

        //По умолчанию десептикон является злым, если нужно изменить используем СЕТТЕР
        // megatron.setKindness(true);
        System.out.println("Добрый: " + megatron.isKindness());

        megatron.run();
        megatron.fire();
        megatron.charge();
        megatron.transform();
        System.out.println();

        System.out.println("СПИСОК ТРАНСФОРМЕРОВ");
        List<Transformer> transformers = new ArrayList<>();
        transformers.add(optimus);
        transformers.add(megatron);

        for (Transformer t : transformers) {
            System.out.println(t.getName());
        }
    }
}
