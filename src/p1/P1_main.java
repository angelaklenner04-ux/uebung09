package p1;

import java.util.Arrays;
import java.util.Random;

public class P1_main {

    public static void main(String[] args) {

        System.out.println(Arrays.toString(randomArray(5)));
        System.out.println(Arrays.toString(randomArray2(5)));
        System.out.println(Arrays.toString(randomArray3()));
        System.out.println(Arrays.toString(randomArray4(5)));
    }

    // erzeugt ein int-Array der Länge x mit zufälligen int-Werten
    public static int[] randomArray(int x) {
        Random random = new Random();
        int[] result = new int[x];

        for (int i = 0; i < x; i++) {
            result[i] = random.nextInt();
        }

        return result;
    }

    // erzeugt ein int-Array der Länge x mit Werten von 0 (inkl.) bis x (exkl.)
    public static int[] randomArray2(int x) {
        Random random = new Random();
        int[] result = new int[x];

        for (int i = 0; i < x; i++) {
            result[i] = random.nextInt(x);
        }

        return result;
    }

    // erzeugt ein int-Array mit 6 Zellen und Werten von 55 (inkl.) bis 75 (inkl.)
    public static int[] randomArray3() {
        Random random = new Random();
        int[] result = new int[6];

        for (int i = 0; i < 6; i++) {
            result[i] = random.nextInt(55, 76); // 76, damit 75 inklusiv ist
        }

        return result;
    }

    // erzeugt ein int-Array der Länge n+1,
    // letzte Zelle enthält den abgerundeten Mittelwert
    public static int[] randomArray4(int n) {
        Random random = new Random();
        int[] result = new int[n + 1];

        int sum = 0;

        for (int i = 0; i < n; i++) {
            result[i] = random.nextInt(1, 51);
            sum += result[i];
        }

        result[n] = sum / n; // Mittelwert, ganzzahlig abgerundet
        return result;
    }
}