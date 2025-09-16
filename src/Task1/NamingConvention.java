package Task1;

public class NamingConvention {
    public static void main(String[] args) {
        // Buatlah variabel dengan nama yang mengikuti camelCase
        // untuk data mahasiswa berikut:
        // - nama lengkap mahasiswa
        // - nomor induk mahasiswa
        // - IPK semester lalu
        // - status aktif kuliah
        // - alamat rumah
        // - jumlah SKS yang diambil

                String namaLengkapMahasiswa = "Fajar Raja Nico Nainggolan";
                String nomorIndukMahasiswa = "2481023";
                double ipkSemesterLalu = 3.17;
                boolean statusAktifKuliah = true;
                String alamatRumah = "Cluster Permata Sakura Cimuning B/22";
                int jumlahSksYangDiambil = 22;

                // Tampilkan semua data
                System.out.println("=== DATA MAHASISWA ===");
                System.out.println("Nama Lengkap       : " + namaLengkapMahasiswa);
                System.out.println("NIM                : " + nomorIndukMahasiswa);
                System.out.println("IPK (semester lalu): " + ipkSemesterLalu);
                System.out.println("Status Kuliah      : " + statusAktifKuliah);
                System.out.println("Alamat Rumah       : " + alamatRumah);
                System.out.println("Jumlah SKS         : " + jumlahSksYangDiambil);
            }
        }

