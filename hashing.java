// javac hashing.java
// java hashing (arg0: password)

import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class hashing {
    private static final int ITERATIONS = 210_000;
    private static final int KEY_LENGTH = 256;

    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.out.println("Usage: java hashing password");
            return;
        }

        String rawPassword = args[0];
        String storedValue = hashPassword(rawPassword);
        System.out.println("Stored Hash: " + storedValue);

        boolean isMatch = verify(rawPassword, storedValue);
        System.out.println("Password matches: " + isMatch);
    }

    public static String hashPassword(String password) throws Exception {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        String hashedPassword = hash(password, salt);
        return Base64.getEncoder().encodeToString(salt) + "$" + hashedPassword;
    }

    public static String hash(String password, byte[] salt) throws Exception {
        KeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        return Base64.getEncoder().encodeToString(factory.generateSecret(spec).getEncoded());
    }

    public static boolean verify(String password, String storedValue) throws Exception {
        String[] parts = storedValue.split("\\$", 2);
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        String expectedHash = parts[1];
        String actualHash = hash(password, salt);

        if (actualHash.length() != expectedHash.length()) {
            return false;
        }

        int difference = 0;
        for (int i = 0; i < actualHash.length(); i++) {
            difference |= actualHash.charAt(i) ^ expectedHash.charAt(i);
        }
        return difference == 0;
    }
}
