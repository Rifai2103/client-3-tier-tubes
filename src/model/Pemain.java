package model;

public class Pemain {
    private int id_pemain;
    private String nama_pemain;
    private String posisi;
    private int nomor_punggung;
    private int usia;
    private String status;

    public int getIdPemain() {
        return id_pemain;
    }

    public void setIdPemain(int id_pemain) {
        this.id_pemain = id_pemain;
    }

    public String getNamaPemain() {
        return nama_pemain;
    }

    public void setNamaPemain(String nama_pemain) {
        this.nama_pemain = nama_pemain;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        this.posisi = posisi;
    }

    public int getNomorPunggung() {
        return nomor_punggung;
    }

    public void setNomorPunggung(int nomor_punggung) {
        this.nomor_punggung = nomor_punggung;
    }

    public int getUsia() {
        return usia;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
