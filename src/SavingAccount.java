public class SavingAccount extends BankAccount {

    private double bungaBulanan;
    private double saldoBunga;

    SavingAccount(String nama, String nomorRekening, long saldo){
    super(nama, nomorRekening, saldo);
    this.bungaBulanan = 0.02;
    }

    public void hitungBunga(){
        saldoBunga = saldo * this.bungaBulanan;
        System.out.println("Bunga Bulanan mu adalah " + saldoBunga);
    }
}
