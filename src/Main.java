import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] dataPoints = new int[100];
        Random rnd = new Random();
        Scanner in = new Scanner(System.in);
        double sum = 0;
        double average;
        int userValue;
        int valueCount = 0;
        int userValue2;
        int userValuePosition = 0;
        boolean foundValue = false;
        int dataPointsMin;
        int dataPointsMax;


        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1;
            System.out.print(dataPoints[i] + " | ");
            sum += dataPoints[i];
        }

        average = sum / 100;

        System.out.println("\nThe sum of the random array dataPoints is: " + sum);
        System.out.println("The average of the random array dataPoints is: " + average);

        userValue = SafeInput.getRangedInt(in, "Enter a number between 1 and 100", 1, 100);

        for (int i : dataPoints) {
            if (i == userValue) {
                valueCount += 1;
            }
        }

        System.out.println("The number " + userValue + " appeared " + valueCount + " times!");

        userValue2 = SafeInput.getRangedInt(in, "Enter a number between 1 and 100 to find the position of", 1, 100);

        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue2) {
                userValuePosition = i;
                foundValue = true;
                break;
            }
        }

        if (foundValue) {
            System.out.println("The number " + userValue2 + " was found at array index " + userValuePosition);
        }

        else {
            System.out.println("The number " + userValue2 + " was not found!");
        }

        dataPointsMax = dataPoints[0];
        dataPointsMin = dataPoints[0];

        for (int i : dataPoints) {
            if (i > dataPointsMax) {
                dataPointsMax = i;
            }
            if (i < dataPointsMin) {
                dataPointsMin = i;
            }
        }

        System.out.println("\nThe lowest value is " + dataPointsMin);
        System.out.println("The highest value is " + dataPointsMax);

        System.out.println("\nAverage of dataPoints is: " + getAverage(dataPoints));
    }
    public static double getAverage(int values[])
    {
        double total = 0;
        double average;

        for (int i : values) {
            total += i;
        }

        average = total / values.length;

        return average;
    }

}

