package com.schooltracker.practica6.Model.Algorithms;

import com.schooltracker.practica6.Model.Song;
import java.util.Comparator;

public class MergeSort {

    public void sort(Song[] array, Comparator<Song> comparator) {
        if (array == null || array.length <= 1 || comparator == null) {
            return;
        }
        Song[] temp = new Song[array.length];
        mergeSort(array, temp, 0, array.length - 1, comparator);
    }

    private void mergeSort(Song[] array, Song[] temp, int left, int right, Comparator<Song> comparator) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(array, temp, left, mid, comparator);
        mergeSort(array, temp, mid + 1, right, comparator);
        merge(array, temp, left, mid, right, comparator);
    }

    private void merge(Song[] array, Song[] temp, int left, int mid, int right, Comparator<Song> comparator) {
        for (int i = left; i <= right; i++) {
            temp[i] = array[i];
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (comparator.compare(temp[i], temp[j]) <= 0) {
                array[k++] = temp[i++];
            } else {
                array[k++] = temp[j++];
            }
        }

        while (i <= mid) {
            array[k++] = temp[i++];
        }

        while (j <= right) {
            array[k++] = temp[j++];
        }
    }
}