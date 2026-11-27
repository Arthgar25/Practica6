package com.schooltracker.practica6.Model;

public class Cancion {

    private final String songId;
    private final String performer;
    private final String song;
    private final String spotifyGenre;
    private final String spotifyTrackId;
    private final String spotifyTrackPreviewUrl;
    private final Integer spotifyTrackDurationMs;
    private final Boolean spotifyTrackExplicit;
    private final String spotifyTrackAlbum;
    private final Double danceability;
    private final Double energy;
    private final Integer key;
    private final Double loudness;
    private final Integer mode;
    private final Double speechiness;
    private final Double acousticness;
    private final Double instrumentalness;
    private final Double liveness;
    private final Double valence;
    private final Double tempo;
    private final Integer timeSignature;
    private final Integer spotifyTrackPopularity;
    private final Integer peakPosition;
    private final Integer weeksOnChart;
    private final String firstWeek;
    private final String lastWeek;
    private final String chartSuccessTier;
    private final String hitLongevityProfile;
    private final String acousticMoodCluster;
    private final String musicalEra;
    private final String evidenceSpan;
    private final String cotRationale;
    private final Double confidenceScore;

    public Cancion(
            String songId,
            String performer,
            String song,
            String spotifyGenre,
            String spotifyTrackId,
            String spotifyTrackPreviewUrl,
            Integer spotifyTrackDurationMs,
            Boolean spotifyTrackExplicit,
            String spotifyTrackAlbum,
            Double danceability,
            Double energy,
            Integer key,
            Double loudness,
            Integer mode,
            Double speechiness,
            Double acousticness,
            Double instrumentalness,
            Double liveness,
            Double valence,
            Double tempo,
            Integer timeSignature,
            Integer spotifyTrackPopularity,
            Integer peakPosition,
            Integer weeksOnChart,
            String firstWeek,
            String lastWeek,
            String chartSuccessTier,
            String hitLongevityProfile,
            String acousticMoodCluster,
            String musicalEra,
            String evidenceSpan,
            String cotRationale,
            Double confidenceScore
    ) {
        this.songId = normalizeString(songId);
        this.performer = normalizeString(performer);
        this.song = normalizeString(song);
        this.spotifyGenre = normalizeString(spotifyGenre);
        this.spotifyTrackId = normalizeString(spotifyTrackId);
        this.spotifyTrackPreviewUrl = normalizeString(spotifyTrackPreviewUrl);
        this.spotifyTrackDurationMs = spotifyTrackDurationMs;
        this.spotifyTrackExplicit = spotifyTrackExplicit;
        this.spotifyTrackAlbum = normalizeString(spotifyTrackAlbum);
        this.danceability = danceability;
        this.energy = energy;
        this.key = key;
        this.loudness = loudness;
        this.mode = mode;
        this.speechiness = speechiness;
        this.acousticness = acousticness;
        this.instrumentalness = instrumentalness;
        this.liveness = liveness;
        this.valence = valence;
        this.tempo = tempo;
        this.timeSignature = timeSignature;
        this.spotifyTrackPopularity = spotifyTrackPopularity;
        this.peakPosition = peakPosition;
        this.weeksOnChart = weeksOnChart;
        this.firstWeek = normalizeString(firstWeek);
        this.lastWeek = normalizeString(lastWeek);
        this.chartSuccessTier = normalizeString(chartSuccessTier);
        this.hitLongevityProfile = normalizeString(hitLongevityProfile);
        this.acousticMoodCluster = normalizeString(acousticMoodCluster);
        this.musicalEra = normalizeString(musicalEra);
        this.evidenceSpan = normalizeString(evidenceSpan);
        this.cotRationale = normalizeString(cotRationale);
        this.confidenceScore = confidenceScore;
    }

    private static String normalizeString(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty() || "null".equalsIgnoreCase(trimmed) || "[null]".equalsIgnoreCase(trimmed)) {
            return null;
        }
        return trimmed;
    }

    public String getSongId() {
        return songId;
    }

    public String getPerformer() {
        return performer;
    }

    public String getSong() {
        return song;
    }

    public String getSpotifyGenre() {
        return spotifyGenre;
    }

    public String getSpotifyTrackId() {
        return spotifyTrackId;
    }

    public String getSpotifyTrackPreviewUrl() {
        return spotifyTrackPreviewUrl;
    }

    public Integer getSpotifyTrackDurationMs() {
        return spotifyTrackDurationMs;
    }

    public Boolean getSpotifyTrackExplicit() {
        return spotifyTrackExplicit;
    }

    public String getSpotifyTrackAlbum() {
        return spotifyTrackAlbum;
    }

    public Double getDanceability() {
        return danceability;
    }

    public Double getEnergy() {
        return energy;
    }

    public Integer getKey() {
        return key;
    }

    public Double getLoudness() {
        return loudness;
    }

    public Integer getMode() {
        return mode;
    }

    public Double getSpeechiness() {
        return speechiness;
    }

    public Double getAcousticness() {
        return acousticness;
    }

    public Double getInstrumentalness() {
        return instrumentalness;
    }

    public Double getLiveness() {
        return liveness;
    }

    public Double getValence() {
        return valence;
    }

    public Double getTempo() {
        return tempo;
    }

    public Integer getTimeSignature() {
        return timeSignature;
    }

    public Integer getSpotifyTrackPopularity() {
        return spotifyTrackPopularity;
    }

    public Integer getPeakPosition() {
        return peakPosition;
    }

    public Integer getWeeksOnChart() {
        return weeksOnChart;
    }

    public String getFirstWeek() {
        return firstWeek;
    }

    public String getLastWeek() {
        return lastWeek;
    }

    public String getChartSuccessTier() {
        return chartSuccessTier;
    }

    public String getHitLongevityProfile() {
        return hitLongevityProfile;
    }

    public String getAcousticMoodCluster() {
        return acousticMoodCluster;
    }

    public String getMusicalEra() {
        return musicalEra;
    }

    public String getEvidenceSpan() {
        return evidenceSpan;
    }

    public String getCotRationale() {
        return cotRationale;
    }

    public Double getConfidenceScore() {
        return confidenceScore;
    }
}