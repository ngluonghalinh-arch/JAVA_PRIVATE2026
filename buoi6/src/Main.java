import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class Main {
    public static void main(String[] args) {
        String input = "3";

        try {
            int quantity = Integer.parseInt(input);
            validateQuantity(quantity);
            System.out.println("Số lượng: " + quantity);
        } catch (NumberFormatException e) {
            System.out.println("Số lượng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Kết thúc lượt nhập.");
        }
    }

    static void validateQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
        }
    }
    static String loadText(Path path) throws IOException {
        return Files.readString(path);
    }
}