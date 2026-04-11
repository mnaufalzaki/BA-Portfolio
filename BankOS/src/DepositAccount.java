public class DepositAccount extends BankAccount {

    private long minimumSaldo;


    //constructor
    DepositAccount(String nama, String nomorRekening, long saldo){
        super(nama, nomorRekening, saldo);
        this.minimumSaldo = 500_000;
    }



    @Override
    public void tarikTunai(long nominal) {
        if ((saldo - nominal) < minimumSaldo){
            System.out.println("Maaf Saldo Anda harus mengendap 500.000");
            return;
        }
        super.tarikTunai(nominal);
    }
}
