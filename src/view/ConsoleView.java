package view;

import controller.KindergartenController;
import view.command.Command;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleView {
    private final KindergartenController controller;
    private final Scanner scanner;
    private final Map<String, Command> commands = new HashMap<>();

    public ConsoleView(KindergartenController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
        initCommands();
    }

    private void initCommands() {
        commands.put("1", this::addGroup);
        commands.put("2", this::removeGroup);
        commands.put("3", this::updateGroup);
        commands.put("4", this::addChild);
        commands.put("5", this::removeChild);
        commands.put("6", this::updateChild);
        commands.put("7", this::showAllGroups);
        commands.put("8", this::showSpecificGroup);
    }

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            if ("0".equals(choice)) {
                System.out.println("До свидания!");
                return;
            }
            Command command = commands.get(choice);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Детский сад ===");
        System.out.println("1. Добавить группу");
        System.out.println("2. Удалить группу");
        System.out.println("3. Редактировать группу");
        System.out.println("4. Добавить ребенка");
        System.out.println("5. Удалить ребенка");
        System.out.println("6. Редактировать данные ребенка");
        System.out.println("7. Показать все группы");
        System.out.println("8. Показать информацию о группе");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private void addGroup() {
        String name   = readString("Введите название группы: ");
        String number = readString("Введите номер группы: ");
        System.out.println(controller.addGroup(name, number));
    }

    private void removeGroup() {
        String number = readString("Введите номер группы для удаления: ");
        System.out.println(controller.removeGroup(number));
    }

    private void updateGroup() {
        String number = readString("Введите номер группы для редактирования: ");
        System.out.print("Введите новое название (оставьте пустым, если не хотите менять): ");
        String newName = scanner.nextLine();
        System.out.print("Введите новый номер (оставьте пустым, если не хотите менять): ");
        String newNumber = scanner.nextLine();
        if (newName.isEmpty()) newName = null;
        if (newNumber.isEmpty()) newNumber = null;
        System.out.println(controller.updateGroup(number, newName, newNumber));
    }

    private void addChild() {
        String groupNumber = readString("Введите номер группы: ");
        String fullName    = readString("Введите ФИО ребенка: ");
        String gender      = readString("Введите пол (М/Ж): ");
        int age            = readInt("Введите возраст: ");
        System.out.println(controller.addChild(groupNumber, fullName, gender, age));
    }

    private void removeChild() {
        String groupNumber = readString("Введите номер группы: ");
        System.out.println(controller.showGroup(groupNumber));
        int childId = readInt("Введите ID ребенка: ");
        System.out.println(controller.removeChild(groupNumber, childId));
    }

    private void updateChild() {
        String groupNumber = readString("Введите номер группы: ");
        System.out.println(controller.showGroup(groupNumber));
        int childId = readInt("Введите ID ребенка: ");
        System.out.print("Введите новое ФИО (оставьте пустым, если не хотите менять): ");
        String newName = scanner.nextLine();
        System.out.print("Введите новый пол (оставьте пустым, если не хотите менять): ");
        String newGender = scanner.nextLine();
        System.out.print("Введите новый возраст (оставьте пустым, если не хотите менять): ");
        String ageStr = scanner.nextLine().trim();
        if (newName.isEmpty()) newName = null;
        if (newGender.isEmpty()) newGender = null;
        Integer newAge = ageStr.isEmpty() ? null : Integer.parseInt(ageStr);
        System.out.println(controller.updateChild(groupNumber, childId, newName, newGender, newAge));
    }

    private void showAllGroups() {
        System.out.println("\n" + controller.showAllGroups());
    }

    private void showSpecificGroup() {
        String number = readString("Введите номер группы: ");
        System.out.println("\n" + controller.showGroup(number));
    }

    private String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Поле не может быть пустым.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }
}
