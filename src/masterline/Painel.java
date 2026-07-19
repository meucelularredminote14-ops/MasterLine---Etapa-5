package masterline;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Representa um
 * painel elétrico de linha vinculado a um cliente.
 *
 * @author MasterLine
 * @version 1.0
 */
public class Painel {

    // ── Atributos ──────────────────────────────────────────
    private int id;
    private String nome;
    private int tensao;               // 220 ou 380 (Volts)
    private double potResfriados;        // Potência total dos resfriados (W)
    private int qtdPontosResfriados;  // Quantidade de pontos resfriados
    private double potCongelados;        // Potência total dos congelados (W)
    private int qtdCamarasCongelados; // Quantidade de câmaras congeladas
    private double potCasaMaquinas;      // Potência da casa de máquinas (W)
    private String tipoControlador;      // "Copeland" ou "Carel"
    private boolean usaXweb;              // true = utiliza módulo XWEB
    private String disjTrifasico;        // Disjuntor trifásico selecionado (ex: "C20")
    private int idCliente;            // Chave estrangeira do cliente
    private String observacoes;
    private double correntePorCamaraManual; // permite ajuste manual pelo tecnico
    private String dataCriacao;             // criar data de cadastro formato dd/MM/yyyy

    // ── Construtores ───────────────────────────────────────
    public Painel() {
    }

    public Painel(String nome, int tensao,
            double potResfriados, int qtdPontosResfriados,
            double potCongelados, int qtdCamarasCongelados,
            double potCasaMaquinas,
            String tipoControlador, boolean usaXweb,
            String disjTrifasico, int idCliente) {
        this.nome = nome;
        this.tensao = tensao;
        this.potResfriados = potResfriados;
        this.qtdPontosResfriados = qtdPontosResfriados;
        this.potCongelados = potCongelados;
        this.qtdCamarasCongelados = qtdCamarasCongelados;
        this.potCasaMaquinas = potCasaMaquinas;
        this.tipoControlador = tipoControlador;
        this.usaXweb = usaXweb;
        this.disjTrifasico = disjTrifasico;
        this.idCliente = idCliente;
    }

    // ── Método de negócio ──────────────────────────────────
    /**
     * Calcula a potência total do painel somando todas as cargas.
     *
     * @return soma de resfriados + congelados + casa de máquinas em Watts
     */
    public double calcularPotenciaTotal() {
        return potResfriados + potCongelados + potCasaMaquinas;
    }

    // ── Getters ────────────────────────────────────────────
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getTensao() {
        return tensao;
    }

    public double getPotResfriados() {
        return potResfriados;
    }

    public int getQtdPontosResfriados() {
        return qtdPontosResfriados;
    }

    public double getPotCongelados() {
        return potCongelados;
    }

    public int getQtdCamarasCongelados() {
        return qtdCamarasCongelados;
    }

    public double getPotCasaMaquinas() {
        return potCasaMaquinas;
    }

    public String getTipoControlador() {
        return tipoControlador;
    }

    public boolean isUsaXweb() {
        return usaXweb;
    }

    public String getDisjTrifasico() {
        return disjTrifasico;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public double getCorrentePorCamaraManual() {
        return correntePorCamaraManual;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    // ── Setters ────────────────────────────────────────────
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTensao(int tensao) {
        this.tensao = tensao;
    }

    public void setPotResfriados(double v) {
        this.potResfriados = v;
    }

    public void setQtdPontosResfriados(int v) {
        this.qtdPontosResfriados = v;
    }

    public void setPotCongelados(double v) {
        this.potCongelados = v;
    }

    public void setQtdCamarasCongelados(int v) {
        this.qtdCamarasCongelados = v;
    }

    public void setPotCasaMaquinas(double v) {
        this.potCasaMaquinas = v;
    }

    public void setTipoControlador(String tipoControlador) {
        this.tipoControlador = tipoControlador;
    }

    public void setUsaXweb(boolean usaXweb) {
        this.usaXweb = usaXweb;
    }

    public void setDisjTrifasico(String disjTrifasico) {
        this.disjTrifasico = disjTrifasico;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public void setCorrentePorCamaraManual(double v) {
        this.correntePorCamaraManual = v;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    // ── toString ───────────────────────────────────────────
    @Override
    public String toString() {
        return nome + " — " + tensao + "V — Cliente ID: " + idCliente;
    }
}
