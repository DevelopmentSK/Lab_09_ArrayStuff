import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        //Task 1
        int[] dataPoints = new int[100];

        //Task 2
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
        }

        //Task 3
        System.out.println("Task 3: dataPoints values:");
        for (int i = 0; i < dataPoints.length; i++) {
            if (i > 0) {
                System.out.print(" | ");
            }
            System.out.print(dataPoints[i]);
        }
        System.out.println();
        System.out.println();

        //Task 4
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = (double) sum / dataPoints.length;
        System.out.println("Task 4: Sum and Average:");
        System.out.println("The sum of the dataPoints array is: " + sum + ".");
        System.out.printf("The average of the dataPoints array is: %.4f.%n", average);

        //Task 5
        int searchValue = SafeInput.getRangedInt(in,
                "Task 5: Enter an integer", 1, 100);
        System.out.println();

        //Task 6
        int occurrences = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                occurrences++;
            }
        }
        System.out.println("Task 6: Linear scan");
        System.out.printf("The value %d was found %d time(s) in the dataPoints array.%n", searchValue, occurrences);

        //Task 7
        int searchValue2 = SafeInput.getRangedInt(in,
                "Task 7: Enter another integer", 1, 100);

        int foundIndex = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue2) {
                foundIndex = i;
                break;
            }
        }
        if (foundIndex >= 0) {
            System.out.printf("The value %d was found at array index %d.%n", searchValue2, foundIndex);
        } else {
            System.out.printf("The value %d was not found in the dataPoints array.%n", searchValue2);
        }
        System.out.println();

        //Task 8
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int i = 1; i < dataPoints.length; i++) {
            if (dataPoints[i] < min) {
                min = dataPoints[i];
            }
            if (dataPoints[i] > max) {
                max = dataPoints[i];
            }
        }
        System.out.println("Task 8: Min and Max values:");
        System.out.printf("Minimum value in dataPoints: %d%n", min);
        System.out.printf("Maximum value in dataPoints: %d%n", max);
        System.out.println();

        //Task 9
        System.out.printf("Task 9: Average of dataPoints is: %.4f%n", getAverage(dataPoints));
    }

    public static double getAverage(int values[]) {
        if (values == null || values.length == 0) {
            return 0.0;
        }
        double s = 0.0;
        for (int v : values) {
            s += v;
        }
        return s / values.length;
    }
}
