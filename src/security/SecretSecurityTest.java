
package security;

public class SecretSecurityTest {

    public static void main(String[] args) throws Exception {

        String secret = "Red sticker inside wallet";

        String salt1 = SecretSecurity.generateSalt();
        String salt2 = SecretSecurity.generateSalt();

        String hash1 = SecretSecurity.hashSecret(secret, salt1);
        String hash2 = SecretSecurity.hashSecret(secret, salt1);
        String hash3 = SecretSecurity.hashSecret(secret, salt2);

        System.out.println("Different salts: "
                + !salt1.equals(salt2));

        System.out.println("Same secret and salt give same hash: "
                + hash1.equals(hash2));

        System.out.println("Different salts give different hashes: "
                + !hash1.equals(hash3));
    }
}
