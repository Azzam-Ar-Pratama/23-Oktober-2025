public class UML {
    public static void main(String[] args) {
        System.out.println("== Hospital ==");
        Hospital h = new Hospital(100, "RS Sehat Sentosa");
        h.print();

        System.out.println("\n== Staff & Patient ==");
        Hospital[] people = new Hospital[] {
            new DokterSpesialis(1, "Dr. Ahmad", "Spesialis Penyakit Dalam", "Kardiologi"),
            new DokterUmum(2, "Dr. Siti", "Dokter Umum", 8),
            new SusterPerawat(3, "Suster Rina", "Perawat", "Pagi"),
            new SusterICU(4, "Suster Lina", "ICU", "Ventilator"),
            new PatientRawatInap(5, "Budi", "Demam Tinggi", 3, "Kelas II"),
            new PatientRawatJalan(6, "Ani", "Flu", "2025-11-01", "Urut-12")
        };

        for (Hospital person : people) {
            person.print();
            System.out.println();
        }
    }
}