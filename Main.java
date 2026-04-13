import java.util.Scanner;

// Class Identitas
class Identitas {
    static void tampil() {
        System.out.println("\nNama : Anggito Satrio Wicaksono");
        System.out.println("NIM  : 25051204428");
        System.out.println("Kelas: 2025I\n");
    }
}

// Parent Class (Enkapsulasi)
class Handphone {
    protected String nama;
    protected String merk;
    protected int tahun;

    public Handphone(String nama, String merk, int tahun) {
        this.nama = nama;
        this.merk = merk;
        this.tahun = tahun;
    }

    public void attack() {
        System.out.println(nama + " memiliki performa standar.");
    }

    public void display() {
        System.out.println("Nama: " + nama + " | Merk: " + merk + " | Tahun: " + tahun);
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getMerk() {
        return merk;
    }

    public int getTahun() {
        return tahun;
    }

    // Setter
    public void setMerk(String merk) {
        this.merk = merk;
    }

    public void setTahun(int tahun) {
        this.tahun = tahun;
    }

    // Overloading
    public void display(boolean detail) {
        display();
        if (detail) {
            System.out.println("Status: " + (tahun > 2020 ? "Baru" : "Lama"));
        }
    }
}

// Subclass (Polimorfisme)
class GamingPhone extends Handphone {
    public GamingPhone(String nama, String merk, int tahun) {
        super(nama, merk, tahun);
    }

    @Override
    public void attack() {
        System.out.println(nama + " cocok untuk gaming berat!");
    }
}

class CameraPhone extends Handphone {
    public CameraPhone(String nama, String merk, int tahun) {
        super(nama, merk, tahun);
    }

    @Override
    public void attack() {
        System.out.println(nama + " unggul di kamera!");
    }
}

class BatteryPhone extends Handphone {
    public BatteryPhone(String nama, String merk, int tahun) {
        super(nama, merk, tahun);
    }

    @Override
    public void attack() {
        System.out.println(nama + " memiliki baterai tahan lama!");
    }
}

public class Main {

    // Bubble Sort berdasarkan tahun
    public static void sortHp(Handphone[] data, int jumlah) {
        for (int i = 0; i < jumlah - 1; i++) {
            for (int j = 0; j < jumlah - i - 1; j++) {
                if (data[j].getTahun() > data[j + 1].getTahun()) {
                    Handphone temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Sort berdasarkan nama
    public static void sortNama(Handphone[] data, int jumlah) {
        for (int i = 0; i < jumlah - 1; i++) {
            for (int j = 0; j < jumlah - i - 1; j++) {
                if (data[j].getNama().compareToIgnoreCase(data[j + 1].getNama()) > 0) {
                    Handphone temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Linear Search
    public static int cariNama(Handphone[] data, int jumlah, String key) {
        for (int i = 0; i < jumlah; i++) {
            if (data[i].getNama().equalsIgnoreCase(key)) {
                return i;
            }
        }
        return -1;
    }

    // Search berdasarkan tahun
    public static void cariHp(Handphone[] data, int jumlah, int tahun) {
        boolean ditemukan = false;

        for (int i = 0; i < jumlah; i++) {
            if (data[i].getTahun() == tahun) {
                data[i].display();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Handphone tidak ditemukan.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Identitas.tampil();

        Handphone[] data = new Handphone[100];
        int jumlah = 0;
        int pilih;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Handphone");
            System.out.println("2. Tampilkan");
            System.out.println("3. Cari Nama");
            System.out.println("4. Sort Nama");
            System.out.println("5. Sort Tahun");
            System.out.println("6. Cari Tahun");
            System.out.println("7. Cek Performa (Polimorfisme)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    System.out.println("1. Gaming Phone\n2. Camera Phone\n3. Battery Phone");
                    int tipe = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama: ");
                    String nama = input.nextLine();

                    System.out.print("Merk: ");
                    String merk = input.nextLine();

                    System.out.print("Tahun: ");
                    int tahun = input.nextInt();

                    if (tipe == 1)
                        data[jumlah++] = new GamingPhone(nama, merk, tahun);
                    else if (tipe == 2)
                        data[jumlah++] = new CameraPhone(nama, merk, tahun);
                    else if (tipe == 3)
                        data[jumlah++] = new BatteryPhone(nama, merk, tahun);
                    else
                        System.out.println("Pilihan tidak valid!");
                    break;

                case 2:
                    for (int i = 0; i < jumlah; i++) {
                        data[i].display();
                    }
                    break;

                case 3:
                    System.out.print("Cari nama: ");
                    String cari = input.nextLine();

                    int hasil = cariNama(data, jumlah, cari);

                    if (hasil != -1) {
                        data[hasil].display();
                    } else {
                        System.out.println("Tidak ditemukan!");
                    }
                    break;

                case 4:
                    sortNama(data, jumlah);
                    System.out.println("Berhasil diurutkan berdasarkan nama!");
                    break;

                case 5:
                    sortHp(data, jumlah);
                    System.out.println("Berhasil diurutkan berdasarkan tahun!");
                    break;

                case 6:
                    System.out.print("Masukkan tahun: ");
                    int h = input.nextInt();
                    cariHp(data, jumlah, h);
                    break;

                case 7:
                    for (int i = 0; i < jumlah; i++) {
                        data[i].attack();
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih!");
                    break;
            }

        } while (pilih != 0);

        input.close();
    }
}