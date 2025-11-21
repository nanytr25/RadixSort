public class RadixSort {


    public static void radixSort(int[] arr) {
        if (arr == null || arr.length == 0) return;

        int max = getMax(arr); //se utiliza en Radix Sort para determinar cuántas pasadas (o iteraciones) se necesitan para ordenar el arreglo

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp); 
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

    private static void countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n]; 
        int[] count = new int[10]; // 0-9

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int digito = (arr[i] / exp) % 10;
            output[count[digito] - 1] = arr[i];
            count[digito]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }
    
}