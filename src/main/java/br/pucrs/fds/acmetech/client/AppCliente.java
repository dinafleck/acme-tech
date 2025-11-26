package br.pucrs.fds.acmetech.client;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Cliente simples em linha de comando que consome os endpoints de Venda da API local.
 *
 * Ajuste a URL_SERVIDOR quando necessário (ex.: Codespaces URL pública).
 */
public class AppCliente {

    private static final String URL_SERVIDOR = "http://localhost:8080";
    private static final String ENDPOINT_VENDAS = "/acmetech/venda";
    private static final String ENDPOINT_VENDA_NUM = "/acmetech/venda/"; // + num
    private static final String ENDPOINT_CALCULAR = "/acmetech/venda/%d/%d/valor"; // tecnologiaId, compradorId

    private final Scanner entrada = new Scanner(System.in);
    private final HttpClient http = HttpClient.newHttpClient();

    public static void main(String[] args) {
        new AppCliente().executar();
    }

    public void executar() {
        listarVendas();
        cadastrarVenda();
        listarVendas();
        buscarVendaPorNum();
        calcularValor();
    }

    public void listarVendas() {
        System.out.println("==============================");
        System.out.println("Listando vendas (GET " + URL_SERVIDOR + ENDPOINT_VENDAS + ")");

        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create(URL_SERVIDOR + ENDPOINT_VENDAS))
                    .GET()
                    .build();

            HttpResponse<InputStream> resp = http.send(req, HttpResponse.BodyHandlers.ofInputStream());
            System.out.println("HTTP status: " + resp.statusCode());

            List<VendaClientModel> vendas = VendaUtils.toList(resp.body());
            System.out.println("Vendas encontradas: " + vendas.size());
            vendas.forEach(System.out::println);

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void buscarVendaPorNum() {
        System.out.println("==============================");
        System.out.print("Digite o número da venda a buscar: ");
        String numStr = entrada.nextLine();
        if (numStr.isBlank()) return;
        long num = Long.parseLong(numStr.trim());

        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create(URL_SERVIDOR + ENDPOINT_VENDA_NUM + num))
                    .GET().build();

            HttpResponse<InputStream> resp = http.send(req, HttpResponse.BodyHandlers.ofInputStream());
            System.out.println("HTTP status: " + resp.statusCode());

            VendaClientModel v = VendaUtils.toObject(resp.body());
            System.out.println("Venda: " + v);

        } catch (Exception e) {
            System.out.println("Venda não encontrada ou erro: " + e.getMessage());
        }
    }

    public void cadastrarVenda() {
        System.out.println("==============================");
        System.out.println("Cadastrar venda (POST " + URL_SERVIDOR + ENDPOINT_VENDAS + ")");

        // Exemplo simples: pede dados mínimos e envia JSON
        System.out.print("Número (num): ");
        long num = Long.parseLong(entrada.nextLine().trim());
        System.out.print("Cod comprador: ");
        long codComprador = Long.parseLong(entrada.nextLine().trim());
        System.out.print("Tecnologia id: ");
        long tecnologiaId = Long.parseLong(entrada.nextLine().trim());
        System.out.print("Data (YYYY-MM-DD) ou vazio para hoje: ");
        String dataStr = entrada.nextLine().trim();
        LocalDate data = dataStr.isBlank() ? LocalDate.now() : LocalDate.parse(dataStr);

        VendaClientModel venda = new VendaClientModel();
        venda.setNum(num);
        venda.setCodComprador(codComprador);
        venda.setTecnologiaId(tecnologiaId);
        venda.setData(data);

        try {
            String json = VendaUtils.toJson(venda);
            HttpRequest.BodyPublisher body = HttpRequest.BodyPublishers.ofString(json);

            HttpRequest req = HttpRequest.newBuilder(URI.create(URL_SERVIDOR + ENDPOINT_VENDAS))
                    .POST(body)
                    .header("Content-Type", "application/json")
                    .build();

            HttpResponse<Void> resp = http.send(req, HttpResponse.BodyHandlers.discarding());
            System.out.println("HTTP status: " + resp.statusCode());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void calcularValor() {
        System.out.println("==============================");
        System.out.println("Calcular valor final (GET /acmetech/venda/{tecnologiaId}/{compradorId}/valor)");
        System.out.print("TecnologiaId: ");
        long tech = Long.parseLong(entrada.nextLine().trim());
        System.out.print("CompradorId: ");
        long comp = Long.parseLong(entrada.nextLine().trim());

        try {
            String path = String.format(ENDPOINT_CALCULAR, tech, comp);
            HttpRequest req = HttpRequest.newBuilder(URI.create(URL_SERVIDOR + path))
                    .GET().build();

            HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.println("HTTP status: " + resp.statusCode());
            System.out.println("Valor calculado: " + resp.body());

        } catch (Exception e) {
            System.out.println("Erro ao calcular valor: " + e.getMessage());
        }
    }
}
