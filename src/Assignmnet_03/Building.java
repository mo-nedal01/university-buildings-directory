package Assignmnet_03;

public class Building {

    private int id;
    private String name;
    private String type;

    public Building(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return ("ID: " + id + ", Name: " + name + ", Type: " + type);
    }
}
