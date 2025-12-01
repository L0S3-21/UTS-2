import java.util.Scanner;

public class UTS2 {
    static Scanner input = new Scanner(System.in);
    static String[] namaKaryawan = {
            "AGUS", "AGUNG", "SULISTIAWAN", "SITI", "SITRI",
            "MAIMUNAH", "DIMAS", "BUDI", "SARI", "KAKANG"
    };

    public static void main(String[] args) {
        login();
    }

    public static void login() {
        String username = "admin";
        String password = "123456";

        boolean loginBerhasil = false;
        System.out.println();
        System.out.println("====== SISTEM LOGIN ======");

        while (!loginBerhasil) {

            System.out.print("Masukkan Username: ");
            String inputUsername = input.nextLine().toLowerCase();
            System.out.print("Masukkan Password: ");
            String inputPassword = input.nextLine();

            if (inputUsername.equals(username) && inputPassword.equals(password)) {
                Menu();
                loginBerhasil = true;
            } else {
                System.out.println("Nama atau Password salah! Coba lagi.\n");
            }
        }
        input.nextLine();
    }

    public static void Menu() {
        System.out.println();
        System.out.println("Menu : ");
        System.out.println("1. Karyawan ");
        System.out.println("2. Gaji ");
        System.out.println("3. Penilaian Pekerja ");
        System.out.println("4. Logout ");

        System.out.print("Pilih angka menu : ");
        int menu = input.nextInt();
        input.nextLine();

        switch (menu) {
            case 1:
                karyawan();
                break;
            case 2:
                gaji();
                break;
            case 3:
                penilaianPekerja();
                break;
            case 4:
                login();
                break;
            default:
                break;
        }
    }

    public static void karyawan() {
        System.out.println();
        System.out.println("Pilih Menu Karyawan : ");
        System.out.println("1. Cari Nama Karyawan");
        System.out.println("2. List Karyawan");
        System.out.print("Pilih : ");
        int pilihan = input.nextInt();
        input.nextLine();

        switch (pilihan) {
            case 1:
                System.out.println();
                System.out.print("Masukkan Nama Karyawan : ");
                String nama = input.nextLine();
                boolean ditemukan = false;

                for (String i : namaKaryawan) {
                    if (i.equalsIgnoreCase(nama)) {
                        System.out.println("Nama ditemukan: " + i);
                        ditemukan = true;
                        break;
                    }
                }

                if (!ditemukan) {
                    System.out.println("Nama tidak ditemukan.");
                }
                break;

            case 2:
                listNama();
                break;

            default:
                System.out.println("Pilihan tidak valid.");
                break;
        }
    }

    public static void listNama() {
        System.out.println("=========== List Karyawan ===========");
        for (int i = 0; i < namaKaryawan.length; i++) {
            System.out.println((i + 1) + ". " + namaKaryawan[i]);
        }
    }

    public static void gaji() {
        int gajiPokok = 4500000;
        int[] bonus = new int[namaKaryawan.length];
        int[] lembur = new int[namaKaryawan.length];
        int[] totalGaji = new int[namaKaryawan.length];

        System.out.println("===== Input Gaji Karyawan =====");

        for (int i = 0; i < namaKaryawan.length; i++) {

            System.out.println("\nKaryawan : " + namaKaryawan[i]);

            System.out.print("Masukkan Nominal Bonus     : ");
            bonus[i] = input.nextInt();

            System.out.print("Masukkan Total Hari Lembur : ");
            lembur[i] = input.nextInt();

            totalGaji[i] = gajiPokok + bonus[i] + (lembur[i] * 50000);
        }

        System.out.println("============= List Gaji Karyawan =============");
        System.out.println("Nama\t\t\tGaji Pokok\t\tBonus\t\tTotal Gaji");

        for (int i = 0; i < namaKaryawan.length; i++) {
            System.out.println(namaKaryawan[i] + "\t\t" + gajiPokok + "\t\t" + bonus[i] + "\t\t" + totalGaji[i]);
        }
    }

    public static void penilaianPekerja() {
        int[] hariMasuk = new int[namaKaryawan.length];
        char[] nilai = new char[namaKaryawan.length];

        System.out.println("\n===== Penilaian Kehadiran Karyawan =====");

        for (int i = 0; i < namaKaryawan.length; i++) {

            System.out.print("Masukkan jumlah hari masuk " + namaKaryawan[i] + ": ");
            hariMasuk[i] = input.nextInt();

            if (hariMasuk[i] >= 20) {
                nilai[i] = 'A';
            } else if (hariMasuk[i] >= 15) {
                nilai[i] = 'B';
            } else if (hariMasuk[i] >= 10) {
                nilai[i] = 'C';
            } else if (hariMasuk[i] >= 5) {
                nilai[i] = 'D';
            } else {
                nilai[i] = 'E';
            }
        }

        System.out.println("\n=========== HASIL PENILAIAN ===========");
        System.out.println("Nama\t\tHari Masuk\tNilai");

        for (int i = 0; i < namaKaryawan.length; i++) {
            System.out.println(namaKaryawan[i] + "\t\t" + hariMasuk[i] + "\t\t" + nilai[i]);
        }
    }
}
