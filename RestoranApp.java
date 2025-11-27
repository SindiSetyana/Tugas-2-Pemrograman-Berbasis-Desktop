import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class RestoranApp {
    private static List<Menu> daftarMenu = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static List<Menu> itemPesanan = new ArrayList<>();
    private static List<Integer> jumlahPesanan = new ArrayList<>();

    private static void inisialisasiMenu() {
        daftarMenu.add(new Menu("Mie Goreng", 25000, "Makanan"));
        daftarMenu.add(new Menu("Ayam Goreng Katsu", 35000, "Makanan"));
        daftarMenu.add(new Menu("Gado-Gado", 30000, "Makanan"));
        daftarMenu.add(new Menu("Mie Ayam Bakso", 50000, "Makanan"));

        daftarMenu.add(new Menu("Jus Buah", 10000, "Minuman"));
        daftarMenu.add(new Menu("Es Doger", 9000, "Minuman"));
        daftarMenu.add(new Menu("Kopi Gula Aren", 15000, "Minuman"));
        daftarMenu.add(new Menu("Es Buah", 20000, "Minuman"));

    }

    public static void main(String[] args) {
        inisialisasiMenu();
        tampilkanMenuUtama();
    }

    public static void tampilkanMenuUtama() {
        String input;
        boolean keluar = false;

        do {
            System.out.println("\n=========================================");
            System.out.println("  ^^SELAMAT DATANG DI RESTO SAYA^^  ");
            System.out.println("=========================================");
            System.out.println("1. Pesan Makanan dan Minuman (Pelanggan)");
            System.out.println("2. Manajemen Menu Restoran (Owner)");
            System.out.println("3. Keluar Aplikasi Restoran");
            System.out.print("Pilih Opsi ( 1 - 3) :");
            input = scanner.nextLine();

            switch (input) {
                case "1":
                    prosesPemesanan();
                    break;
                case "2":
                    tampilkanManajemenMenu();
                    break;
                case "3":
                    System.out.println("Terima Kasih dan Sampai Jumpa!!");
                    keluar = true;
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid!! Silahlan Coba Lagi!.");
            }

        } while (keluar);
    }

    private static void tampilkanDaftarMenu() {
        System.err.println("\n===============================");
        System.err.println("  ^^ DAFTAR MENU RESTORAN ^^  ");
        System.err.println("===============================");

        System.err.println("==> MAKANAN <== ");
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            if (m.getKategori().equals("Makanan")) {
                System.out.printf("%d.%-20s(Rp %,.0f)\n", (i + 1), m.getNama(), m.getHarga());

            }
        }

        System.err.println("==> Minuman <== ");
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            if (m.getKategori().equals("Minuman")) {
                System.out.printf("%d.%-20s(Rp %,.0f)\n", (i + 1), m.getNama(), m.getHarga());

            }
        }
        System.out.println("=============================");

    }

    private static void prosesPemesanan(){
        itemPesanan.clear();
        jumlahPesanan.clear();
        String inputMenu;

    tampilkanDaftarMenu();
    System.out.println("\n ---->> SILAHKAN PESAN MAKANAN DAN MINUMAN <<----");
    System.out.println("Masukkan Nomor Menu, atau Ketik 'selesai' untuk Mengakhiri Pesanan!!.");

    while(true)

    {
            System.out.print("Masukkan Nomor Menu : ");
            inputMenu=scanner.nextLine().toLowerCase();

            if(inputMenu.equals("selesai")) {
                break;
            }
            try {
                int nomor = Integer.parseInt(inputMenu);
                if(nomor>=1&&nomor<=daftarMenu.size()) {
                    Menu menuDipilih=daftarMenu.get(nomor-1);
                    int jumlah=0;

                    do{
                        System.out.printf("Masukkan Jumlah %s :",menuDipilih.getNama());
                        try{
                            jumlah = scanner.nextInt();
                            if(jumlah<=0){
                                System.out.println("Jumlah Harus Lebih dari 0.");
                            }
                        }
                        catch(InputMismatchException e) {
                            System.out.println("Input Tidak Valdi. Harap Masukkan Angka!!");
                            scanner.nextLine();
                        }
                    }
                    while (jumlah<=0);
                    scanner.nextLine();
                    itemPesanan.add(menuDipilih);
                    jumlahPesanan.add(jumlah);

                    System.out.printf("%d item %s Ditambahkan Ke Pesanan.\n ", jumlah,menuDipilih.getNama());


                } else {
                    System.out.println("Nomor Menu Tidak Valid. Silahkan Coba Lagi!!");
                }
            } catch (NumberFormatException e) {
                if (!inputMenu.equals("selesai")) {
                    System.out.println("Input Tidak Valid. Silahkan Masukkan Nomor Menu atau 'selesai'.");
                    
                }
            }

            
        }if(!itemPesanan.isEmpty()){
        hitungDanCetakStruk();

    }else
    {
        System.out.println("Belum Ada Pesanan. Kembali Ke Menu Utama");
    }
}

    private static void hitungDanCetakStruk(){

    double subTotal = 0;
    double totalMinuman = 0;
    int jumlahMinuman = 0;
    int diskonMinuman = 0;

    System.out.println("\n=====================================");
    System.out.println("  ^^ STRUK PESANAN ^^  ");
    System.out.println("=====================================");
    System.out.printf("%-4s %-20s %-5s %-10s %-15s\n","No","Nama Menu","Jml","Harga/Item","Total Harga");
    System.out.println("---------------------------------------");

    for(int i = 0;i<itemPesanan.size();i++)
    {
        Menu menu=itemPesanan.get(i);
        int jumlah=jumlahPesanan.get(i);
        double totalPerItem=menu.getHarga()*jumlah;
        
        subTotal+=totalPerItem;

        if(menu.getKategori().equals("Minuman")) {
            totalMinuman+=totalPerItem;
            jumlahMinuman+=jumlah;
        }
        System.out.printf("%-4d %-20s %-5d Rp %-10.0f Rp %,.0f\n", (i+1),menu.getNama(),jumlah, menu.getHarga(),totalPerItem);

    }System.out.println("-------------------------------------------");

    double biayaPelayanan = 20000;
    double pajak = 0.10 * subTotal;
    double totalSebelumDiskon = subTotal + pajak + biayaPelayanan;
    double totalAkhir = totalSebelumDiskon;
    double diskonPersen=0;

    if(subTotal>50000&&jumlahMinuman>0)
    {
        Menu termurah = null;
        for (int i = 0; i < itemPesanan.size(); i++) {
            Menu menu = itemPesanan.get(i);
            if (menu.getKategori().equals("Minuman")) {
                if (termurah == null || menu.getHarga() < termurah.getHarga()) {
                    termurah = menu;
                }
            }
        }
        if (termurah != null) {
            diskonMinuman = 1;
            totalAkhir -= termurah.getHarga();
            System.out.printf("***PENJUALAN KHUSUS (Beli 1 Gratis 1 Minuman Termurah : %s)*** : -Rp%,.0f\n",
                    termurah.getNama(), termurah.getHarga());
        }
    }if(subTotal>100000)
    {
        diskonPersen = 0.10 * totalAkhir;
        totalAkhir -= diskonPersen;
        System.out.printf("**DISKON 10%%(Karena Subtotal > Rp. 100.000)** : -Rp%,.0f\n", diskonPersen);
    }

    System.out.println("---------------------------------------");
    System.out.printf("%-60s Rp %,.0f\n","Subtotal Pesanan:",subTotal);
    System.out.printf("%-60s Rp %,.0f\n","Biaya Pelayanan (Rp. 20.000):",biayaPelayanan);
    System.out.printf("%-60s Rp %,.0f\n","Pajak (10%):",pajak);
    System.out.println("---------------------------------------");

    if(diskonPersen>0||diskonMinuman>0)
    {
        System.out.printf("%-60s Rp %,.0f\n", "Total Setelah Diskon/Penawaran:", totalAkhir);
    }else
    {
        System.out.printf("%-60s Rp %,.0f\n", "TOTAL AKHIR:", totalAkhir);
    }System.out.println("===================================\n");

}


private static void tampilkanManajemenMenu(){
    String input;
    boolean kembali=false;

    do{
       System.out.println("\n=========================================");
            System.out.println("  ^^MANAJEMEN MENU RESTORAN^^  ");
            System.out.println("=========================================");
            tampilkanDaftarMenu();
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali Ke Menu Utama");
            System.out.print("Pilih Opsi ( 1 - 4) :");
            input=scanner.nextLine();

            switch (input){
                case "1":
                    tambahMenu();
                    break;
                case "2":
                    ubahHargaMenu();
                    break;
                case "3":
                    hapusMenu();
                    break;
                case "4":
                    tampilkanMenuUtama();
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid!! Silahlan Coba Lagi!.");        
            }
    } while (!kembali);      
    
}

    private static void tambahMenu() {
        String nama, kategori;
        double harga = 0;
        int jumlahTambah = 0;
        boolean inputJumlahValid = false;

        do {
            System.out.print("\nBerapa Menu yang Ingin Ditambahkan?");
            try {
                jumlahTambah = scanner.nextInt();
                if (jumlahTambah > 0) {
                    inputJumlahValid = true;
                } else {
                    System.out.println("Jumlah Harus Lebih DAri 0.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Tidak Valid. Harap Masukkan Angka!");
            }
            scanner.nextLine();
        } while (!inputJumlahValid);

        for (int i = 0; i < jumlahTambah; i++) {
            System.out.printf("\n ---INPUT MENU KE-%d ---\n", (i + 1));
            System.out.print("Nama Menu : ");
            nama = scanner.nextLine();

            while (true) {
                System.out.print("Kategori (Makanan/Minuman) : ");
                kategori = scanner.nextLine();
                if (kategori.equalsIgnoreCase("Makanan") || kategori.equalsIgnoreCase("Minuman")) {
                    break;
                } else {
                    System.out.println("Kategori Tidak Valid Harus 'Makanan' atau 'Minuman");
                }
            }
            boolean hargaValid = false;
            while (!hargaValid) {
                System.out.print("Harga Menu (contoh:15000) : ");
                try {
                    harga = scanner.nextDouble();
                    if (harga > 0) {
                        hargaValid = true;
                    } else {
                        System.out.println("Harga Harus Lebih Dari 0");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Input Harga Tidak Valid Harap Masukkan Angka");
                }
                scanner.nextLine();
            }
            daftarMenu.add(new Menu(nama, harga, kategori));
            System.out.printf("Menu '%s' Berhasil Ditambahkan.\n", nama);
        }
    }

    private static void ubahHargaMenu() {
        tampilkanDaftarMenu();
        int nomorMenu = -1;

        while (nomorMenu < 1 || nomorMenu > daftarMenu.size()) {
            System.out.print("Masukkan Nomor Menu yang Ingin Diubah Harganya (atau 0 untuk Batal):");
            try {
                nomorMenu = scanner.nextInt();
                if (nomorMenu == 0) {
                    scanner.nextLine();
                    return;
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Tidak Valid Harap Masukkan Angka");
            }
            scanner.nextLine();
        }

        Menu menuDipilih = daftarMenu.get(nomorMenu - 1);
        double hargaBaru = 0;
        boolean hargaValid = false;

        while (!hargaValid) {
            System.out.printf("Harga Baru Untuk %s (Saat ini : Rp %,.0f):", menuDipilih.getNama(),
                    menuDipilih.getHarga());
            try {
                hargaBaru = scanner.nextDouble();
                if (hargaBaru > 0) {
                    hargaValid = true;
                } else {
                    System.out.println("Harga Harus Lebih Dari 0");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input Harga Tidak Valid Harap Masukkan Angka");
            }
            scanner.nextLine();
        }

        System.out.printf("Konfirmasi: Ubah Harga '%s' menjadi Rp %,.0f? (YA/Tidak):", menuDipilih.getNama(),
                hargaBaru);
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            menuDipilih.setHarga(hargaBaru);
            System.out.printf("Harga '%s' Berhasil DiUbah Menjadi Rp%,.0f.\n", menuDipilih.getNama(), hargaBaru);

        } else {
            System.out.println("Pembatalan Perubahan Harga Tidak Ada Perubahan Data");
        }
    }

private static void hapusMenu(){
    tampilkanDaftarMenu();
    int nomorMenu=-1;

    while (nomorMenu<1||nomorMenu>daftarMenu.size()) {
        System.out.print("Masukkan Nomor Menu yang Ingin DiHapus(atau 0 untuk Batal):");
        try{
            nomorMenu=scanner.nextInt();
            if(nomorMenu==0){
                scanner.nextLine();
                return;
            }
        }catch(InputMismatchException e) {
            System.out.println("Input Tidak Valid Harap Masukkan Angka");
        }
        scanner.nextLine();
    }

    Menu menuDipilih=daftarMenu.get(nomorMenu-1);
    

System.out.printf("Konfirmasi: Hapus Menu '%s' Dari Daftar Rp %,.0f? (YA/Tidak):",menuDipilih.getNama());
 String konfirmasi=scanner.nextLine();
 
 if(konfirmasi.equalsIgnoreCase("Ya")){
    daftarMenu.remove(nomorMenu-1);
    System.out.printf("Menu'%s'Berhasil Di Hapus\n",menuDipilih.getNama());

 } else {
    System.out.println("Pembatalan Penghapusan Menu Tidak Ada Perubahan Data");
 }
}
}

