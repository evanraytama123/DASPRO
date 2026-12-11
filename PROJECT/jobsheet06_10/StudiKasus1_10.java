import java.util.Scanner;
public class StudiKasus1_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hargaPerCup = 18000;
        int jumlahCup;
        int uangBayar;
        int totalHarga;
        int diskon;
        int totalBayar;
        int kembalian;
        int kurang;

        System.out.print("Masukkan jumlah cup yang dibeli: ");
        jumlahCup = input.nextInt();

        totalHarga = hargaPerCup * jumlahCup;
        diskon = 0;

        if (totalHarga >= 100000) {
            diskon = (int) (totalHarga * 0.1);
        }
        totalBayar = totalHarga - diskon;

        System.out.print("Masukkan uang yang dibayarkan: Rp ");
        uangBayar = input.nextInt();

        if (uangBayar >= totalBayar) {
            kembalian = uangBayar - totalBayar;
            System.out.println("Total harga: Rp " + totalHarga);
            System.out.println("Diskon: Rp " + diskon);
            System.out.println("Total bayar: Rp " + totalBayar);
            System.out.println("Kembalian: Rp " + kembalian);
        } else {
            kurang = totalBayar - uangBayar;
            System.out.println("Total harga: Rp " + totalHarga);
            System.out.println("Diskon: Rp " + diskon);
            System.out.println("Total bayar: Rp " + totalBayar);
            System.out.println("Uang yang dibayarkan kurang sebesar: Rp " + kurang);
        }
        input.close();
    }
}