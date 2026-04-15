import java.util.Locale;
import java.util.Scanner;

public class AverageHeight {
    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        var scanner = new Scanner(System.in);
        int numberOfHeights;
        float sumOfHeights = 0f;
        
        System.out.print("Quantas alturas deseja calcular: ");
        numberOfHeights = scanner.nextInt();

        float[] heights = new float[numberOfHeights];
        
        for (byte index=0; index < numberOfHeights; index++) {
            System.out.printf("Informe a %dº altura: ", index+1);
            heights[index] = scanner.nextFloat();
            sumOfHeights += heights[index];
        }

        System.out.printf("\nAltura média = %.2fcm", sumOfHeights/numberOfHeights);

        scanner.close();
    }
}
