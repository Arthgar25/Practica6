package com.schooltracker.practica6;

import com.schooltracker.practica6.Model.Cancion;
import com.schooltracker.practica6.Model.MainModel;
import com.schooltracker.practica6.View.MainView;
import com.schooltracker.practica6.View.SideBar;
import com.schooltracker.practica6.View.SortingView;
import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Controller {

    private final MainModel model;
    private final MainView view;
    private final SortingView sortingView;

    public Controller(MainModel model, MainView view) {
        this.model = model;
        this.view = view;
        this.sortingView = new SortingView();

        this.view.setCenter(this.sortingView);
        initializeViewData();
        bindEvents();
    }

    private void initializeViewData() {
        List<String> headers = model.getColumnHeaders();
        sortingView.configurarColumnas(headers);

        SideBar sideBar = view.getSideBar();
        sideBar.getComboColumna().getItems().clear();
        for (String header : headers) {
            sideBar.getComboColumna().getItems().add(SortingView.formatearTituloColumna(header));
        }
        if (!sideBar.getComboColumna().getItems().isEmpty()) {
            sideBar.getComboColumna().getSelectionModel().selectFirst();
        }

        Cancion[] songs = model.getSongs();
        refreshTableRows(songs, -1);
        sideBar.getLblEstado().setText("Loaded " + songs.length + " songs from CSV.");
    }

    private void bindEvents() {
        SideBar sideBar = view.getSideBar();

        sideBar.getTxtDimension().setOnAction(event -> applyDimensionFilter());
        sideBar.getBtnIniciarOrdenamiento().setOnAction(event -> applyDimensionFilter());
    }

    private void applyDimensionFilter() {
        SideBar sideBar = view.getSideBar();
        String rawDimension = sideBar.getTxtDimension().getText();
        int limit = -1;

        if (rawDimension != null && !rawDimension.trim().isEmpty()) {
            try {
                limit = Integer.parseInt(rawDimension.trim());
                if (limit <= 0) {
                    sideBar.getLblEstado().setText("Dimension must be greater than 0.");
                    return;
                }
            } catch (NumberFormatException ex) {
                sideBar.getLblEstado().setText("Invalid dimension. Enter an integer.");
                return;
            }
        }

        Cancion[] subset = model.getSongsCopy(limit);
        refreshTableRows(subset, limit);
        sideBar.getLblEstado().setText("Showing " + subset.length + " of " + model.getSongCount() + " songs.");
    }

    private void refreshTableRows(Cancion[] songs, int limit) {
        int count = (songs == null) ? 0 : songs.length;
        if (limit > 0 && limit < count) {
            count = limit;
        }

        List<ObservableList<String>> rows = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            rows.add(mapSongToRow(songs[i]));
        }
        sortingView.setFilas(rows);
    }

    private ObservableList<String> mapSongToRow(Cancion song) {
        ObservableList<String> row = FXCollections.observableArrayList();
        if (song == null) {
            return row;
        }

        row.add(formatValue(song.getSongId()));
        row.add(formatValue(song.getPerformer()));
        row.add(formatValue(song.getSong()));
        row.add(formatValue(song.getSpotifyGenre()));
        row.add(formatValue(song.getSpotifyTrackId()));
        row.add(formatValue(song.getSpotifyTrackPreviewUrl()));
        row.add(formatValue(song.getSpotifyTrackDurationMs()));
        row.add(formatValue(song.getSpotifyTrackExplicit()));
        row.add(formatValue(song.getSpotifyTrackAlbum()));
        row.add(formatValue(song.getDanceability()));
        row.add(formatValue(song.getEnergy()));
        row.add(formatValue(song.getKey()));
        row.add(formatValue(song.getLoudness()));
        row.add(formatValue(song.getMode()));
        row.add(formatValue(song.getSpeechiness()));
        row.add(formatValue(song.getAcousticness()));
        row.add(formatValue(song.getInstrumentalness()));
        row.add(formatValue(song.getLiveness()));
        row.add(formatValue(song.getValence()));
        row.add(formatValue(song.getTempo()));
        row.add(formatValue(song.getTimeSignature()));
        row.add(formatValue(song.getSpotifyTrackPopularity()));
        row.add(formatValue(song.getPeakPosition()));
        row.add(formatValue(song.getWeeksOnChart()));
        row.add(formatValue(song.getFirstWeek()));
        row.add(formatValue(song.getLastWeek()));
        row.add(formatValue(song.getChartSuccessTier()));
        row.add(formatValue(song.getHitLongevityProfile()));
        row.add(formatValue(song.getAcousticMoodCluster()));
        row.add(formatValue(song.getMusicalEra()));
        row.add(formatValue(song.getEvidenceSpan()));
        row.add(formatValue(song.getCotRationale()));
        row.add(formatValue(song.getConfidenceScore()));

        return row;
    }

    private String formatValue(Object value) {
        return value != null ? String.valueOf(value) : "";
    }

    public MainModel getModel() {
        return model;
    }

    public MainView getView() {
        return view;
    }

    public SortingView getSortingView() {
        return sortingView;
    }
}