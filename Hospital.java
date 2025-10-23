public class Hospital {
    protected int id;
    protected String name;

    public Hospital(int id, String name) {
        this.id = id;
        this.name = name == null ? "-" : name;
    }

    public void print() {
        System.out.println("Hospital ID: " + id + ", Name: " + name);
    }
}