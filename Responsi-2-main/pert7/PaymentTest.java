public class PaymentTest {
    public static void main(String[] args) {
        System.out.println("=== PROGRAM SISTEM PEMBAYARAN (E-WALLET) ===");
        EWalletPayment pembayaran = new EWalletPayment("OVO", 150000, 50000);
        System.out.println("Saldo awal: " + pembayaran.getBalance());
        System.out.println("Memproses pembayaran sebesar " + 50000 + "...");
        String hasil = pembayaran.processPayment();
        System.out.println("\n" + hasil);
        System.out.println("Sisa saldo: " + pembayaran.getBalance());
        System.out.println("Detail Transaksi: " + pembayaran.getPaymentDetails());
    }
}
