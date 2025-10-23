public class PatientRawatJalan extends Patient {
    private String jadwalKontrol;
    private String urutanAntri;

    public PatientRawatJalan(int id, String name, String disease, String jadwalKontrol, String urutanAntri) {
        super(id, name, disease);
        this.jadwalKontrol = (jadwalKontrol == null || jadwalKontrol.isEmpty()) ? "-" : jadwalKontrol;
        this.urutanAntri = (urutanAntri == null || urutanAntri.isEmpty()) ? "-" : urutanAntri;
    }

    @Override
    public void print() {
        System.out.println("PatientRawatJalan - id: " + id + ", name: " + name);
        System.out.println("disease: " + disease + ", jadwal: " + jadwalKontrol + ", antri: " + urutanAntri);
    }
}