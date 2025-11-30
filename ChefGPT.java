import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.io.FileInputStream;
import java.util.Properties;
import java.util.List;
import java.util.ArrayList;

public class ChefGPT extends Sugestor {
    
    private String apiKey;
    private String apiUrl; 

    public ChefGPT() {
        carregarConfiguracoes();
    }

    private void carregarConfiguracoes() {
        Properties prop = new Properties();
        try (FileInputStream input = new FileInputStream("C:/Users/juuli/Downloads/ChefiA/config.properties")) {
            prop.load(input);
            // .trim() remove espaços perigosos
            this.apiKey = prop.getProperty("api_key").trim();
            this.apiUrl = prop.getProperty("url_api").trim() + this.apiKey; 
        } catch (Exception e) {
            System.out.println("Erro ao ler config: " + e.getMessage());
        }
        
        System.out.println("API KEY LIDA: " + this.apiKey);
        System.out.println("URL LIDA: " + this.apiUrl);

    }

    // Função auxiliar para evitar que aspas quebrem o JSON (A CAUSA DO ERRO 400)
    private String limparTextoParaJson(String texto) {
        if (texto == null) return "";
        // Troca aspas duplas por aspas escapadas e remove quebras de linha
        return texto.replace("\"", "\\\"").replace("\n", " ").replace("\r", " ");
    }

    @Override
    public List<Receita> sugerirReceitas(List<Ingrediente> despensa) throws Exception {
        // 1. Montar Prompt Seguro
        StringBuilder ings = new StringBuilder();
        for (Ingrediente i : despensa) {
            ings.append(i.getNome()).append(", ");
        }
        
        String promptUsuario = "Sou um chef. Tenho: " + ings.toString() + 
            ". Crie 3 receitas simples (max 30min). " +
            "Responda EXATAMENTE neste formato cru: " +
            "NomeDaReceita#TempoEmMinutos#Ingrediente1,Ingrediente2#ModoDePreparo ||| ProximaReceita...";

        // Limpa o texto para não quebrar o JSON
        String promptSeguro = limparTextoParaJson(promptUsuario);

        // 2. Criar JSON Body Manualmente (Com segurança agora)
        String jsonBody = "{ \"contents\": [{ \"parts\": [{ \"text\": \"" + promptSeguro + "\" }] }] }";

        // 3. Enviar Requisição
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(this.apiUrl))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        System.out.println("Enviando pedido ao Chef AI...");
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 4. Tratamento de Erro Detalhado (O SEGREDO PARA DESCOBRIR O PROBLEMA)
        if (response.statusCode() != 200) {
            System.out.println("=== ERRO DA API (" + response.statusCode() + ") ===");
            System.out.println("O Google respondeu:");
            System.out.println(response.body()); // Imprime o motivo real do erro
            System.out.println("===============================");
            throw new Exception("Falha na API: " + response.statusCode());
        }

        // 5. Se deu certo, processa o texto
        return processarTextoPuro(response.body());
    }

    private List<Receita> processarTextoPuro(String jsonResponse) {
        List<Receita> listaReceitas = new ArrayList<>();
        try {
            // Extração manual do texto dentro do JSON gigante do Google
            int inicioTexto = jsonResponse.indexOf("\"text\": \"");
            if (inicioTexto == -1) return listaReceitas;
            
            String conteudoCru = jsonResponse.substring(inicioTexto + 9); 
            int fimTexto = conteudoCru.lastIndexOf("\"");
            if (fimTexto > 0) conteudoCru = conteudoCru.substring(0, fimTexto);
            
            // Limpa caracteres especiais do JSON
            conteudoCru = conteudoCru.replace("\\n", " ").replace("\\\"", "\"");

            String[] receitasTexto = conteudoCru.split("\\|\\|\\|");

            for (String rTexto : receitasTexto) {
                if (rTexto.trim().length() < 5) continue;

                String[] campos = rTexto.split("#");
                if (campos.length >= 4) {
                    String nome = campos[0].trim();
                    int tempo = 30;
                    try { tempo = Integer.parseInt(campos[1].trim().replaceAll("[^0-9]", "")); } catch(Exception e){}
                    
                    Receita novaReceita = new Receita(nome, tempo, campos[3].trim());
                    
                    for(String ing : campos[2].split(",")) {
                        novaReceita.adicionarIngrediente(new Ingrediente(ing.trim(), "a gosto"));
                    }
                    listaReceitas.add(novaReceita);
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler receita: " + e.getMessage());
        }
        return listaReceitas;
    }
}