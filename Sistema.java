import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Ingrediente> minhaDespensa = new ArrayList<>();
        
        System.out.println("=== CHEF AI - BLUEJ EDITION ===");
        
        while(true) {
            System.out.println("\n1. Adicionar Ingrediente");
            System.out.println("2. Buscar Receitas");
            System.out.println("3. Sair");
            System.out.println("Opção: ");
            
            // --- MUDANÇA AQUI: JEITO BLINDADO DE LER NÚMERO ---
            String opcaoTexto = scanner.nextLine(); 
            int opcao = 0;
            
            try {
                opcao = Integer.parseInt(opcaoTexto);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite apenas o número (ex: 1).");
                continue; // Volta para o início do loop
            }
            // --------------------------------------------------

            if (opcao == 1) {
                System.out.println("Nome do ingrediente: ");
                String nome = scanner.nextLine();
                
                System.out.println("Quantidade (ex: 2 un): ");
                String qtd = scanner.nextLine();
                
                minhaDespensa.add(new Ingrediente(nome, qtd));
                System.out.println("Ingrediente adicionado!");
            } 
            else if (opcao == 2) {
                if (minhaDespensa.isEmpty()) {
                    System.out.println("Sua despensa está vazia! Adicione algo antes.");
                    continue;
                }

                System.out.println("Consultando o Chef...");
                Sugestor chef = new ChefGPT(); 
                try {
                    List<Receita> sugestoes = chef.sugerirReceitas(minhaDespensa);
                    
                    if (sugestoes.isEmpty()) {
                        System.out.println("O Chef não conseguiu gerar receitas agora.");
                    } else {
                        for (Receita r : sugestoes) {
                            System.out.println(r.getDetalhes());
                            System.out.println("-------------------------");
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Erro na conexão: " + e.getMessage());
                    e.printStackTrace();
                }
            } 
            else if (opcao == 3) {
                System.out.println("Saindo... Bom apetite!");
                break;
            }
            else {
                System.out.println("Opção inválida.");
            }
        }
    }
}