import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        //Задача 1
        int[] inputArray1 = {300, 5000, 800, 257, 8700};
        float[] outputArray1 = new float[4];

        outputArray1[1] = inputArray1[0];
        outputArray1[2] = inputArray1[0];

        for (int pay : inputArray1) {
            outputArray1[0] += pay;
            if (pay > outputArray1[1])
                outputArray1[1] = pay;
            if (pay < outputArray1[2])
                outputArray1[2] = pay;
        }
        outputArray1[3] = outputArray1[0] / inputArray1.length;

        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        //Задача 2
        int[] inputArray2 = {300, 5000, 800, 257, 8700};
        float[] outputArray2 = new float[inputArray2.length];

        int index = 0;
        for (int sum : inputArray2) {
            outputArray2[index] = sum * 0.13F;
            index++;
        }

        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));

        //Задача 3
        int[] inputArray3 = {3500, 5100, 4500, 257, 10700};
        boolean[] outputArray3 = new boolean[inputArray3.length];

        index = 0;
        for (int sum : inputArray3) {
            outputArray3[index] = (sum > 5000);
            index++;
        }

        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));

        //Задача 4
        int[] inputArray4 = {10000, 12045, -4500, -257, 23566};
        boolean[] outputArray4 = new boolean[]{true};

        for (int saldo : inputArray4) {
            if (saldo < 0) {
                outputArray4[0] = false;
                break;
            }
        }

        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));

        //Задача 5
        int[] inputArray5 = {100000, 120045, -45000, -5000, 1000};
        int[] outputArray5 = new int[1];

        for (int income : inputArray5) {
            if (income > 0)
                outputArray5[0]++;
        }

        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));

    }
}