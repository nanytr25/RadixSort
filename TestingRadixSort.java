import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestingRadixSort {

    public static void printIntArray(int[] array) {
        if (array == null) {
            System.out.println("El arreglo es nulo.");
            return;
        }
        System.out.print("[");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + (i < array.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }

    public static void main(String[] args) throws IOException {

        Files files = new Files();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        
        String fileNameEntrada;
        String fileNameSalida;
        int[] numerosLeidos; 
        
        System.out.print("Escribe el nombre del archivo de números a leer (ej. data.txt): ");
        fileNameEntrada = bufer.readLine();

        numerosLeidos = files.fileToIntArray(fileNameEntrada);

        if (numerosLeidos != null && numerosLeidos.length > 0) {
            System.out.println("\nContenido LEÍDO (Desordenado):");
            printIntArray(numerosLeidos);

            System.out.println("Aplicando RadixSort...");
            RadixSort.radixSort(numerosLeidos); 

            System.out.println("Contenido ORDENADO:");
            printIntArray(numerosLeidos);

            System.out.print("Escribe el nombre del archivo de salida para los números ORDENADOS: ");
            fileNameSalida = bufer.readLine();
            files.writeIntArrayToFile(fileNameSalida, numerosLeidos);
            System.out.println("Números ordenados guardados en: C:\\archivos\\" + fileNameSalida);
        } else {
            System.out.println("No se pudo leer el archivo de números o está vacío.");
        }
    }
}