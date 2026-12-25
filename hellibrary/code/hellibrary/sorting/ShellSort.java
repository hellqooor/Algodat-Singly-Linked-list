package hellibrary.sorting;

import hellibrary.linkedlist.Linklist;
import hellibrary.linkedlist.Node;

public class ShellSort {

    public static void sort(Linklist list) {
        
        Object[] data = new Object[list.size()];
        int k = 0;
        for (Node n = list.getHead(); n != null; n = n.nextNode) data[k++] = n.stuff;

        for (int gap = data.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < data.length; i++) {
                Object temp = data[i];
                int j = i;
                while (j >= gap && ((Comparable) data[j - gap]).compareTo(temp) > 0) {
                    data[j] = data[j - gap];
                    j -= gap;
                }
                data[j] = temp;
            }
        }

        k = 0;
        for (Node n = list.getHead(); n != null; n = n.nextNode) n.stuff = data[k++];
    }
    public static void sort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }
    public static void sort(float[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                float temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }
    public static void sort(double[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                double temp = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
        }
    }
}
