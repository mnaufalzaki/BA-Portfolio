public class BankAccount {

    protected String nama;
    protected String nomorRekening;
    protected long saldo;


public BankAccount (String nama, String nomorRekening, long saldo){

    this.nama = nama;
    this.nomorRekening = nomorRekening;
    this.saldo = saldo;
}


public void setorTunai (int nominal){

    if (nominal < 0){
        System.out.println("Nominal setor tidak valid");
    }

    else{
        System.out.println("Setor Tunai Berhasil");
        this.saldo = this.saldo + nominal;
        System.out.println("Saldo mu Menjadi : " + this.saldo);
    }
}

public void tarikTunai (int nominal){

    if (nominal > this.saldo ) {
        System.out.println("Saldo Tidak Mencukupi");
    }

    else {
        System.out.println("Tarik tunai berhasil");
        System.out.println("Kamu menarik Uang : " + nominal);
        this.saldo = this.saldo - nominal;
        System.out.println("Saldo kamu saat ini : " + this.saldo);

    }
}

public void cekSaldo(){
    System.out.println("Saldo kamu sekarang adalah : " + this.saldo);
}



}
