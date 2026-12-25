package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class BubbleSort {
    public static void sort(Linklist list) {
        if (list.getHead() == null) return;
        boolean swapped;
        do {
            swapped = false;
            Node current = list.getHead();
            while (current.nextNode != null) {
                Comparable val1 = (Comparable) current.stuff;
                Comparable val2 = (Comparable) current.nextNode.stuff;
                if (val1.compareTo(val2) > 0) {
                    Object temp = current.stuff;
                    current.stuff = current.nextNode.stuff;
                    current.nextNode.stuff = temp;
                    swapped = true;
                }
                current = current.nextNode;
            }
        } while (swapped);
    }
    public static void sort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
    public static void sort(float[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    float temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
    public static void sort(double[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
