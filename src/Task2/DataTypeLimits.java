package Task2;

public class DataTypeLimits {
    public static void main(String[] args) {
        // Eksplorasi batas nilai untuk setiap tipe data
        System.out.println("=== BATAS NILAI TIPE DATA ===");

        // Byte
        byte minByte = Byte.MIN_VALUE;
        byte maxByte = Byte.MAX_VALUE;
        System.out.println("Byte - Min: " + minByte + ", Max: " + maxByte);

        byte result = (byte)(maxByte + 1);
        System.out.println("Overflow byte: " + maxByte + " + 1 = " + result);

        short minShort = Short.MIN_VALUE;
        short maxShort = Short.MAX_VALUE;
        System.out.println("Short - Min: " + minShort + ",Max: " + maxShort);

        int minInt = Integer.MIN_VALUE;
        int maxInt = Integer.MAX_VALUE;
        System.out.println("Int    - Min: " + minInt + ", Max: " + maxInt);

        long minLong = Long.MIN_VALUE;
        long maxLong = Long.MAX_VALUE;
        System.out.println("Long   - Min: " + minLong + ", Max: " + maxLong);

        float minFloat = -Float.MAX_VALUE;
        float maxFloat = Float.MAX_VALUE;
        System.out.println("Float  - Min: " + minFloat + ", Max: " + maxFloat);

        double minDouble = -Double.MAX_VALUE;
        double maxDouble = Double.MAX_VALUE;
        System.out.println("Double - Min: " + minDouble + ", Max: " + maxDouble);

        int overflowInt = maxInt + 1;
        System.out.println("Overflow int: " + maxInt + " + 1 = " + overflowInt);

        long overflowLong = maxLong + 1;
        System.out.println("Overflow long: " + maxLong + " + 1 = " + overflowLong);
    }
}
