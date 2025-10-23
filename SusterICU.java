public class SusterICU extends Nurse {
    private String keahlianICU;

    public SusterICU(int id, String name, String job, String keahlianICU) {
        super(id, name, job);
        this.keahlianICU = (keahlianICU == null || keahlianICU.isEmpty()) ? "-" : keahlianICU;
    }

    @Override
    public void print() {
        System.out.println("SusterICU  - id: " + id + ", name: " + name);
        System.out.println("job: " + job + ", keahlianICU: " + keahlianICU);
    }
}