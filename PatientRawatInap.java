public class PatientRawatInap extends Patient {
    private int lamaInap;
    private String kamar;

    public PatientRawatInap(int id, String name, String disease, int lamaInap, String kamar) {
        super(id, name, disease);
        this.lamaInap = Math.max(0, lamaInap);
        this.kamar = (kamar == null || kamar.isEmpty()) ? "-" : kamar;
    }

    @Override
    public void print() {
        System.out.println("PatientRawatInap - id: " + id + ", name: " + name);
        System.out.println("disease: " + disease + ", lamaInap: " + lamaInap + " hari, kamar: " + kamar);
    }
}