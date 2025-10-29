package Asosiasi;

public class App {
    public static void main(String[] args) throws Exception {
        Pelatih agus = new Pelatih("P001", "Agus Santoso");
        Pelatih budi = new Pelatih("P002", "Budi Hartono");

        Pemain rino = new Pemain("PM01", "Rino");
        Pemain rafi = new Pemain("PM02", "Rafi");
        Pemain dika = new Pemain("PM03", "Dika");
        Pemain adit = new Pemain("PM04", "Adit");

        String[] timAgus = { dika.getIdPemain(), adit.getIdPemain() };
        String[] timBudi = { rino.getIdPemain(), rafi.getIdPemain() };

        agus.setIdPemainLatihan(timAgus);
        budi.setIdPemainLatihan(timBudi);

        System.out.println("Pelatih " + agus.getNama() + " dengan ID " + agus.getIdPelatih());
        agus.getIdPemainLatihan();

        System.out.println("Pelatih " + budi.getNama() + " dengan ID " + budi.getIdPelatih());
        budi.getIdPemainLatihan();
    }
}
