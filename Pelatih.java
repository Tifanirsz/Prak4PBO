package Asosiasi;

class Pelatih {
    private String idPelatih;
    private String nama;
    private String[] idPemainLatihan;

    public Pelatih(String idPelatih, String nama) {
        this.idPelatih = idPelatih;
        this.nama = nama;
    }

    public void setIdPemainLatihan(String[] idPemainLatihan) {
        this.idPemainLatihan = idPemainLatihan;
    }

    // menampilkan ID pemain yang dilatih
    public void getIdPemainLatihan() {
        int n = this.idPemainLatihan.length;
        int i = 0;
        while (i < n) {
            System.out.println("Pemain ke-" + (i + 1) + ": " + this.idPemainLatihan[i]);
            i++;
        }
    }

    public String getNama() {
        return this.nama;
    }

    public String getIdPelatih() {
        return this.idPelatih;
    }
}
