import java.util.ArrayList;
import java.util.Scanner;

public class Practicum_3 {
    public static void main(String[] args) {
        ArrayList<String> animals_1 = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        animals_1.add("Крокодил");
        while (true) {
            System.out.println("1 - Показать список животных");
            System.out.println("2 - Добавить животное в список");
            System.out.println("3 - Удалить животное из списка");
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");

            int number = in.nextInt();
            in.nextLine();

            switch (number) {
                case 1:
                    System.out.println("Животные в зоопарке:");
                    for (String animal : animals_1) {
                        System.out.println(animal);
                    }
                    break;
                case 2:
                    System.out.print("Какое животное вы хотите добавить? ");
                    String name = in.nextLine();
                    animals_1.add(name);
                    System.out.println("Животное \"" + name + "\" добавлено.");
                    break;
                case 3:
                    System.out.print("Какое животное вы хотите удалить? ");
                    String nameToRemove = in.nextLine();
                    int index = animals_1.indexOf(nameToRemove);

                    if (index != -1) {
                        animals_1.remove(index);
                        System.out.println("Животное \"" + nameToRemove + "\" удалено.");
                    } else {
                        System.out.println("Животное \"" + nameToRemove + "\" не найдено.");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Вы выбрали неверную цифру. Попробуйте снова.");
            }
        }
    }
}