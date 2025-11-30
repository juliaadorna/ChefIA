
import java.util.List;

public abstract class Sugestor {
    // Método abstrato (Polimorfismo: cada classe filha implementa como quiser)
    public abstract List<Receita> sugerirReceitas(List<Ingrediente> despensa) throws Exception;
    
    // Método concreto comum (Leitura de configuração segura)
    protected String lerChaveApi() {
        // Lógica simples para ler o arquivo config.properties
        // No BlueJ, implementaremos leitura de arquivo aqui
        return "Logica de leitura aqui"; 
    }
}