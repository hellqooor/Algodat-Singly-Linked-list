package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class QuickSort {
    public static void sort(Linklist list) {
        Node last = list.getHead();
        if (last == null) return;
        while (last.nextNode != null) last = last.nextNode;
        quickSortSwap(list.getHead(), last);
    }
    private static void quickSortSwap(Node low, Node high) {
        if (low == high) return;
        // Lomuto: elemen < pivot dipindah ke depan
        Comparable pivot = (Comparable) high.stuff;
        Node i = low;
        Node beforeI = null;
        for (Node j = low; j != high; j = j.nextNode) {
            if (((Comparable) j.stuff).compareTo(pivot) < 0) {
                Object temp = i.stuff;
                i.stuff = j.stuff;
                j.stuff = temp;
                beforeI = i;
                i = i.nextNode;
            }
        }
        Object temp = i.stuff;
        i.stuff = high.stuff;
        high.stuff = temp;

        if (beforeI != null) quickSortSwap(low, beforeI);
        if (i != high) quickSortSwap(i.nextNode, high);
    }
    public static void sort(int[] arr) {
        sortInt(arr, 0, arr.length - 1);
    }
    private static void sortInt(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionInt(arr, low, high);
            sortInt(arr, low, pi - 1);
            sortInt(arr, pi + 1, high);
        }
    }
    private static int partitionInt(int[] arr, int low, int high) {
        
        int mid = low + (high - low) / 2;
        int m = arr[mid]; arr[mid] = arr[high]; arr[high] = m;
        int pivot = arr[high], i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
    public static void sort(float[] arr) {
        sortFloat(arr, 0, arr.length - 1);
    }
    private static void sortFloat(float[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionFloat(arr, low, high);
            sortFloat(arr, low, pi - 1);
            sortFloat(arr, pi + 1, high);
        }
    }
    private static int partitionFloat(float[] arr, int low, int high) {
        
        int mid = low + (high - low) / 2;
        float m = arr[mid]; arr[mid] = arr[high]; arr[high] = m;
        float pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                float temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        float temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
    public static void sort(double[] arr) {
        sortDouble(arr, 0, arr.length - 1);
    }
    private static void sortDouble(double[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionDouble(arr, low, high);
            sortDouble(arr, low, pi - 1);
            sortDouble(arr, pi + 1, high);
        }
    }
    private static int partitionDouble(double[] arr, int low, int high) {
        
        int mid = low + (high - low) / 2;
        double m = arr[mid]; arr[mid] = arr[high]; arr[high] = m;
        double pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                double temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        double temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }
}
