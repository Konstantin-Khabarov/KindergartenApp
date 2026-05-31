package controller;

import model.Group;
import service.KindergartenService;

import java.util.List;

public class KindergartenController {
    private final KindergartenService service;

    public KindergartenController(KindergartenService service) {
        this.service = service;
    }

    public String addGroup(String name, String number) {
        if (service.addGroup(name, number)) {
            return "✓ Группа успешно добавлена";
        }
        return "✗ Ошибка: группа с таким номером уже существует или неверные данные";
    }

    public String removeGroup(String number) {
        if (service.removeGroup(number)) {
            return "✓ Группа успешно удалена";
        }
        return "✗ Ошибка: группа не найдена";
    }

    public String updateGroup(String number, String newName, String newNumber) {
        if (service.updateGroup(number, newName, newNumber)) {
            return "✓ Группа успешно обновлена";
        }
        return "✗ Ошибка: группа не найдена";
    }

    public String addChild(String groupNumber, String fullName, String gender, int age) {
        if (service.addChildToGroup(groupNumber, fullName, gender, age)) {
            return "✓ Ребенок успешно добавлен";
        }
        return "✗ Ошибка: группа не найдена или неверные данные";
    }

    public String removeChild(String groupNumber, int childId) {
        if (service.removeChildFromGroup(groupNumber, childId)) {
            return "✓ Ребенок успешно удален";
        }
        return "✗ Ошибка: ребенок или группа не найдены";
    }

    public String updateChild(String groupNumber, int childId,
                              String newName, String newGender, Integer newAge) {
        if (service.updateChild(groupNumber, childId, newName, newGender, newAge)) {
            return "✓ Данные ребенка успешно обновлены";
        }
        return "✗ Ошибка: ребенок или группа не найдены";
    }

    public String showAllGroups() {
        return service.getAllGroupsInfo();
    }

    public String showGroup(String groupNumber) {
        return service.getGroupInfo(groupNumber);
    }

    public List<Group> getGroups() {
        return service.getAllGroups();
    }

    public Group getGroup(String number) {
        return service.findGroup(number);
    }
}