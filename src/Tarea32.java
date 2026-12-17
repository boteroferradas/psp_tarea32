import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Scanner;


public class Tarea32 {

    record Resultado(double mediaMs, int caracteres) {}

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4))
                .build();

        System.out.println("Introduce la primera URL: (ej. https://example.com)");
        String url1 = teclado.nextLine().trim();

        System.out.println("Introduce la segunda URL: (ej. https://example.com)");
        String url2 = teclado.nextLine().trim();

        System.out.println("Probando " + url1 + "...");
        Resultado res1 = analizarUrl(cliente, url1, 3);

        System.out.println("Probando " + url2 + "...");
        Resultado res2 = analizarUrl(cliente, url2, 3);

        if (res1 != null && res2 != null) {
            if (res1.mediaMs() < res2.mediaMs()) {
                System.out.println("La web más rapida ha sido: " + url1 + " con una media de " + res1.mediaMs() + " ms");

            } else if (res2.mediaMs() < res1.mediaMs()) {
                System.out.println("La web más rapida ha sido: " + url1 + " con una media de " + res1.mediaMs() + " ms");
            }

            if (res1.caracteres() > res2.caracteres()) {
                System.out.println("La web con mas contenido ha sido: " + url1 + " con " + res1.caracteres() + " caracteres");
            } else {
                System.out.println("La web con mas contenido ha sido: " + url2 + " con " + res2.caracteres() + " caracteres");
            }
    } else if (res1 != null) {
            System.out.println("La unica web accesible fue: " + url1);
            System.out.println("Tiene una media de " + res1.mediaMs() + "ms");
            System.out.println("Tiene un contenido de " + res1.caracteres() + " caracteres");
    } else if (res2 != null) {
            System.out.println("la unica web accesible fue: " + url2);
            System.out.println("Tiene una media de " + res2.mediaMs() + "ms");
            System.out.println("Tiene un contenido de " + res2.caracteres() + " caracteres");
    } else {
            System.out.println("Ninguna de las dos web pudo se comprobada");
        }
    }

    private static Resultado analizarUrl(HttpClient cliente, String url, int intentos) {
        try {
            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .timeout(Duration.ofSeconds(4))
                    .GET()
                    .build();

            long sumaTotalNs = 0;
            int caracteres = 0;

            for (int i = 1; i <= intentos; i++) {
                long inicio = System.nanoTime();
                HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
                long duracionNs = System.nanoTime() - inicio;

                caracteres = respuesta.body().length();
                sumaTotalNs += duracionNs;
            }

            double mediaMs = (sumaTotalNs / 1000000.0) / intentos;
            return new Resultado(mediaMs, caracteres);

        } catch (IllegalArgumentException e) {
            System.err.println("La URL introducida no es válida. Asegurate de incluir http:// o https://");
        } catch (HttpTimeoutException e) {
            System.err.println("Se agotó el tiempo de espera del servidor");
        } catch (IOException e) {
            System.err.println("Error de red: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Petición interrumpida");
        }
        return null;
    }
}