package recovery;
import java.security.*;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public class VerificationService {
 private static final int ITERATIONS=210000, KEY_BITS=256, SALT_BYTES=16;
 public static final class Hash { private final byte[] salt,hash; Hash(byte[] s,byte[] h){salt=s;hash=h;} public byte[] getSalt(){return salt.clone();} public byte[] getHash(){return hash.clone();} }
 public Hash hashSecret(char[] secret) throws GeneralSecurityException {if(secret==null||secret.length<4)throw new IllegalArgumentException("Verification detail must contain at least 4 characters.");byte[] salt=new byte[SALT_BYTES];new SecureRandom().nextBytes(salt);return new Hash(salt,derive(secret,salt));}
 public boolean verify(char[] secret,byte[] salt,byte[] expected) throws GeneralSecurityException {if(secret==null||salt==null||expected==null)return false;byte[] actual=derive(secret,salt);try{return MessageDigest.isEqual(actual,expected);}finally{Arrays.fill(actual,(byte)0);}}
 private byte[] derive(char[] secret,byte[] salt) throws GeneralSecurityException {PBEKeySpec spec=new PBEKeySpec(secret,salt,ITERATIONS,KEY_BITS);try{return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();}finally{spec.clearPassword();}}
}
