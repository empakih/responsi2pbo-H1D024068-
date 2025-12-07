public class PesawatTempur extends KendaraanGalaksi {
    private int jumlahRudal;

    public PesawatTempur(String nama, int kapasitas, int jumlahRudal) {
        super(nama, kapasitas);
        this.jumlahRudal = jumlahRudal;
    }
    @Override
    void aktifkanMesin() {
        if (getLevelEnergi() < 20) {
            System.out.println("Energi terlalu rendah! Mesin tidak dapat diaktifkan.");
        } else {
            System.out.println("Mesin pesawat tempur diaktifkan.");
        }
    }
    @Override
    void jelajah(int jarak) {
        int konsumsi = jarak * 3; // 3% per km
        if (getLevelEnergi() < konsumsi) {
            System.out.println("Energi tidak mencukupi untuk menjelajah sejauh " + jarak + " km.");
        } else {
            setLevelEnergi(getLevelEnergi() - konsumsi);
            System.out.println("Pesawat tempur menjelajah sejauh " + jarak + " km.");
        }
    }
    @Override
    void isiEnergi(int jumlah) {
        int newEnergy = getLevelEnergi() + jumlah;
        if (newEnergy > 100) newEnergy = 100;
        setLevelEnergi(newEnergy);
        System.out.println("Pengisian energi... Energi sekarang: " + getLevelEnergi() + "%");
    }
    void tembakRudal(int jumlah) {
        if (jumlahRudal >= jumlah) {
            jumlahRudal -= jumlah;
            System.out.println("Menembakkan " + jumlah + " rudal!");
        } else {
            System.out.println("Gagal! Rudal tidak mencukupi.");
        }
    }
}
