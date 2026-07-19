package masterline;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Representa um
 * cliente (loja/supermercado) no sistema.
 *
 * @author MasterLine
 * @version 1.0
 */
public class Cliente {

    // ── Atributos ──────────────────────────────────────────
    private int id;
    private String nome;
    private String cidade;
    private String estado;
    private String contato;

    // ── Construtores ───────────────────────────────────────
    public Cliente() {
    }

    public Cliente(String nome, String cidade, String estado, String contato) {
        this.nome = nome;
        this.cidade = cidade;
        this.estado = estado;
        this.contato = contato;
    }

    public Cliente(int id, String nome, String cidade, String estado, String contato) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.estado = estado;
        this.contato = contato;
    }

    // ── Getters ────────────────────────────────────────────
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public String getContato() {
        return contato;
    }

    // ── Setters ────────────────────────────────────────────
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    // ── toString ───────────────────────────────────────────
    @Override
    public String toString() {
        return nome + " — " + cidade + "/" + estado;
    }
}
