package com.schooltracker.practica6.Model.Algorithms;

import com.schooltracker.practica6.Model.Song;
import java.util.Comparator;

public class QuickSort {

    public void sort(Song[] array, Comparator<Song> comparator) {
        if (array == null || array.length <= 1 || comparator == null) {
            return;
        }
        quickSort(array, 0, array.length - 1, comparator);
    }

    private void quickSort(Song[] array, int low, int high, Comparator<Song> comparator) {
        while (low < high) {
            int pivotIndex = partition(array, low, high, comparator);

            // Optimización para limitar profundidad de pila en casos desbalanceados
            if (pivotIndex - low < high - pivotIndex) {
                quickSort(array, low, pivotIndex - 1, comparator);
                low = pivotIndex + 1;
            } else {
                quickSort(array, pivotIndex + 1, high, comparator);
                high = pivotIndex - 1;
            }
        }
    }

    private int partition(Song[] array, int low, int high, Comparator<Song> comparator) {
        int mid = low + (high - low) / 2;
        Song pivot = array[mid];
        swap(array, mid, high);

        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (comparator.compare(array[i], pivot) <= 0) {
                swap(array, i, storeIndex);
                storeIndex++;
            }
        }

        swap(array, storeIndex, high);
        return storeIndex;
    }

    private void swap(Song[] array, int i, int j) {
        if (i != j) {
            Song temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
}