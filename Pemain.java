package Asosiasi;

class Pemain {
    private String idPemain;
    private String nama;

    public Pemain(String idPemain, String nama) {
        this.idPemain = idPemain;
        this.nama = nama;
    }

    public String getIdPemain() {
        return this.idPemain;
    }

    public String getNama() {
        return this.nama;
    }
}
