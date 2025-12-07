class mesinTraktorListrik extends mesinTraktor {
    double kapasitasBaterai;

    mesinTraktorListrik(String namaMesin, int tenagaHp, double kapasitasTarik, double kapasitasBaterai) {
        super(namaMesin, tenagaHp, kapasitasTarik);
        this.kapasitasBaterai = kapasitasBaterai;
    }
    @Override
    void tampilInfo() {
        System.out.println("Mesin Traktor Listrik " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Baterai: " + kapasitasBaterai + " kWh | Tenaga: " + tenagaHp + " HP");
    }
    @Override
    double nilaiPerforma() {
        return (tenagaHp * 1.1) + (kapasitasBaterai * 5);
    }
    @Override
    String kategoriMesin() {
        return "Mesin Traktor Listrik";
    }
    @Override
    void suaraMesin() {
        System.out.println("Bzzzzz! Mesin traktor listrik aktif!");
    }
}
