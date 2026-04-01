package model;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private String name;
    private String number;
    private List<Child> children;

    public Group(String name, String number) {
        this.name = name;
        this.number = number;
        this.children = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public List<Child> getChildren() {
        return children;
    }

    public void addChild(Child child) {
        children.add(child);
    }

    public boolean removeChild(int childId) {
        return children.removeIf(child -> child.getId() == childId);
    }

    public Child findChild(int childId) {
        for (Child child : children) {
            if (child.getId() == childId) {
                return child;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Группа: %s (№%s)\n", name, number));
        if (children.isEmpty()) {
            sb.append("  Детей нет\n");
        } else {
            sb.append("Дети:\n");
            for (Child child : children) {
                sb.append(child.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}