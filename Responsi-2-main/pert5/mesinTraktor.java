class mesinTraktor extends defaultMesin {
    double kapasitasTarik;
    mesinTraktor(String namaMesin, int tenagaHp, double kapasitasTarik) {
        super(namaMesin, tenagaHp);
        this.kapasitasTarik = kapasitasTarik;
    }
    @Override
    void tampilInfo() {
        System.out.println("Mesin Traktor " + namaMesin + " | Tarik: " + kapasitasTarik + " ton | Tenaga: " + tenagaHp + " HP");
    }
    @Override
    double nilaiPerforma() {
        return (tenagaHp * 0.9) + (kapasitasTarik * 10);
    }
    @Override
    String kategoriMesin() {
        return "Mesin Traktor";
    }
    void suaraMesin() {
        System.out.println("GGGRRRR! Hidup Mesinnn!");
    }
}
