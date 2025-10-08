package assignment;
public class Subscriber {
    private int id;
    private String name;

    public Subscriber(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Subscriber{id=" + id + ", name='" + name + "'}";
    }
}
