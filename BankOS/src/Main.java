import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        System.out.println("Selamat Datang di bank ku");

        BankAccount zakiAccount = new BankAccount( "Zaki", "192006", 2_000_000);
        Scanner scanner = new Scanner(System.in);
        DepositAccount budiAccount = new DepositAccount("Budi", "132906", 3_900_000);


System.out.println(budiAccount);
        int pilihan = 0;

            while(pilihan !=4) {
                System.out.println(" BANK ZAKI ");
                System.out.println("1. Setor Tunai");
                System.out.println("2. Tarik Tunai");
                System.out.println("3. Cek Saldo");
                System.out.println("4. Keluar");
                System.out.print("Pilih menu: ");

                pilihan = scanner.nextInt();
                int nominal;



                switch(pilihan){
                case 1 :
                    System.out.print("Nominal setor: Rp ");
                    nominal = scanner.nextInt();
                    budiAccount.setorTunai(nominal);
                    continue;
                case 2 :
                    System.out.print("Berapa yang mau ditarik? : Rp ");
                    nominal = scanner.nextInt();
                    budiAccount.tarikTunai(nominal);
                    continue;
                case 3 :
                    budiAccount.cekSaldo();
                    continue;
                case 4 :
                    break;
                }
            }

        }
    }