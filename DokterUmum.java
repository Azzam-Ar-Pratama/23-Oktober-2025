public class DokterUmum extends Doctor {
    private int experience;

    public DokterUmum(int id, String name, String job, int experience) {
        super(id, name, job);
        this.experience = Math.max(0, experience);
    }

    @Override
    public void print() {
        System.out.println("DokterUmum - id: " + id + ", name: " + name);
        System.out.println("job: " + job + ", experience: " + experience + " years");
    }
}