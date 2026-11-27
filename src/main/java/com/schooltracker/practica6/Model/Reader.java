package com.schooltracker.practica6.Model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Reader {

    public List<String> readHeadersFromResource(String resourcePath) {
        InputStream stream = getResourceStream(resourcePath);
        if (stream == null) {
            return Collections.emptyList();
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String firstLine = br.readLine();
            if (firstLine == null) {
                return Collections.emptyList();
            }
            return parseCsvLine(firstLine);
        } catch (IOException e) {
            throw new IllegalStateException("Error reading CSV headers from: " + resourcePath, e);
        }
    }

    public Cancion[] readSongsFromResource(String resourcePath) {
        InputStream stream = getResourceStream(resourcePath);
        if (stream == null) {
            return new Cancion[0];
        }

        List<Cancion> songList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            String line = br.readLine(); // Skip header row
            if (line == null) {
                return new Cancion[0];
            }

            StringBuilder recordBuffer = new StringBuilder();
            while ((line = br.readLine()) != null) {
                if (recordBuffer.length() > 0) {
                    recordBuffer.append('\n');
                }
                recordBuffer.append(line);

                if (hasBalancedQuotes(recordBuffer.toString())) {
                    List<String> fields = parseCsvLine(recordBuffer.toString());
                    recordBuffer.setLength(0);
                    if (!fields.isEmpty()) {
                        songList.add(mapToCancion(fields));
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Error reading CSV data from: " + resourcePath, e);
        }

        return songList.toArray(new Cancion[0]);
    }

    private InputStream getResourceStream(String resourcePath) {
        if (resourcePath == null || resourcePath.isBlank()) {
            return null;
        }
        String normalizedPath = resourcePath.startsWith("/") ? resourcePath : "/" + resourcePath;
        return Reader.class.getResourceAsStream(normalizedPath);
    }

    private boolean hasBalancedQuotes(String text) {
        boolean inQuotes = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '"') {
                if (i + 1 < text.length() && text.charAt(i + 1) == '"') {
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            }
        }
        return !inQuotes;
    }

    private List<String> parseCsvLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    current.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                values.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        values.add(current.toString());
        return values;
    }

    private Cancion mapToCancion(List<String> fields) {
        return new Cancion(
                getField(fields, 0),
                getField(fields, 1),
                getField(fields, 2),
                getField(fields, 3),
                getField(fields, 4),
                getField(fields, 5),
                parseInteger(getField(fields, 6)),
                parseBoolean(getField(fields, 7)),
                getField(fields, 8),
                parseDouble(getField(fields, 9)),
                parseDouble(getField(fields, 10)),
                parseInteger(getField(fields, 11)),
                parseDouble(getField(fields, 12)),
                parseInteger(getField(fields, 13)),
                parseDouble(getField(fields, 14)),
                parseDouble(getField(fields, 15)),
                parseDouble(getField(fields, 16)),
                parseDouble(getField(fields, 17)),
                parseDouble(getField(fields, 18)),
                parseDouble(getField(fields, 19)),
                parseInteger(getField(fields, 20)),
                parseInteger(getField(fields, 21)),
                parseInteger(getField(fields, 22)),
                parseInteger(getField(fields, 23)),
                getField(fields, 24),
                getField(fields, 25),
                getField(fields, 26),
                getField(fields, 27),
                getField(fields, 28),
                getField(fields, 29),
                getField(fields, 30),
                getField(fields, 31),
                parseDouble(getField(fields, 32))
        );
    }

    private String getField(List<String> fields, int index) {
        if (index < 0 || index >= fields.size()) {
            return null;
        }
        String raw = fields.get(index);
        if (raw == null) {
            return null;
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty() || "null".equalsIgnoreCase(trimmed) || "[null]".equalsIgnoreCase(trimmed)) {
            return null;
        }
        return trimmed;
    }

    private Integer parseInteger(String value) {
        if (value == null) {
            return null;
        }
        try {
            if (value.contains(".")) {
                return (int) Double.parseDouble(value);
            }
            return Integer.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Double parseDouble(String value) {
        if (value == null) {
            return null;
        }
        try {
            return Double.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Boolean parseBoolean(String value) {
        if (value == null) {
            return null;
        }
        if ("true".equalsIgnoreCase(value) || "1".equals(value)) {
            return Boolean.TRUE;
        }
        if ("false".equalsIgnoreCase(value) || "0".equals(value)) {
            return Boolean.FALSE;
        }
        return null;
    }
}