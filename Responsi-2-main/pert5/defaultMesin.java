class defaultMesin {
    String namaMesin;
    int tenagaHp;
    // Constructor
    defaultMesin(String namaMesin, int tenagaHp) {
        this.namaMesin = namaMesin;
        this.tenagaHp = tenagaHp;
    }
    void tampilInfo() {
        System.out.println("Mesin : " + namaMesin + " | Tenaga : " + tenagaHp + " HP");
    }
    double nilaiPerforma() {
        return tenagaHp * 1.0;
    }
    String kategoriMesin() {
        return "Mesin Umum";
    }
}
