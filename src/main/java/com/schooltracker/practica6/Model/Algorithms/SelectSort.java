package com.schooltracker.practica6.Model.Algorithms;

import com.schooltracker.practica6.Model.Song;
import java.util.Comparator;

public class SelectSort {

    public void sort(Song[] array, Comparator<Song> comparator) {
        if (array == null || array.length <= 1 || comparator == null) {
            return;
        }

        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(array[j], array[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                Song temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
            }
        }
    }
}