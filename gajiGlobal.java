import java.util.Scanner;

public class gajiGlobal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namapekerja;
        int bilanganharibekerjasebulan;
        int kadarpembayarangaji = 160; 
        int jumlahgaji;

        System.out.println("Masukkan Nama:");
        namapekerja = input.nextLine();

        
        System.out.println("Masukkan Bilangan hari Bekerja:");
        bilanganharibekerjasebulan = input.nextInt();

        
        while (bilanganharibekerjasebulan > 31 || bilanganharibekerjasebulan < 0) {
            System.out.println("Bilangan hari tidak boleh melebihi 31 hari");
            System.out.println("Masukkan Bilangan hari Bekerja:");
            bilanganharibekerjasebulan = input.nextInt();
        }

        
        jumlahgaji = bilanganharibekerjasebulan * kadarpembayarangaji;

       
        System.out.println("Rumusan gaji bulanan bagi " + namapekerja);
        System.out.println("Jumlah hari bekerja " + bilanganharibekerjasebulan);
        System.out.println("GAJI SEBULAN ADALAH " + jumlahgaji);
    }
}