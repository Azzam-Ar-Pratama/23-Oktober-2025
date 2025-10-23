public class Patient extends Hospital {
    protected String disease;

    public Patient(int id, String name, String disease) {
        super(id, name);
        this.disease = (disease == null || disease.isEmpty()) ? "-" : disease;
    }

    @Override
    public void print() {
        System.out.println("Patient   - id: " + id + ", name: " + name);
        System.out.println("disease: " + disease);
    }
}