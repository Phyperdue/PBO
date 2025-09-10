public class kalkulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan angka pertama : ");
        int a = input.nextInt();
        System.out.println("Masukkan angka kedua : ");
        int b = input.nextInt();
        System.out.println("Masukkan angka ketiga : ");
        int c = input.nextInt();
        System.out.println("pilih operasi: " + "\n" + "1. Penjumlahan" + "\n" + "2. Pengurangan" + "\n" + "3. Perkalian" + "\n" + "4. Pembagian");
        int pilihan = input.nextInt();
        switch (pilihan) {
            case 1:
                System.out.println("Hasil penjumlahan adalah " + (a + b + c));
                break;
            case 2:
                System.out.println("Hasil pengurangan adalah " + (a - b - c));
                break;
            case 3:
                System.out.println("Hasil perkalian adalah " + (a * b * c));
                break;
            case 4:
                System.out.println("Hasil pembagian adalah " + (a / b / c));
                break;
        }

    }

}
