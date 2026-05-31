package repository;

import model.Child;
import model.Group;

public interface KindergartenRepository extends Repository<Group, String> {
    int nextChildId();

    void addChild(String groupNumber, Child child);
    boolean removeChild(String groupNumber, int childId);
    void updateChild(String groupNumber, Child child);
    void updateGroup(String originalNumber, Group group);
}
