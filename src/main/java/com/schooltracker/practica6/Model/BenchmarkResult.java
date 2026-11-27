package com.schooltracker.practica6.Model;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class BenchmarkResult {

    private final int columnIndex;
    private final String columnHeader;
    private final int sampleSize;
    private final Map<String, Long> elapsedNanosByAlgorithm;
    private final Song[] sortedSongs;

    public BenchmarkResult(
            int columnIndex,
            String columnHeader,
            int sampleSize,
            Map<String, Long> elapsedNanosByAlgorithm,
            Song[] sortedSongs
    ) {
        this.columnIndex = columnIndex;
        this.columnHeader = columnHeader;
        this.sampleSize = sampleSize;
        this.elapsedNanosByAlgorithm = Collections.unmodifiableMap(new LinkedHashMap<>(elapsedNanosByAlgorithm));
        this.sortedSongs = sortedSongs != null ? sortedSongs : new Song[0];
    }

    public int getColumnIndex() {
        return columnIndex;
    }

    public String getColumnHeader() {
        return columnHeader;
    }

    public int getSampleSize() {
        return sampleSize;
    }

    public Map<String, Long> getElapsedNanosByAlgorithm() {
        return elapsedNanosByAlgorithm;
    }

    public Song[] getSortedSongs() {
        return sortedSongs;
    }
}