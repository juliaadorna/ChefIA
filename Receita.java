
import java.util.ArrayList;
import java.util.List;

public class Receita {
    private String nome;
    private int tempoPreparo; // em minutos
    private List<Ingrediente> ingredientes; // Composição
    private String modoPreparo;

    public Receita(String nome, int tempo, String preparo) {
        this.nome = nome;
        this.tempoPreparo = tempo;
        this.modoPreparo = preparo;
        this.ingredientes = new ArrayList<>();
    }

    public void adicionarIngrediente(Ingrediente ing) {
        this.ingredientes.add(ing);
    }

    public String getDetalhes() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(nome).append(" (" + tempoPreparo + " min) ===\n");
        sb.append("Ingredientes:\n");
        for(Ingrediente i : ingredientes) {
            sb.append(" - ").append(i.toString()).append("\n");
        }
        sb.append("Preparo: ").append(modoPreparo).append("\n");
        return sb.toString();
    }
}