import java.util.Scanner;

public class Main1{

    public static String encrypt(String text, int shift){
        StringBuilder result = new StringBuilder();

        for(char character : text.toCharArray()){
            if(Character.isLetter(character)){
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                char shifted = (char) ((character - base + shift) % 26 + base);
                result.append(shifted);
            }
        }
        return result.toString();
    }
    public static void main(String[] Args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = scanner.nextLine();
        System.out.println("Enter the Shift value:");
        int shift = scanner.nextInt();
        String encryptedText = encrypt(text, shift);
        System.out.println("Encrypted Text: " + encryptedText);

        scanner.close();
    }
}