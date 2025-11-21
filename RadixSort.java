public class RadixSort {


    public static void radixSort(int[] arr) {
        if (arr == null || arr.length == 0) return;

        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
        }
    }

    private static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    
}