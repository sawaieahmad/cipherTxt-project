import java.util.Scanner;

/** Run: java Main    |    Tests: java Main --test */
public class Main {
    static final int[][] HILL = {{3, 3}, {2, 5}};

    static void validate(String p) {
        if (!p.matches("[A-Za-z ]*")) throw new IllegalArgumentException("Only English letters and spaces are allowed.");
        if (p.replace(" ", "").length() < 10) throw new IllegalArgumentException("Phrase must contain at least 10 letters.");
    }

    static String encrypt(String p, int[][] hill) {
        validate(p);
        String t = Ciphers.vigenere(p, "CODE", false);  System.out.println("  Layer 1 (Vigenere) -> " + t);
        t = Ciphers.autokey(t, "LOCK", false);          System.out.println("  Layer 2 (Autokey)  -> " + t);
        t = Ciphers.hill(t, hill, false);               System.out.println("  Layer 3 (Hill)     -> " + t);
        t = Ciphers.caesar(t, 7, false);                System.out.println("  Layer 4 (Caesar)   -> " + t);
        return t;
    }

    static String decrypt(String c) {
        validate(c);
        String t = Ciphers.caesar(c, 7, true);          System.out.println("  Undo layer 4 -> " + t);
        t = Ciphers.hill(t, HILL, true);                System.out.println("  Undo layer 3 -> " + t);
        t = Ciphers.autokey(t, "LOCK", true);           System.out.println("  Undo layer 2 -> " + t);
        t = Ciphers.vigenere(t, "CODE", true);          System.out.println("  Undo layer 1 -> " + t);
        return t;
    }

    static void tests() {
        for (String p : new String[] {"FindSmartWay", "CryptographyLab", "my secret phrase here"}) {
            System.out.println("\nInput: " + p + "\nENCRYPTION");
            String c = encrypt(p, HILL);
            System.out.println("DECRYPTION");
            System.out.println(decrypt(c).equals(p) ? "PASS" : "FAIL");
        }
        System.out.println("\nERROR HANDLING");
        for (String p : new String[] {"Short", "Hello12345World"}) {
            try { encrypt(p, HILL); } catch (IllegalArgumentException e) { System.out.println("  " + p + ": " + e.getMessage()); }
        }
        try { Ciphers.inverse(new int[][] {{2, 4}, {6, 8}}); }
        catch (IllegalArgumentException e) { System.out.println("  Matrix [[2,4],[6,8]]: " + e.getMessage()); }
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) { tests(); return; }
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.print("\n1) Encrypt  2) Decrypt  3) Exit : ");
            String choice = in.nextLine().trim();
            if (choice.equals("3")) break;
            if (!choice.equals("1") && !choice.equals("2")) continue;
            System.out.print("Text: ");
            String text = in.nextLine();
            try {
                System.out.println("Result: " + (choice.equals("1") ? encrypt(text, HILL) : decrypt(text)));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
