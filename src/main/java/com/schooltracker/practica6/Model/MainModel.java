package com.schooltracker.practica6.Model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainModel {

    public static final String DEFAULT_CSV_RESOURCE = "/csv/billboard_hot_100_spotify_audio_features_enriched.csv";

    private final Reader reader;
    private final List<String> columnHeaders;
    private final Cancion[] songs;

    public MainModel() {
        this(DEFAULT_CSV_RESOURCE);
    }

    public MainModel(String resourcePath) {
        this.reader = new Reader();
        List<String> loadedHeaders = reader.readHeadersFromResource(resourcePath);
        this.columnHeaders = Collections.unmodifiableList(loadedHeaders);
        this.songs = reader.readSongsFromResource(resourcePath);
    }

    public List<String> getColumnHeaders() {
        return columnHeaders;
    }

    public Cancion[] getSongs() {
        return songs;
    }

    public Cancion[] getSongsCopy(int limit) {
        if (songs == null) {
            return new Cancion[0];
        }
        int targetLength = (limit <= 0 || limit > songs.length) ? songs.length : limit;
        return Arrays.copyOf(songs, targetLength);
    }

    public int getSongCount() {
        return songs != null ? songs.length : 0;
    }
}