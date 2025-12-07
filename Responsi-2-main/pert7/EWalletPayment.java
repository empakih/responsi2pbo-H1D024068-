public class EWalletPayment implements PaymentMethod {
    private String penyediaLayanan;
    private double saldo;
    private double nominalPembayaran;

    public EWalletPayment(String penyedia, double saldo, double nominal) {
        this.penyediaLayanan = penyedia;
        this.saldo = saldo;
        this.nominalPembayaran = nominal;
    }
    @Override
    public String processPayment() {
        double totalBayar = nominalPembayaran + getTransactionFee();
        if (saldo >= totalBayar) {
            saldo -= totalBayar;
            return "Pembayaran berhasil!";
        } else {
            return "Pembayaran gagal! Saldo tidak cukup.";
        }
    }
    @Override
    public String getPaymentDetails() {
        return "Pembayaran dilakukan melalui " + penyediaLayanan;
    }
    @Override
    public double getTransactionFee() {
        return 2000; // Fee tetap
    }
    @Override
    public double getBalance() {
        return saldo;
    }
}
