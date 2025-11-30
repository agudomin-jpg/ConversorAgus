package Calculos;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import com.google.gson.Gson;
import Modelos.ResultadoMonedas;

public class Conversor {

    private static final String API_KEY = "c74afa56cd5caf1230c5c52c";

    public double obtenerTasa(String origen, String destino) {
        try {
            String urlStr = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + origen;
            URL url = new URL(urlStr);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            InputStreamReader lector = new InputStreamReader(conexion.getInputStream());
            Gson gson = new Gson();
            ResultadoMonedas datos = gson.fromJson(lector, ResultadoMonedas.class);

            Map<String, Double> rates = datos.getConversion_rates();

            if (!rates.containsKey(destino)) {
                System.out.println("Moneda destino inexistente: " + destino);
                return 0;
            }

            return rates.get(destino);

        } catch (Exception e) {
            System.out.println("Error al conectar a la API: " + e.getMessage());
        }

        return 0;
    }
}
