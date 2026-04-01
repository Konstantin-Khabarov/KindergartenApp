package repository;

import model.Child;
import model.Group;
import java.util.ArrayList;
import java.util.List;

public class KindergartenRepository {
    private List<Group> groups;

    public KindergartenRepository() {
        this.groups = new ArrayList<>();

        initTestData();
    }

    //Тестовые данные
    private void initTestData() {
        Group group1 = new Group("Солнышко", "1");
        group1.addChild(new Child("Кузнецова Алиса Дмитриевна", "Ж", 3));
        group1.addChild(new Child("Соколов Артём Андреевич", "М", 2));
        group1.addChild(new Child("Васильева София Максимовна", "Ж", 3));
        groups.add(group1);

        Group group2 = new Group("Радуга", "2");
        group2.addChild(new Child("Морозов Матвей Александрович", "М", 4));
        group2.addChild(new Child("Новикова Екатерина Сергеевна", "Ж", 5));
        group2.addChild(new Child("Фёдоров Денис Игоревич", "М", 4));
        groups.add(group2);

        Group group3 = new Group("Звёздочка", "3");
        group3.addChild(new Child("Григорьева Анна Владимировна", "Ж", 6));
        group3.addChild(new Child("Михайлов Тимофей Романович", "М", 6));
        group3.addChild(new Child("Андреева Виктория Павловна", "Ж", 5));
        groups.add(group3);
    }

    public void addGroup(Group group) {
        groups.add(group);
    }

    public boolean removeGroup(String groupNumber) {
        return groups.removeIf(group -> group.getNumber().equals(groupNumber));
    }

    public Group findGroup(String groupNumber) {
        for (Group group : groups) {
            if (group.getNumber().equals(groupNumber)) {
                return group;
            }
        }
        return null;
    }

    public List<Group> getAllGroups() {
        return new ArrayList<>(groups);
    }

    public boolean isGroupExists(String groupNumber) {
        return groups.stream().anyMatch(g -> g.getNumber().equals(groupNumber));
    }
}