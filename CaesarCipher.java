import java.util.Scanner;

public class CaesarCipher {

    public static String caesarCipher(String text, int shift, String direction) {
        StringBuilder result = new StringBuilder();

        // Adjust shift for decryption
        if (direction.equalsIgnoreCase("decrypt")) {
            shift *= -1;
        }

        for (char character : text.toCharArray()) {
            if (Character.isLetter(character)) {
                char base = Character.isLowerCase(character) ? 'a' : 'A';
                // Calculate the new character's position
                char newChar = (char) (base + (character - base + shift) % 26);
                result.append(newChar);
            } else {
                result.append(character);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Caesar Cipher Program!");

        while (true) {
            System.out.print("Do you want to 'encrypt' or 'decrypt'? (type 'exit' to quit): ");
            String choice = scanner.nextLine().toLowerCase();

            if (choice.equals("exit")) {
                break;
            } else if (!choice.equals("encrypt") && !choice.equals("decrypt")) {
                System.out.println("Invalid choice. Please type 'encrypt' or 'decrypt'.");
                continue;
            }

            System.out.print("Enter your message: ");
            String message = scanner.nextLine();

            System.out.print("Enter the shift value (a number): ");
            int shiftValue = 0;
            try {
                shiftValue = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid shift value. Please enter a number.");
                continue;
            }

            // Call the function and print the result
            String processedMessage = caesarCipher(message, shiftValue, choice);

            if (choice.equals("encrypt")) {
                System.out.println("Encrypted message: " + processedMessage);
            } else {
                System.out.println("Decrypted message: " + processedMessage);
            }
        }

        scanner.close();
        System.out.println("Thank you for using the program!");
    }
}