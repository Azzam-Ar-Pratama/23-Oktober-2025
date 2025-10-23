public class DokterSpesialis extends Doctor {
    private String specialisation;

    public DokterSpesialis(int id, String name, String job, String specialisation) {
        super(id, name, job);
        this.specialisation = (specialisation == null || specialisation.isEmpty()) ? "-" : specialisation;
    }

    @Override
    public void print() {
        System.out.println("DokterSpesialis - id: " + id + ", name: " + name);
        System.out.println("job: " + job + ", specialisation: " + specialisation);
    }
}