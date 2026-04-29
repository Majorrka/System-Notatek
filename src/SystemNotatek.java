import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Base64;
import java.util.Scanner;

public class SystemNotatek {
    private static final String ALGORITHM = "AES";
    private static final String KEY = "bardzotajnehaslo";
    private static final List<String> notatki = new ArrayList<>();

    public static String hashPassword(String pass) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] encodedHash = digest.digest(KEY.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encodedHash);
    }

    public static String encrypt(String data) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(KEY.getBytes(), ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        byte[] encryptedBytes = cipher.doFinal(data.getBytes());
        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String encryptedData) throws Exception {
        SecretKeySpec secretKey = new SecretKeySpec(KEY.getBytes(), ALGORITHM);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);
        byte[] decryptedBytes = cipher.doFinal(decodedBytes);
        return new String(decryptedBytes);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Podaj nick do rejestracji: ");
            String nick = sc.nextLine();
            System.out.print("Podaj haslo do rejestracji: ");
            String pass = sc.nextLine();
            String hash = hashPassword(pass);
            System.out.println("Login: " + nick + ", haslo: " + hash);

            System.out.println();
            System.out.print("Wprowadź nowa notatke: ");
            String nowa = sc.nextLine();
            String encrypted = encrypt(nowa);
            notatki.add(encrypted);
            System.out.println("Notatka zaszyfrowana i zapisana!!");


            System.out.println();
            System.out.print("Podaj slowo do wyszukania: ");
            String szukana = sc.nextLine();

            System.out.println("Wyniki wyszukiwania:");
            for (String zaszyfrowana : notatki) {
                String decrypted = decrypt(zaszyfrowana);
                if (decrypted.contains(szukana)) {
                    System.out.println("* Znaleziono notatke: " + decrypted);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}