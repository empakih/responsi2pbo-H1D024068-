public abstract class KendaraanGalaksi {
    private String namaKendaraan;
    private int levelEnergi;
    private int kapasitasPenumpang;

    public KendaraanGalaksi(String namaKendaraan, int kapasitasPenumpang) {
        this.namaKendaraan = namaKendaraan;
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.levelEnergi = 100;  // default
    }
    public String getNamaKendaraan() {
        return namaKendaraan;
    }
    public int getLevelEnergi() {
        return levelEnergi;
    }
    public void setLevelEnergi(int newEnergy) {
        levelEnergi = newEnergy;
    }
    public int getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }
    public final void tampilStatus() {
        System.out.println(getNamaKendaraan() +
                " | Energi: " + getLevelEnergi() + "% | Kapasitas: " +
                getKapasitasPenumpang() + " orang");
    }
    abstract void aktifkanMesin();
    abstract void jelajah(int jarak);
    abstract void isiEnergi(int jumlah);
}
