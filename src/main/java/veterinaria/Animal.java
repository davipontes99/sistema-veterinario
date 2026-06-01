package veterinaria;

/**
 * Modelo que representa um animal cadastrado na veterinária.
 */
public class Animal {

    private int     id;
    private String  nome;
    private String  raca;
    private String  cor;
    private String  tamanho;        // Pequeno / Médio / Grande
    private double  peso;           // em kg
    private String  porte;          // Toy / Miniatura / Padrão / Gigante
    private boolean temEnfermidade;
    private String  enfermidade;    // null se saudável
    private String  remedio;        // null se saudável
    private String  dataCadastro;

    // ── Construtores ──────────────────────────────────────────────

    public Animal() {}

    /** Construtor para INSERT (sem id nem dataCadastro). */
    public Animal(String nome, String raca, String cor, String tamanho,
                  double peso, String porte,
                  boolean temEnfermidade, String enfermidade, String remedio) {
        this.nome            = nome;
        this.raca            = raca;
        this.cor             = cor;
        this.tamanho         = tamanho;
        this.peso            = peso;
        this.porte           = porte;
        this.temEnfermidade  = temEnfermidade;
        this.enfermidade     = enfermidade;
        this.remedio         = remedio;
    }

    // ── Getters e Setters ─────────────────────────────────────────

    public int getId()                        { return id; }
    public void setId(int id)                 { this.id = id; }

    public String getNome()                   { return nome; }
    public void setNome(String nome)          { this.nome = nome; }

    public String getRaca()                   { return raca; }
    public void setRaca(String raca)          { this.raca = raca; }

    public String getCor()                    { return cor; }
    public void setCor(String cor)            { this.cor = cor; }

    public String getTamanho()                { return tamanho; }
    public void setTamanho(String tamanho)    { this.tamanho = tamanho; }

    public double getPeso()                   { return peso; }
    public void setPeso(double peso)          { this.peso = peso; }

    public String getPorte()                  { return porte; }
    public void setPorte(String porte)        { this.porte = porte; }

    public boolean isTemEnfermidade()                       { return temEnfermidade; }
    public void setTemEnfermidade(boolean temEnfermidade)   { this.temEnfermidade = temEnfermidade; }

    public String getEnfermidade()                          { return enfermidade; }
    public void setEnfermidade(String enfermidade)          { this.enfermidade = enfermidade; }

    public String getRemedio()                              { return remedio; }
    public void setRemedio(String remedio)                  { this.remedio = remedio; }

    public String getDataCadastro()                         { return dataCadastro; }
    public void setDataCadastro(String dataCadastro)        { this.dataCadastro = dataCadastro; }

    // ── Exibição formatada ────────────────────────────────────────

    public void exibir() {
        String linha = "─".repeat(55);
        System.out.println("\n" + linha);
        System.out.printf("  🐾  %s  (ID: %d)%n", nome.toUpperCase(), id);
        System.out.println(linha);
        System.out.printf("  %-16s: %s%n",  "Raça",     raca);
        System.out.printf("  %-16s: %s%n",  "Cor",      cor);
        System.out.printf("  %-16s: %s%n",  "Tamanho",  tamanho);
        System.out.printf("  %-16s: %.2f kg%n", "Peso", peso);
        System.out.printf("  %-16s: %s%n",  "Porte",    porte);
        if (temEnfermidade) {
            System.out.printf("  %-16s: ⚠️  %s%n", "Enfermidade",
                              enfermidade != null ? enfermidade : "—");
            System.out.printf("  %-16s: 💊 %s%n", "Remédio",
                              remedio != null ? remedio : "—");
        } else {
            System.out.printf("  %-16s: ✅ Saudável%n", "Saúde");
        }
        if (dataCadastro != null) {
            System.out.printf("  %-16s: %s%n", "Cadastrado em", dataCadastro);
        }
        System.out.println(linha);
    }

    /** Resumo de uma linha para listagens. */
    public String resumo() {
        return String.format("  [%3d] %-15s | %-18s | %5.1f kg | %s",
                id, nome, raca, peso,
                temEnfermidade ? "⚠️  " + (enfermidade != null ? enfermidade : "?") : "✅ Saudável");
    }

    @Override
    public String toString() {
        return String.format("Animal{id=%d, nome='%s', raca='%s'}", id, nome, raca);
    }
}
