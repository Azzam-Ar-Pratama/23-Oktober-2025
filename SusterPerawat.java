public class SusterPerawat extends Nurse {
    private String shift;

    public SusterPerawat(int id, String name, String job, String shift) {
        super(id, name, job);
        this.shift = (shift == null || shift.isEmpty()) ? "-" : shift;
    }

    @Override
    public void print() {
        System.out.println("SusterPerawat - id: " + id + ", name: " + name);
        System.out.println(" job: " + job + ", shift: " + shift);
    }
}