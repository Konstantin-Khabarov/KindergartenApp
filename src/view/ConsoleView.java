package view;

import controller.KindergartenController;
import java.util.Scanner;

public class ConsoleView {
    private final KindergartenController controller;
    private final Scanner scanner;

    public ConsoleView(KindergartenController controller) {
        this.controller = controller;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addGroup();
                    break;
                case "2":
                    removeGroup();
                    break;
                case "3":
                    updateGroup();
                    break;
                case "4":
                    addChild();
                    break;
                case "5":
                    removeChild();
                    break;
                case "6":
                    updateChild();
                    break;
                case "7":
                    showAllGroups();
                    break;
                case "8":
                    showSpecificGroup();
                    break;
                case "0":
                    System.out.println("До свидания!");
                    return;
                default:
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
        System.out.print("Введите название группы: ");
        String name = scanner.nextLine();
        System.out.print("Введите номер группы: ");
        String number = scanner.nextLine();
        System.out.println(controller.addGroup(name, number));
    }

    private void removeGroup() {
        System.out.print("Введите номер группы для удаления: ");
        String number = scanner.nextLine();
        System.out.println(controller.removeGroup(number));
    }

    private void updateGroup() {
        System.out.print("Введите номер группы для редактирования: ");
        String number = scanner.nextLine();
        System.out.print("Введите новое название (оставьте пустым, если не хотите менять): ");
        String newName = scanner.nextLine();
        System.out.print("Введите новый номер (оставьте пустым, если не хотите менять): ");
        String newNumber = scanner.nextLine();

        if (newName.isEmpty()) newName = null;
        if (newNumber.isEmpty()) newNumber = null;

        System.out.println(controller.updateGroup(number, newName, newNumber));
    }

    private void addChild() {
        System.out.print("Введите номер группы: ");
        String groupNumber = scanner.nextLine();
        System.out.print("Введите ФИО ребенка: ");
        String fullName = scanner.nextLine();
        System.out.print("Введите пол (М/Ж): ");
        String gender = scanner.nextLine();
        System.out.print("Введите возраст: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.println(controller.addChild(groupNumber, fullName, gender, age));
    }

    private void removeChild() {
        System.out.print("Введите номер группы: ");
        String groupNumber = scanner.nextLine();
        System.out.println(controller.showGroup(groupNumber));
        System.out.print("Введите ID ребенка: ");
        int childId = Integer.parseInt(scanner.nextLine());
        System.out.println(controller.removeChild(groupNumber, childId));
    }

    private void updateChild() {
        System.out.print("Введите номер группы: ");
        String groupNumber = scanner.nextLine();
        System.out.println(controller.showGroup(groupNumber));
        System.out.print("Введите ID ребенка (число): ");
        int childId = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите новое ФИО (оставьте пустым, если не хотите менять): ");
        String newName = scanner.nextLine();
        System.out.print("Введите новый пол (оставьте пустым, если не хотите менять): ");
        String newGender = scanner.nextLine();
        System.out.print("Введите новый возраст (оставьте пустым, если не хотите менять): ");
        String ageStr = scanner.nextLine();

        if (newName.isEmpty()) newName = null;
        if (newGender.isEmpty()) newGender = null;
        Integer newAge = ageStr.isEmpty() ? null : Integer.parseInt(ageStr);

        System.out.println(controller.updateChild(groupNumber, childId, newName, newGender, newAge));
    }

    private void showAllGroups() {
        System.out.println("\n" + controller.showAllGroups());
    }

    private void showSpecificGroup() {
        System.out.print("Введите номер группы: ");
        String number = scanner.nextLine();
        System.out.println("\n" + controller.showGroup(number));
    }
}