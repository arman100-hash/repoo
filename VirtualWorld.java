import java.util.Scanner;

/**
 * Простая текстовая виртуальная вселенная.
 * Запуск: javac VirtualWorld.java && java VirtualWorld
 */
public class VirtualWorld {
    private static final String[][] WORLD = {
        {"Лес", "Тихий лес. Между деревьями виднеется тропа."},
        {"Деревня", "Небольшая деревня с уютной площадью."},
        {"Горы", "Высоко в горах облака плывут совсем рядом."},
        {"Озеро", "На берегу спокойного озера можно отдохнуть."}
    };

    private static int place = 0;

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Добро пожаловать в виртуальный мир!");
            System.out.println("Команды: осмотреться, север, юг, восток, запад, выход");
            lookAround();

            while (true) {
                System.out.print("> ");
                String command = input.nextLine().trim().toLowerCase();

                switch (command) {
                    case "осмотреться":
                        lookAround();
                        break;
                    case "север":
                    case "восток":
                        move(1);
                        break;
                    case "юг":
                    case "запад":
                        move(-1);
                        break;
                    case "выход":
                        System.out.println("До встречи в виртуальном мире!");
                        return;
                    default:
                        System.out.println("Неизвестная команда. Попробуй: осмотреться, север, юг, восток, запад или выход.");
                }
            }
        }
    }

    private static void lookAround() {
        System.out.println("\nТы находишься: " + WORLD[place][0] + ".");
        System.out.println(WORLD[place][1]);
    }

    private static void move(int direction) {
        place = (place + direction + WORLD.length) % WORLD.length;
        lookAround();
    }
}
