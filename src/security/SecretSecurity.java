
package security;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SecretSecurity {

    private static final int ITERATIONS = 210000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    // Generate a random salt
    public static String generateSalt() {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    // Convert secret into a protected hash
    public static String hashSecret(String secret, String salt)
            throws Exception {

        byte[] saltBytes = Base64.getDecoder().decode(salt);

        PBEKeySpec spec = new PBEKeySpec(
                secret.toCharArray(),
                saltBytes,
                ITERATIONS,
                KEY_LENGTH
        );

        try {
            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    // Verify entered secret with stored hash
    public static boolean verifySecret(
            String enteredSecret,
            String storedHash,
            String storedSalt) throws Exception {

        String enteredHash = hashSecret(enteredSecret, storedSalt);

        byte[] enteredBytes =
                Base64.getDecoder().decode(enteredHash);

        byte[] storedBytes =
                Base64.getDecoder().decode(storedHash);

        return MessageDigest.isEqual(enteredBytes, storedBytes);
    }

    public static int getIterations() {
        return ITERATIONS;
    }
}
