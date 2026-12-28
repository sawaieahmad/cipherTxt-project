/** Four classical ciphers written from scratch. Case and spaces keep their places. */
public class Ciphers {
    private static boolean isLetter(char c) { return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'); }

    private static int[] nums(String text) {
        return text.chars().filter(c -> isLetter((char) c)).map(c -> Character.toUpperCase(c) - 'A').toArray();
    }

    private static String rebuild(String original, int[] n) {
        StringBuilder out = new StringBuilder();
        int i = 0;
        for (char c : original.toCharArray()) {
            if (isLetter(c)) {
                char ch = (char) ('A' + n[i++]);
                out.append(Character.isUpperCase(c) ? ch : Character.toLowerCase(ch));
            } else out.append(c);
        }
        return out.toString();
    }

    private static int[] key(String key) {
        if (!key.matches("[A-Za-z]+")) throw new IllegalArgumentException("Key must contain English letters only.");
        return nums(key);
    }

    // Layer 1: Vigenere  C = (P + K) mod 26
    public static String vigenere(String text, String keyword, boolean decrypt) {
        int[] n = nums(text), k = key(keyword);
        for (int i = 0; i < n.length; i++)
            n[i] = Math.floorMod(n[i] + (decrypt ? -1 : 1) * k[i % k.length], 26);
        return rebuild(text, n);
    }

    // Layer 2: Autokey  keystream = key + plaintext
    public static String autokey(String text, String keyword, boolean decrypt) {
        int[] in = nums(text), k = key(keyword), out = new int[in.length];
        for (int i = 0; i < in.length; i++) {
            int s = i < k.length ? k[i] : (decrypt ? out[i - k.length] : in[i - k.length]);
            out[i] = Math.floorMod(decrypt ? in[i] - s : in[i] + s, 26);
        }
        return rebuild(text, out);
    }

    // Layer 3: Hill 2x2
    public static int[][] inverse(int[][] m) {
        int det = Math.floorMod(m[0][0] * m[1][1] - m[0][1] * m[1][0], 26);
        for (int d = 1; d < 26; d++)
            if (det * d % 26 == 1)
                return new int[][] {
                    {Math.floorMod(m[1][1] * d, 26), Math.floorMod(-m[0][1] * d, 26)},
                    {Math.floorMod(-m[1][0] * d, 26), Math.floorMod(m[0][0] * d, 26)}};
        throw new IllegalArgumentException("Hill matrix is not invertible (det = " + det + " mod 26).");
    }

    public static String hill(String text, int[][] matrix, boolean decrypt) {
        int[][] inv = inverse(matrix);            // validates the key in both directions
        int[][] m = decrypt ? inv : matrix;
        int[] n = nums(text);
        for (int i = 0; i + 1 < n.length; i += 2) { // an odd last letter passes through
            int x = n[i], y = n[i + 1];
            n[i] = Math.floorMod(m[0][0] * x + m[0][1] * y, 26);
            n[i + 1] = Math.floorMod(m[1][0] * x + m[1][1] * y, 26);
        }
        return rebuild(text, n);
    }

    // Layer 4: Caesar  C = (P + shift) mod 26
    public static String caesar(String text, int shift, boolean decrypt) {
        int[] n = nums(text);
        for (int i = 0; i < n.length; i++) n[i] = Math.floorMod(n[i] + (decrypt ? -shift : shift), 26);
        return rebuild(text, n);
    }
}
