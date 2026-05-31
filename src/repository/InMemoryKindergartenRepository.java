package repository;

import model.Child;
import model.Group;

import java.util.ArrayList;
import java.util.List;

public class InMemoryKindergartenRepository implements KindergartenRepository {
    private final List<Group> groups = new ArrayList<>();
    private int childIdCounter = 1;

    public InMemoryKindergartenRepository() {
        initTestData();
    }

    @Override
    public void add(Group group) {
        groups.add(group);
    }

    @Override
    public boolean remove(String groupNumber) {
        return groups.removeIf(g -> g.getNumber().equals(groupNumber));
    }

    @Override
    public Group findById(String groupNumber) {
        for (Group group : groups) {
            if (group.getNumber().equals(groupNumber)) {
                return group;
            }
        }
        return null;
    }

    @Override
    public List<Group> findAll() {
        return new ArrayList<>(groups);
    }

    @Override
    public boolean exists(String groupNumber) {
        return groups.stream().anyMatch(g -> g.getNumber().equals(groupNumber));
    }

    @Override
    public int nextChildId() {
        return childIdCounter++;
    }

    @Override
    public void addChild(String groupNumber, Child child) {
        Group group = findById(groupNumber);
        if (group != null) group.addChild(child);
    }

    @Override
    public boolean removeChild(String groupNumber, int childId) {
        Group group = findById(groupNumber);
        return group != null && group.removeChild(childId);
    }

    @Override
    public void updateChild(String groupNumber, Child child) {
        // объект уже изменён в памяти — ничего делать не нужно
    }

    @Override
    public void updateGroup(String originalNumber, Group group) {
        // объект уже изменён в памяти — ничего делать не нужно
    }

    private void initTestData() {
        Group group1 = new Group("Солнышко", "1");
        group1.addChild(new Child(nextChildId(), "Кузнецова Алиса Дмитриевна", "Ж", 3));
        group1.addChild(new Child(nextChildId(), "Соколов Артём Андреевич", "М", 2));
        group1.addChild(new Child(nextChildId(), "Васильева София Максимовна", "Ж", 3));
        groups.add(group1);

        Group group2 = new Group("Радуга", "2");
        group2.addChild(new Child(nextChildId(), "Морозов Матвей Александрович", "М", 4));
        group2.addChild(new Child(nextChildId(), "Новикова Екатерина Сергеевна", "Ж", 5));
        group2.addChild(new Child(nextChildId(), "Фёдоров Денис Игоревич", "М", 4));
        groups.add(group2);

        Group group3 = new Group("Звёздочка", "3");
        group3.addChild(new Child(nextChildId(), "Григорьева Анна Владимировна", "Ж", 6));
        group3.addChild(new Child(nextChildId(), "Михайлов Тимофей Романович", "М", 6));
        group3.addChild(new Child(nextChildId(), "Андреева Виктория Павловна", "Ж", 5));
        groups.add(group3);
    }
}
