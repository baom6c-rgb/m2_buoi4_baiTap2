import java.util.Random;

public class TestStopWatch {
    public static void main(String[] args) {
        int[] arr = new int[100000];
        Random rand = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100000);
        }
        StopWatch sw = new StopWatch();
        sw.start();
        SelectionSort.selectionSort(arr);
        sw.stop();
        System.out.println("Thời gian chạy thuật toán Selection Sort: "
                + sw.getElapsedTime() + " milliseconds");
    }
}
