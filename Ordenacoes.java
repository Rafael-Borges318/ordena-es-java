import java.util.Arrays;

public class Ordenacoes {

    // Bubble Sort
    public static void bubbleSort(int[] arr, boolean crescente) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if ((crescente && arr[j] > arr[j + 1]) ||
                        (!crescente && arr[j] < arr[j + 1])) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(int[] arr, boolean crescente) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int pos = i;

            for (int j = i + 1; j < n; j++) {
                if ((crescente && arr[j] < arr[pos]) ||
                        (!crescente && arr[j] > arr[pos])) {
                    pos = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[pos];
            arr[pos] = temp;
        }
    }

    // Insertion Sort
    public static void insertionSort(int[] arr, boolean crescente) {
        for (int i = 1; i < arr.length; i++) {
            int chave = arr[i];
            int j = i - 1;

            while (j >= 0 &&
                    ((crescente && arr[j] > chave) ||
                            (!crescente && arr[j] < chave))) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = chave;
        }
    }

    public static void main(String[] args) {
        int[] numeros = {5, 2, 9, 1, 3};

        bubbleSort(numeros, true);
        System.out.println("Bubble crescente: " + Arrays.toString(numeros));

        selectionSort(numeros, false);
        System.out.println("Selection decrescente: " + Arrays.toString(numeros));

        insertionSort(numeros, true);
        System.out.println("Insertion crescente: " + Arrays.toString(numeros));
    }
}