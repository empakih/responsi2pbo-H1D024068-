class mesinMotor extends defaultMesin {
    String tipeMotor;
    // Constructor
    mesinMotor(String namaMesin, int tenagaHp, String tipeMotor) {
        super(namaMesin, tenagaHp);
        this.tipeMotor = tipeMotor;
    }
    @Override
    void tampilInfo() {
        System.out.println("Mesin Motor " + namaMesin + " | Tipe: " + tipeMotor + " | Tenaga: " + tenagaHp + " HP");
    }
    @Override
    double nilaiPerforma() {
        return tenagaHp * 1.2;
    }
    @Override
    String kategoriMesin() {
        return "Mesin Motor";
    }
    void suaraMesin() {
        System.out.println("Brummm! Mesin motor menyala!");
    }
}
