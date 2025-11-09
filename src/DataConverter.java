/**
 * Kelas DataConverter digunakan untuk melakukan konversi ukuran data digital
 * seperti Byte, Kilobyte (KB), Megabyte (MB), Gigabyte (GB), dan Terabyte (TB).
 * 
 * <p>
 * Kelas ini menyediakan metode untuk mengonversi antar satuan data
 * berdasarkan nilai input dalam byte.
 * </p>
 * 
 * Contoh penggunaan:
 * <pre>
 *     DataConverter converter = new DataConverter();
 *     double result = converter.bytesToMegabytes(1048576);
 *     System.out.println(result); // Output: 1.0
 * </pre>
 * 
 * @author Revi
 * @version 1.0
 */

public class DataConverter {

    /** Faktor konversi dari 1 Kilobyte (KB) ke Byte. */
    private static final double BYTE_PER_KB = 1024.0;

    /** Faktor konversi dari 1 Megabyte (MB) ke Byte. */
    private static final double BYTE_PER_MB = 1024.0 * 1024.0;

    /** Faktor konversi dari 1 Gigabyte (GB) ke Byte. */
    private static final double BYTE_PER_GB = 1024.0 * 1024.0 * 1024.0;

    /** Faktor konversi dari 1 Terabyte (TB) ke Byte. */
    private static final double BYTE_PER_TB = 1024.0 * 1024.0 * 1024.0 * 1024.0;

    /**
     * Mengonversi Byte ke Kilobyte (KB).
     *
     * @param bytes nilai dalam Byte
     * @return hasil konversi dalam Kilobyte
     */
    public double bytesToKilobytes(double bytes) {
        return bytes / BYTE_PER_KB;
    }

    /**
     * Mengonversi Byte ke Megabyte (MB).
     *
     * @param bytes nilai dalam Byte
     * @return hasil konversi dalam Megabyte
     */
    public double bytesToMegabytes(double bytes) {
        return bytes / BYTE_PER_MB;
    }

    /**
     * Mengonversi Byte ke Gigabyte (GB).
     *
     * @param bytes nilai dalam Byte
     * @return hasil konversi dalam Gigabyte
     */
    public double bytesToGigabytes(double bytes) {
        return bytes / BYTE_PER_GB;
    }

    /**
     * Mengonversi Byte ke Terabyte (TB).
     *
     * @param bytes nilai dalam Byte
     * @return hasil konversi dalam Terabyte
     */
    public double bytesToTerabytes(double bytes) {
        return bytes / BYTE_PER_TB;
    }

    /**
     * Metode utama untuk menjalankan program kalkulator konversi data digital.
     * <p>
     * Program ini akan menampilkan hasil konversi contoh data 5.000.000 byte.
     * </p>
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        DataConverter converter = new DataConverter();

        double dataInBytes = 5_000_000; // contoh nilai 5 juta byte

        System.out.println("=== Kalkulator Konversi Data Digital ===");
        System.out.println("Data Asli (Byte): " + dataInBytes);
        System.out.println("Dalam Kilobyte (KB): " + converter.bytesToKilobytes(dataInBytes));
        System.out.println("Dalam Megabyte (MB): " + converter.bytesToMegabytes(dataInBytes));
        System.out.println("Dalam Gigabyte (GB): " + converter.bytesToGigabytes(dataInBytes));
        System.out.println("Dalam Terabyte (TB): " + converter.bytesToTerabytes(dataInBytes));
    }
}
