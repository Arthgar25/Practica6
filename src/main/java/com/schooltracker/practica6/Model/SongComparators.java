package com.schooltracker.practica6.Model;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public final class SongComparators {

    private SongComparators() {
    }

    public static Comparator<Song> forColumnIndex(int columnIndex, List<String> headers) {
        String headerName = (headers != null && columnIndex >= 0 && columnIndex < headers.size())
                ? headers.get(columnIndex)
                : null;
        return forColumnIndex(columnIndex, headerName);
    }

    public static Comparator<Song> forColumnIndex(int columnIndex, String rawHeaderName) {
        Comparator<Song> fieldComparator = switch (columnIndex) {
            case 0 -> stringComparator(Song::getSongId);
            case 1 -> stringComparator(Song::getPerformer);
            case 2 -> stringComparator(Song::getSong);
            case 3 -> stringComparator(Song::getSpotifyGenre);
            case 4 -> stringComparator(Song::getSpotifyTrackId);
            case 5 -> stringComparator(Song::getSpotifyTrackPreviewUrl);
            case 6 -> comparableComparator(Song::getSpotifyTrackDurationMs);
            case 7 -> comparableComparator(Song::getSpotifyTrackExplicit);
            case 8 -> stringComparator(Song::getSpotifyTrackAlbum);
            case 9 -> comparableComparator(Song::getDanceability);
            case 10 -> comparableComparator(Song::getEnergy);
            case 11 -> comparableComparator(Song::getKey);
            case 12 -> comparableComparator(Song::getLoudness);
            case 13 -> comparableComparator(Song::getMode);
            case 14 -> comparableComparator(Song::getSpeechiness);
            case 15 -> comparableComparator(Song::getAcousticness);
            case 16 -> comparableComparator(Song::getInstrumentalness);
            case 17 -> comparableComparator(Song::getLiveness);
            case 18 -> comparableComparator(Song::getValence);
            case 19 -> comparableComparator(Song::getTempo);
            case 20 -> comparableComparator(Song::getTimeSignature);
            case 21 -> comparableComparator(Song::getSpotifyTrackPopularity);
            case 22 -> comparableComparator(Song::getPeakPosition);
            case 23 -> comparableComparator(Song::getWeeksOnChart);
            case 24 -> stringComparator(Song::getFirstWeek);
            case 25 -> stringComparator(Song::getLastWeek);
            case 26 -> stringComparator(Song::getChartSuccessTier);
            case 27 -> stringComparator(Song::getHitLongevityProfile);
            case 28 -> stringComparator(Song::getAcousticMoodCluster);
            case 29 -> stringComparator(Song::getMusicalEra);
            case 30 -> stringComparator(Song::getEvidenceSpan);
            case 31 -> stringComparator(Song::getCotRationale);
            case 32 -> comparableComparator(Song::getConfidenceScore);
            default -> fallbackByHeader(rawHeaderName);
        };

        Comparator<Song> tieBreaker = stringComparator(Song::getSongId);
        return Comparator.nullsLast(fieldComparator.thenComparing(tieBreaker));
    }

    private static <T extends Comparable<? super T>> Comparator<Song> comparableComparator(
            Function<Song, T> extractor
    ) {
        return (a, b) -> {
            T valA = a != null ? extractor.apply(a) : null;
            T valB = b != null ? extractor.apply(b) : null;
            if (valA == null && valB == null) {
                return 0;
            }
            if (valA == null) {
                return 1;
            }
            if (valB == null) {
                return -1;
            }
            return valA.compareTo(valB);
        };
    }

    private static Comparator<Song> stringComparator(Function<Song, String> extractor) {
        return (a, b) -> {
            String valA = a != null ? extractor.apply(a) : null;
            String valB = b != null ? extractor.apply(b) : null;
            if (valA == null && valB == null) {
                return 0;
            }
            if (valA == null) {
                return 1;
            }
            if (valB == null) {
                return -1;
            }
            return valA.compareToIgnoreCase(valB);
        };
    }

    private static Comparator<Song> fallbackByHeader(String rawHeaderName) {
        if (rawHeaderName == null || rawHeaderName.isBlank()) {
            return stringComparator(Song::getSong);
        }

        String normalized = rawHeaderName
                .replace("\uFEFF", "")
                .trim()
                .toLowerCase()
                .replaceAll("\\s+", "_");

        return switch (normalized) {
            case "song_id" -> stringComparator(Song::getSongId);
            case "performer" -> stringComparator(Song::getPerformer);
            case "song" -> stringComparator(Song::getSong);
            case "spotify_genre", "genre" -> stringComparator(Song::getSpotifyGenre);
            case "spotify_track_id", "track_id" -> stringComparator(Song::getSpotifyTrackId);
            case "spotify_track_preview_url", "track_preview_url" -> stringComparator(Song::getSpotifyTrackPreviewUrl);
            case "spotify_track_duration_ms", "track_duration_ms" -> comparableComparator(Song::getSpotifyTrackDurationMs);
            case "spotify_track_explicit", "track_explicit" -> comparableComparator(Song::getSpotifyTrackExplicit);
            case "spotify_track_album", "track_album" -> stringComparator(Song::getSpotifyTrackAlbum);
            case "danceability" -> comparableComparator(Song::getDanceability);
            case "energy" -> comparableComparator(Song::getEnergy);
            case "key" -> comparableComparator(Song::getKey);
            case "loudness" -> comparableComparator(Song::getLoudness);
            case "mode" -> comparableComparator(Song::getMode);
            case "speechiness" -> comparableComparator(Song::getSpeechiness);
            case "acousticness" -> comparableComparator(Song::getAcousticness);
            case "instrumentalness" -> comparableComparator(Song::getInstrumentalness);
            case "liveness" -> comparableComparator(Song::getLiveness);
            case "valence" -> comparableComparator(Song::getValence);
            case "tempo" -> comparableComparator(Song::getTempo);
            case "time_signature" -> comparableComparator(Song::getTimeSignature);
            case "spotify_track_popularity", "track_popularity" -> comparableComparator(Song::getSpotifyTrackPopularity);
            case "peak_position" -> comparableComparator(Song::getPeakPosition);
            case "weeks_on_chart" -> comparableComparator(Song::getWeeksOnChart);
            case "first_week" -> stringComparator(Song::getFirstWeek);
            case "last_week" -> stringComparator(Song::getLastWeek);
            case "chart_success_tier" -> stringComparator(Song::getChartSuccessTier);
            case "hit_longevity_profile" -> stringComparator(Song::getHitLongevityProfile);
            case "acoustic_mood_cluster" -> stringComparator(Song::getAcousticMoodCluster);
            case "musical_era" -> stringComparator(Song::getMusicalEra);
            case "evidence_span" -> stringComparator(Song::getEvidenceSpan);
            case "cot_rationale" -> stringComparator(Song::getCotRationale);
            case "confidence_score" -> comparableComparator(Song::getConfidenceScore);
            default -> stringComparator(Song::getSong);
        };
    }
}