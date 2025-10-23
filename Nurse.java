public class Nurse extends Hospital {
    protected String job;

    public Nurse(int id, String name, String job) {
        super(id, name);
        this.job = (job == null || job.isEmpty()) ? "-" : job;
    }

    @Override
    public void print() {
        System.out.println("Nurse - id: " + id + ", name: " + name);
        System.out.println("job: " + job);
    }
}