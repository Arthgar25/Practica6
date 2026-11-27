package com.schooltracker.practica6;

import com.schooltracker.practica6.Model.BenchmarkResult;
import com.schooltracker.practica6.Model.MainModel;
import com.schooltracker.practica6.Model.Song;
import com.schooltracker.practica6.View.ChartsView;
import com.schooltracker.practica6.View.MainView;
import com.schooltracker.practica6.View.NavBar;
import com.schooltracker.practica6.View.SideBar;
import com.schooltracker.practica6.View.SortingView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.CheckBox;

public class Controller {

    private final MainModel model;
    private final MainView view;
    private final SortingView sortingView;
    private final ChartsView chartsView;
    private BenchmarkResult lastResult;

    public Controller(MainModel model, MainView view) {
        this.model = model;
        this.view = view;
        this.sortingView = new SortingView();
        this.chartsView = new ChartsView();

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

        Song[] songs = model.getSongs();
        refreshTableRows(songs, -1);
        actualizarVistaGraficas(null);
        sideBar.getLblEstado().setText("Loaded " + songs.length + " songs from CSV.");
    }

    private void bindEvents() {
        SideBar sideBar = view.getSideBar();
        NavBar navBar = view.getNavBar();

        sideBar.getTxtDimension().setOnAction(event -> applyDimensionFilter());
        sideBar.getBtnIniciarOrdenamiento().setOnAction(event -> runSortingBenchmarks());

        navBar.getBtnDatos().setOnAction(event -> showDataView());
        navBar.getBtnGraficas().setOnAction(event -> showChartsView());
        navBar.getBtnBarras().setOnAction(event -> handleBarsNotImplemented());
    }

    private void showDataView() {
        view.setCenter(sortingView);
    }

    private void showChartsView() {
        actualizarVistaGraficas(lastResult);
        view.setCenter(chartsView);
    }

    private void handleBarsNotImplemented() {
        view.getSideBar().getLblEstado().setText("La vista de barras aún no está implementada.");
    }

    private void runSortingBenchmarks() {
        SideBar sideBar = view.getSideBar();

        Integer limit = parseDimensionLimit(sideBar);
        if (limit == null) {
            return;
        }

        List<String> selectedAlgorithms = getSelectedAlgorithms(sideBar);
        if (selectedAlgorithms.isEmpty()) {
            sideBar.getLblEstado().setText("Select at least one sorting algorithm.");
            return;
        }

        int columnIndex = sideBar.getComboColumna().getSelectionModel().getSelectedIndex();
        if (columnIndex < 0) {
            columnIndex = 0;
        }

        BenchmarkResult result = model.runBenchmarks(columnIndex, limit, selectedAlgorithms);
        this.lastResult = result;

        refreshTableRows(result.getSortedSongs(), -1);
        renderTimingsSummary(sideBar, result);
        actualizarVistaGraficas(result);

        sideBar.getLblEstado().setText(
                "Benchmarked " + result.getSampleSize() + " songs by "
                        + SortingView.formatearTituloColumna(result.getColumnHeader()) + "."
        );
    }

    private Integer parseDimensionLimit(SideBar sideBar) {
        String rawDimension = sideBar.getTxtDimension().getText();
        if (rawDimension == null || rawDimension.trim().isEmpty()) {
            return -1;
        }
        try {
            int limit = Integer.parseInt(rawDimension.trim());
            if (limit <= 0) {
                sideBar.getLblEstado().setText("Dimension must be greater than 0.");
                return null;
            }
            return limit;
        } catch (NumberFormatException ex) {
            sideBar.getLblEstado().setText("Invalid dimension. Enter an integer.");
            return null;
        }
    }

    private List<String> getSelectedAlgorithms(SideBar sideBar) {
        List<String> selected = new ArrayList<>();
        for (Map.Entry<String, CheckBox> entry : sideBar.getChecksAlgoritmos().entrySet()) {
            if (entry.getValue() != null && entry.getValue().isSelected()) {
                selected.add(entry.getKey());
            }
        }
        return selected;
    }

    private void renderTimingsSummary(SideBar sideBar, BenchmarkResult result) {
        Map<String, Long> timings = result.getElapsedNanosByAlgorithm();
        if (timings.isEmpty()) {
            sideBar.getLblTiemposResumen().setText("Sin ejecuciones aún.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Long> entry : timings.entrySet()) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append(" ns");
        }
        sideBar.getLblTiemposResumen().setText(sb.toString());
    }

    private void applyDimensionFilter() {
        SideBar sideBar = view.getSideBar();
        Integer limit = parseDimensionLimit(sideBar);
        if (limit == null) {
            return;
        }

        Song[] subset = model.getSongsCopy(limit);
        refreshTableRows(subset, limit);
        sideBar.getLblEstado().setText("Showing " + subset.length + " of " + model.getSongCount() + " songs.");
    }

    private void refreshTableRows(Song[] songs, int limit) {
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

    private ObservableList<String> mapSongToRow(Song song) {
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

    private void actualizarVistaGraficas(BenchmarkResult result) {
        if (result == null || result.getElapsedNanosByAlgorithm().isEmpty()) {
            chartsView.setEncabezadoResumen("Sin mediciones registradas aún.");
            chartsView.mostrarTiempos(null);
            return;
        }

        String columnaFormateada = SortingView.formatearTituloColumna(result.getColumnHeader());
        chartsView.setEncabezadoResumen(
                "Columna: " + columnaFormateada + " | Dimensión (N): " + result.getSampleSize()
        );
        chartsView.mostrarTiempos(result.getElapsedNanosByAlgorithm());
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

    public ChartsView getChartsView() {
        return chartsView;
    }
}