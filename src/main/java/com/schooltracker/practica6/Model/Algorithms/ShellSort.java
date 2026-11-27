package com.schooltracker.practica6.Model.Algorithms;

import com.schooltracker.practica6.Model.Song;
import java.util.Comparator;

public class ShellSort {
    public void sort(Song[] array, Comparator<Song> comparator) {
        if (array == null || array.length <= 1 || comparator == null) {
            return;
        }

        int n = array.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Song temp = array[i];
                int j = i;

                while (j >= gap && comparator.compare(array[j - gap], temp) > 0) {
                    array[j] = array[j - gap];
                    j -= gap;
                }

                array[j] = temp;
            }
        }
    }
}