package veterinaria;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Ponto de entrada do Sistema de Veterinária.
 * Interface de texto com menu interativo.
 */
public class Main {

    private static final Scanner sc  = new Scanner(System.in, "UTF-8");
    private static final AnimalDAO dao = new AnimalDAO();

    // Paleta de cores ANSI para terminal
    private static final String RESET  = "\u001B[0m";
    private static final String VERDE  = "\u001B[32m";
    private static final String AZUL   = "\u001B[34m";
    private static final String CIANO  = "\u001B[36m";
    private static final String AMARELO= "\u001B[33m";
    private static final String VERMELHO="\u001B[31m";
    private static final String NEGRITO= "\u001B[1m";

    public static void main(String[] args) {
        cabecalho();

        // Testa conexão antes de abrir o menu
        System.out.print("  Conectando ao banco de dados... ");
        if (!Conexao.testarConexao()) {
            System.out.println(VERMELHO + "FALHOU!" + RESET);
            System.out.println(VERMELHO
                + "  Verifique as configurações em Conexao.java e tente novamente."
                + RESET);
            return;
        }
        System.out.println(VERDE + "OK ✓" + RESET);

        int opcao = -1;
        do {
            exibirMenu();
            opcao = lerInt("  Escolha uma opção: ");

            switch (opcao) {
                case 1  -> cadastrarAnimal();
                case 2  -> listarAnimais();
                case 3  -> buscarAnimal();
                case 4  -> alterarAnimal();
                case 5  -> deletarAnimal();
                case 0  -> System.out.println("\n" + CIANO
                               + "  Até logo! 🐾" + RESET + "\n");
                default -> System.out.println(AMARELO
                               + "  Opção inválida. Tente novamente." + RESET);
            }
        } while (opcao != 0);

        sc.close();
    }

    // ═══════════════════════════════════════════════════════════
    //  MENU
    // ═══════════════════════════════════════════════════════════

    private static void cabecalho() {
        System.out.println();
        System.out.println(CIANO + NEGRITO
            + "  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║     🐾  SISTEMA DE VETERINÁRIA  🐾          ║");
        System.out.println("  ╚══════════════════════════════════════════════╝"
            + RESET);
    }

    private static void exibirMenu() {
        System.out.println("\n" + AZUL + NEGRITO + "  ── MENU PRINCIPAL ─────────────────────" + RESET);
        System.out.println("  " + VERDE + "1" + RESET + " ▸  Cadastrar novo animal");
        System.out.println("  " + VERDE + "2" + RESET + " ▸  Listar todos os animais");
        System.out.println("  " + VERDE + "3" + RESET + " ▸  Buscar animal");
        System.out.println("  " + VERDE + "4" + RESET + " ▸  Alterar dados do animal");
        System.out.println("  " + VERDE + "5" + RESET + " ▸  Deletar animal");
        System.out.println("  " + VERMELHO + "0" + RESET + " ▸  Sair");
        System.out.println(AZUL + "  ─────────────────────────────────────────" + RESET);
    }

    // ═══════════════════════════════════════════════════════════
    //  1. CADASTRAR
    // ═══════════════════════════════════════════════════════════

    private static void cadastrarAnimal() {
        System.out.println("\n" + NEGRITO + CIANO
            + "  ── CADASTRAR NOVO ANIMAL ────────────────" + RESET);

        String nome    = lerTexto("  Nome do animal     : ");
        String raca    = lerTexto("  Raça               : ");
        String cor     = lerTexto("  Cor                : ");

        System.out.println("  Tamanho (1-Pequeno / 2-Médio / 3-Grande): ");
        String tamanho = escolherOpcao(new String[]{"Pequeno", "Médio", "Grande"});

        double peso    = lerDouble("  Peso (kg)          : ");

        System.out.println("  Porte (1-Toy / 2-Miniatura / 3-Padrão / 4-Gigante): ");
        String porte   = escolherOpcao(new String[]{"Toy", "Miniatura", "Padrão", "Gigante"});

        boolean temEnfermidade = lerSimNao("  Possui enfermidade? (s/n): ");
        String enfermidade = null;
        String remedio     = null;

        if (temEnfermidade) {
            enfermidade = lerTexto("  Qual enfermidade?  : ");
            remedio     = lerTexto("  Qual remédio?      : ");
        }

        Animal animal = new Animal(nome, raca, cor, tamanho, peso, porte,
                                   temEnfermidade, enfermidade, remedio);

        if (dao.inserir(animal)) {
            System.out.println(VERDE + "\n  ✔  Animal cadastrado com sucesso! ID = "
                + animal.getId() + RESET);
            animal.exibir();
        } else {
            System.out.println(VERMELHO + "  ✖  Falha ao cadastrar o animal." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  2. LISTAR
    // ═══════════════════════════════════════════════════════════

    private static void listarAnimais() {
        System.out.println("\n" + NEGRITO + CIANO
            + "  ── LISTA DE ANIMAIS CADASTRADOS ─────────" + RESET);

        List<Animal> lista = dao.listarTodos();

        if (lista.isEmpty()) {
            System.out.println(AMARELO + "  Nenhum animal cadastrado." + RESET);
            return;
        }

        System.out.println("  " + AZUL
            + String.format("%-6s %-16s %-19s %-8s %s",
                "ID", "Nome", "Raça", "Peso", "Situação") + RESET);
        System.out.println("  " + "─".repeat(72));

        for (Animal a : lista) {
            System.out.println(a.resumo());
        }
        System.out.println("  " + "─".repeat(72));
        System.out.println("  Total: " + lista.size() + " animal(is).");
    }

    // ═══════════════════════════════════════════════════════════
    //  3. BUSCAR
    // ═══════════════════════════════════════════════════════════

    private static void buscarAnimal() {
        System.out.println("\n" + NEGRITO + CIANO
            + "  ── BUSCAR ANIMAL ───────────────────────" + RESET);
        System.out.println("  1  ▸  Buscar por ID");
        System.out.println("  2  ▸  Buscar por nome");

        int modo = lerInt("  Opção: ");

        if (modo == 1) {
            int id = lerInt("  ID do animal: ");
            Animal a = dao.buscarPorId(id);
            if (a != null) {
                a.exibir();
            } else {
                System.out.println(AMARELO + "  Animal com ID " + id + " não encontrado." + RESET);
            }

        } else if (modo == 2) {
            String nome = lerTexto("  Nome (ou parte dele): ");
            List<Animal> lista = dao.buscarPorNome(nome);
            if (lista.isEmpty()) {
                System.out.println(AMARELO + "  Nenhum animal encontrado com '"
                    + nome + "'." + RESET);
            } else {
                System.out.println(VERDE + "  " + lista.size()
                    + " resultado(s) encontrado(s):" + RESET);
                for (Animal a : lista) {
                    a.exibir();
                }
            }
        } else {
            System.out.println(AMARELO + "  Opção inválida." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  4. ALTERAR
    // ═══════════════════════════════════════════════════════════

    private static void alterarAnimal() {
        System.out.println("\n" + NEGRITO + CIANO
            + "  ── ALTERAR ANIMAL ──────────────────────" + RESET);

        int id = lerInt("  ID do animal a alterar: ");
        Animal animal = dao.buscarPorId(id);

        if (animal == null) {
            System.out.println(AMARELO + "  Animal com ID " + id
                + " não encontrado." + RESET);
            return;
        }

        System.out.println(VERDE + "  Animal encontrado:" + RESET);
        animal.exibir();
        System.out.println("  " + AMARELO
            + "(Pressione ENTER para manter o valor atual)" + RESET);

        String nome = lerTextoOpcional("  Nome (" + animal.getNome() + "): ");
        if (!nome.isBlank()) animal.setNome(nome);

        String raca = lerTextoOpcional("  Raça (" + animal.getRaca() + "): ");
        if (!raca.isBlank()) animal.setRaca(raca);

        String cor = lerTextoOpcional("  Cor (" + animal.getCor() + "): ");
        if (!cor.isBlank()) animal.setCor(cor);

        System.out.println("  Tamanho atual: " + animal.getTamanho()
            + " | Novo (1-Pequeno / 2-Médio / 3-Grande / ENTER=manter): ");
        String tamanhoStr = sc.nextLine().trim();
        if (!tamanhoStr.isBlank()) {
            try {
                int t = Integer.parseInt(tamanhoStr);
                String[] tamanhos = {"Pequeno", "Médio", "Grande"};
                if (t >= 1 && t <= 3) animal.setTamanho(tamanhos[t - 1]);
            } catch (NumberFormatException ignored) {}
        }

        String pesoStr = lerTextoOpcional("  Peso (" + animal.getPeso() + " kg): ");
        if (!pesoStr.isBlank()) {
            try {
                animal.setPeso(Double.parseDouble(pesoStr.replace(",", ".")));
            } catch (NumberFormatException ignored) {}
        }

        System.out.println("  Porte atual: " + animal.getPorte()
            + " | Novo (1-Toy / 2-Miniatura / 3-Padrão / 4-Gigante / ENTER=manter): ");
        String porteStr = sc.nextLine().trim();
        if (!porteStr.isBlank()) {
            try {
                int p = Integer.parseInt(porteStr);
                String[] portes = {"Toy", "Miniatura", "Padrão", "Gigante"};
                if (p >= 1 && p <= 4) animal.setPorte(portes[p - 1]);
            } catch (NumberFormatException ignored) {}
        }

        System.out.print("  Possui enfermidade? (s/n / ENTER=manter ["
            + (animal.isTemEnfermidade() ? "sim" : "não") + "]): ");
        String enf = sc.nextLine().trim().toLowerCase();
        if (enf.equals("s") || enf.equals("n")) {
            boolean tem = enf.equals("s");
            animal.setTemEnfermidade(tem);
            if (tem) {
                String enfNome = lerTextoOpcional(
                    "  Enfermidade (" + (animal.getEnfermidade() != null
                        ? animal.getEnfermidade() : "—") + "): ");
                if (!enfNome.isBlank()) animal.setEnfermidade(enfNome);

                String rem = lerTextoOpcional(
                    "  Remédio (" + (animal.getRemedio() != null
                        ? animal.getRemedio() : "—") + "): ");
                if (!rem.isBlank()) animal.setRemedio(rem);
            } else {
                animal.setEnfermidade(null);
                animal.setRemedio(null);
            }
        }

        if (dao.alterar(animal)) {
            System.out.println(VERDE + "\n  ✔  Animal atualizado com sucesso!" + RESET);
            dao.buscarPorId(id).exibir();
        } else {
            System.out.println(VERMELHO + "  ✖  Falha ao atualizar." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  5. DELETAR
    // ═══════════════════════════════════════════════════════════

    private static void deletarAnimal() {
        System.out.println("\n" + NEGRITO + CIANO
            + "  ── DELETAR ANIMAL ──────────────────────" + RESET);

        int id = lerInt("  ID do animal a deletar: ");
        Animal animal = dao.buscarPorId(id);

        if (animal == null) {
            System.out.println(AMARELO + "  Animal com ID " + id
                + " não encontrado." + RESET);
            return;
        }

        animal.exibir();
        boolean confirma = lerSimNao(VERMELHO
            + "  ⚠  Tem certeza que deseja deletar " + animal.getNome()
            + "? (s/n): " + RESET);

        if (!confirma) {
            System.out.println("  Operação cancelada.");
            return;
        }

        if (dao.deletar(id)) {
            System.out.println(VERDE + "  ✔  " + animal.getNome()
                + " removido com sucesso!" + RESET);
        } else {
            System.out.println(VERMELHO + "  ✖  Falha ao deletar." + RESET);
        }
    }

    // ═══════════════════════════════════════════════════════════
    //  UTILITÁRIOS DE LEITURA
    // ═══════════════════════════════════════════════════════════

    private static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = sc.nextInt();
                sc.nextLine(); // consome newline
                return v;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println(VERMELHO
                    + "  Por favor, digite um número inteiro." + RESET);
            }
        }
    }

    private static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linha = sc.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.println(VERMELHO
                    + "  Por favor, digite um número válido (ex: 5.20)." + RESET);
            }
        }
    }

    private static String lerTexto(String prompt) {
        while (true) {
            System.out.print(prompt);
            String v = sc.nextLine().trim();
            if (!v.isBlank()) return v;
            System.out.println(VERMELHO + "  Campo obrigatório." + RESET);
        }
    }

    private static String lerTextoOpcional(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static boolean lerSimNao(String prompt) {
        while (true) {
            System.out.print(prompt);
            String v = sc.nextLine().trim().toLowerCase();
            if (v.equals("s")) return true;
            if (v.equals("n")) return false;
            System.out.println(AMARELO + "  Digite 's' para sim ou 'n' para não." + RESET);
        }
    }

    /** Exibe opções numeradas e retorna a escolhida. */
    private static String escolherOpcao(String[] opcoes) {
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println("    " + (i + 1) + " ▸ " + opcoes[i]);
        }
        while (true) {
            int escolha = lerInt("  Escolha (1-" + opcoes.length + "): ");
            if (escolha >= 1 && escolha <= opcoes.length) {
                return opcoes[escolha - 1];
            }
            System.out.println(AMARELO + "  Opção inválida." + RESET);
        }
    }
}
