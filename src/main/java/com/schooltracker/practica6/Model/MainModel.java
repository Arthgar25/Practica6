package com.schooltracker.practica6.Model;

import com.schooltracker.practica6.Model.Algorithms.MergeSort;
import com.schooltracker.practica6.Model.Algorithms.QuickSort;
import com.schooltracker.practica6.Model.Algorithms.SelectSort;
import com.schooltracker.practica6.Model.Algorithms.ShellSort;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MainModel {

    public static final String DEFAULT_CSV_RESOURCE = "/csv/billboard_hot_100_spotify_audio_features_enriched.csv";

    public static final String ALG_QUICK_SORT = "QuickSort";
    public static final String ALG_SHELL_SORT = "Shell Sort";
    public static final String ALG_SELECT_SORT = "Selección Directa";
    public static final String ALG_MERGE_SORT = "MergeSort";
    public static final String ALG_ARRAYS_SORT = "Arrays.sort()";
    public static final String ALG_ARRAYS_PARALLEL_SORT = "Arrays.parallelSort()";

    private final Reader reader;
    private final List<String> columnHeaders;
    private final Song[] songs;

    private final QuickSort quickSort = new QuickSort();
    private final ShellSort shellSort = new ShellSort();
    private final SelectSort selectSort = new SelectSort();
    private final MergeSort mergeSort = new MergeSort();

    public MainModel() {
        this(DEFAULT_CSV_RESOURCE);
    }

    public MainModel(String resourcePath) {
        this.reader = new Reader();
        List<String> loadedHeaders = reader.readHeadersFromResource(resourcePath);
        this.columnHeaders = Collections.unmodifiableList(loadedHeaders);
        this.songs = reader.readSongsFromResource(resourcePath);
    }

    public BenchmarkResult runBenchmarks(int columnIndex, int limit, List<String> selectedAlgorithms) {
        Song[] baseArray = getSongsCopy(limit);
        String headerName = (columnHeaders != null && columnIndex >= 0 && columnIndex < columnHeaders.size())
                ? columnHeaders.get(columnIndex)
                : "";
        Comparator<Song> comparator = SongComparators.forColumnIndex(columnIndex, headerName);

        Map<String, Long> timings = new LinkedHashMap<>();
        Song[] lastSorted = Arrays.copyOf(baseArray, baseArray.length);

        if (selectedAlgorithms != null) {
            for (String algorithm : selectedAlgorithms) {
                if (algorithm == null || algorithm.isBlank()) {
                    continue;
                }

                // Se clona antes de medir para que todos partan del mismo estado y no contar la copia
                Song[] workingCopy = Arrays.copyOf(baseArray, baseArray.length);
                long elapsedNanos = executeSingleAlgorithm(algorithm, workingCopy, comparator);

                timings.put(algorithm, elapsedNanos);
                lastSorted = workingCopy;
            }
        }

        return new BenchmarkResult(columnIndex, headerName, baseArray.length, timings, lastSorted);
    }

    private long executeSingleAlgorithm(String algorithm, Song[] target, Comparator<Song> comparator) {
        long start = System.nanoTime();
        switch (algorithm) {
            case ALG_QUICK_SORT -> quickSort.sort(target, comparator);
            case ALG_SHELL_SORT -> shellSort.sort(target, comparator);
            case ALG_SELECT_SORT -> selectSort.sort(target, comparator);
            case ALG_MERGE_SORT -> mergeSort.sort(target, comparator);
            case ALG_ARRAYS_SORT -> Arrays.sort(target, comparator);
            case ALG_ARRAYS_PARALLEL_SORT -> Arrays.parallelSort(target, comparator);
            default -> throw new IllegalArgumentException("Unsupported algorithm: " + algorithm);
        }
        long end = System.nanoTime();
        return Math.max(0L, end - start);
    }

    public List<String> getColumnHeaders() {
        return columnHeaders;
    }

    public Song[] getSongs() {
        return songs;
    }

    public Song[] getSongsCopy(int limit) {
        if (songs == null) {
            return new Song[0];
        }
        int targetLength = (limit <= 0 || limit > songs.length) ? songs.length : limit;
        return Arrays.copyOf(songs, targetLength);
    }

    public int getSongCount() {
        return songs != null ? songs.length : 0;
    }
}