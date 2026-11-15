package ht.fds.mbds.ayoubfariat.tp2;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

/** Outils météo Open-Meteo : géocodage d'une ville et prévisions de précipitations. */
public class MeteoTool {
    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final int SEUIL_PLUIE = 40;

    @Tool("Recherche les coordonnées géographiques d'une ville à partir de son nom anglais. Retourne la latitude, la longitude et le fuseau horaire. Utilise cet outil avant les prévisions météo lorsqu'un nom de ville est fourni.")
    public String geolocaliser(@P("Nom de ville en anglais, éventuellement suivi du pays, par exemple Paris ou Rabat,Morocco") String ville) {
        try {
            String[] morceaux = ville.split(",", 2);
            String name = morceaux[0].trim();
            String paysDemande = morceaux.length == 2 ? morceaux[1].trim() : "";
            String url = "https://geocoding-api.open-meteo.com/v1/search?name="
                    + URLEncoder.encode(name, StandardCharsets.UTF_8) + "&count=10&language=en&format=json";
            JsonNode results = getJson(url).path("results");
            if (!results.isArray() || results.isEmpty()) return "Aucune coordonnée trouvée pour " + ville;

            JsonNode selected = results.get(0);
            if (!paysDemande.isBlank()) {
                for (JsonNode candidate : results) {
                    String country = candidate.path("country").asText("");
                    String countryCode = candidate.path("country_code").asText("");
                    if (country.equalsIgnoreCase(paysDemande) || countryCode.equalsIgnoreCase(paysDemande)) {
                        selected = candidate;
                        break;
                    }
                }
            }
            return "Ville : " + selected.path("name").asText() + ", pays : " + selected.path("country").asText()
                    + ", latitude : " + selected.path("latitude").asDouble()
                    + ", longitude : " + selected.path("longitude").asDouble()
                    + ", fuseau horaire : " + selected.path("timezone").asText();
        } catch (Exception e) {
            throw new IllegalStateException("Erreur pendant le géocodage Open-Meteo", e);
        }
    }

    @Tool("Retourne les probabilités maximales de précipitations pour les prochains jours à partir de la latitude et longitude. Utilise les résultats pour conseiller si un parapluie est nécessaire.")
    public String previsionsPluie(
            @P("Latitude du lieu") double latitude,
            @P("Longitude du lieu") double longitude,
            @P("Nombre de jours à prévoir, entre 1 et 7") int nombreJours) {
        try {
            int jours = Math.max(1, Math.min(nombreJours, 7));
            String url = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude
                    + "&longitude=" + longitude
                    + "&daily=precipitation_probability_max&forecast_days=" + jours + "&timezone=auto";
            JsonNode root = getJson(url).path("daily");
            JsonNode dates = root.path("time");
            JsonNode probabilities = root.path("precipitation_probability_max");
            if (!dates.isArray() || !probabilities.isArray() || dates.isEmpty()) return "Prévisions indisponibles.";
            StringBuilder result = new StringBuilder("Prévisions de précipitations :\n");
            boolean rainExpected = false;
            int max = 0;
            for (int i = 0; i < Math.min(dates.size(), probabilities.size()); i++) {
                int probability = probabilities.get(i).asInt();
                max = Math.max(max, probability);
                rainExpected |= probability >= SEUIL_PLUIE;
                result.append(dates.get(i).asText()).append(" : ").append(probability).append(" %\n");
            }
            result.append("Probabilité maximale : ").append(max).append(" %. ");
            result.append(rainExpected ? "Conseil : prendre un parapluie." : "Conseil : parapluie probablement inutile.");
            return result.toString();
        } catch (Exception e) {
            throw new IllegalStateException("Erreur pendant l'appel Open-Meteo", e);
        }
    }

    public boolean isPluiePrevue(double latitude, double longitude, int jours) {
        return previsionsPluie(latitude, longitude, jours).contains("prendre un parapluie");
    }

    private static JsonNode getJson(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(20)).GET().build();
        HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IllegalStateException("Open-Meteo HTTP " + response.statusCode());
        }
        return JSON.readTree(response.body());
    }
}
