package service;

import model.Child;
import model.Group;
import repository.KindergartenRepository;

import java.util.List;

public class KindergartenService {
    private final KindergartenRepository repository;
    private final ValidationService validator;

    public KindergartenService(KindergartenRepository repository, ValidationService validator) {
        this.repository = repository;
        this.validator = validator;
    }

    public boolean addGroup(String name, String number) {
        if (!validator.isValidGroupName(name) || !validator.isValidGroupNumber(number)) {
            return false;
        }
        if (repository.exists(number)) {
            return false;
        }
        repository.add(new Group(name, number));
        return true;
    }

    public boolean removeGroup(String groupNumber) {
        if (!validator.isValidGroupNumber(groupNumber)) {
            return false;
        }
        return repository.remove(groupNumber);
    }

    public boolean updateGroup(String groupNumber, String newName, String newNumber) {
        Group group = repository.findById(groupNumber);
        if (group == null) {
            return false;
        }
        if (validator.isValidGroupName(newName)) {
            group.setName(newName);
        }
        if (validator.isValidGroupNumber(newNumber) &&
                (newNumber.equals(groupNumber) || !repository.exists(newNumber))) {
            group.setNumber(newNumber);
        }
        repository.updateGroup(groupNumber, group);
        return true;
    }

    public boolean addChildToGroup(String groupNumber, String fullName, String gender, int age) {
        if (!repository.exists(groupNumber)) {
            return false;
        }
        if (!validator.isValidName(fullName) ||
                !validator.isValidGender(gender) ||
                !validator.isValidAge(age)) {
            return false;
        }
        Child child = new Child(repository.nextChildId(), fullName, gender, age);
        repository.addChild(groupNumber, child);
        return true;
    }

    public boolean removeChildFromGroup(String groupNumber, int childId) {
        if (!repository.exists(groupNumber)) {
            return false;
        }
        return repository.removeChild(groupNumber, childId);
    }

    public boolean updateChild(String groupNumber, int childId,
                               String newName, String newGender, Integer newAge) {
        Group group = repository.findById(groupNumber);
        if (group == null) {
            return false;
        }
        Child child = group.findChild(childId);
        if (child == null) {
            return false;
        }
        if (newName != null && validator.isValidName(newName)) {
            child.setFullName(newName);
        }
        if (newGender != null && validator.isValidGender(newGender)) {
            child.setGender(newGender);
        }
        if (newAge != null && validator.isValidAge(newAge)) {
            child.setAge(newAge);
        }
        repository.updateChild(groupNumber, child);
        return true;
    }

    public String getAllGroupsInfo() {
        List<Group> groups = repository.findAll();
        if (groups.isEmpty()) {
            return "Нет созданных групп";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("=== Список групп ===\n");
        for (Group group : groups) {
            sb.append(group.toString()).append("\n");
        }
        return sb.toString();
    }

    public String getGroupInfo(String groupNumber) {
        Group group = repository.findById(groupNumber);
        if (group == null) {
            return "Группа не найдена";
        }
        return group.toString();
    }

    public Group findGroup(String groupNumber) {
        return repository.findById(groupNumber);
    }

    public List<Group> getAllGroups() {
        return repository.findAll();
    }
}
