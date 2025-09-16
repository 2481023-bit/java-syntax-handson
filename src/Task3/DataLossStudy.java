package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // - Konversi mata uang (rupiah ke dollar dengan presisi)
        // - Pengukuran jarak GPS
        // - Perhitungan waktu dengan milidetik

        // Kasus 3: Konversi mata uang (Rupiah ke dollar)
        System.out.println("\n3. Konversi Mata Uang:");
        double rupiah = 15000.75;
        float dollar = (float) (rupiah / 15000); // kurs=Rp 15,000 per USD
        System.out.println("Rupiah: " + rupiah);
        System.out.println("Dollar (float): " + dollar);
        System.out.println("Catatan: Precision loss bisa terjadi karena float kurang presisi dibanding double.");

        // Kasus 4: Pengukuran Jarak GPS
        System.out.println("\n4. Pengukuran Jarak GPS:");
        double jarakGPS = 12345.678912345; // meter
        float jarakGPSFloat = (float) jarakGPS;
        System.out.println("Jarak GPS (double): " + jarakGPS);
        System.out.println("Jarak GPS (float): " + jarakGPSFloat);
        System.out.println("Catatan: Precision loss saat double di-cast ke float.");

        // Kasus 5: Perhitungan Waktu dengan Milidetik
        System.out.println("\n5. Perhitungan Waktu (milidetik):");
        long waktuMs = 1_000_000_000_000L; // 1 triliun milidetik (31 Tahun)
        int waktuInt = (int) waktuMs; // overflow
        System.out.println("Waktu asli (long): " + waktuMs);
        System.out.println("Waktu setelah casting ke int: " + waktuInt);
        System.out.println("Penjelasan: Overflow terjadi karena int tidak cukup besar menampung nilai tersebut.");
    }
}