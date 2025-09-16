package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // TODO: Eksperimen dengan kasus-kasus berikut:
        long largeLong = 3_000_000_000L; // 3 miliar, lebih besar dari batas int (2,147,483,647)
        int longToInt = (int) largeLong;

        System.out.println("\nLong to Int (overflow):");
        System.out.println("long: " + largeLong + " -> int: " + longToInt);
        System.out.println("Analisis: terjadi overflow karena nilai long lebih besar dari batas int.");

        float floatValue = 123.987f;
        int floatToInt = (int) floatValue;

        System.out.println("\nFloat to Int (truncation):");
        System.out.println("float: " + floatValue + " -> int: " + floatToInt);
        System.out.println("Analisis: data loss terjadi karena bagian desimal dihapus (truncated).");

        double doubleLarge = 123456789.123456789;
        float doubleToFloat = (float) doubleLarge;

        System.out.println("\nDouble to Float (precision loss):");
        System.out.println("double: " + doubleLarge + " -> float: " + doubleToFloat);
        System.out.println("Analisis: data loss terjadi karena float memiliki presisi lebih rendah dibanding double.");

    }
}