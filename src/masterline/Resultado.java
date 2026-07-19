package masterline;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Armazena o
 * resultado completo do cálculo elétrico de um painel.
 *
 * @author MasterLine
 * @version 1.0
 */
public class Resultado {

    // ── Atributos ──────────────────────────────────────────
    private int id;
    private double correnteTotal;
    private double correntePorCamara;
    private String disjuntorGeral;
    private String tipoDistribuicao;
    private int totalC10;
    private int totalIDR;
    private int idPainel;

    // ── Construtores ───────────────────────────────────────
    public Resultado() {
    }

    public Resultado(double correnteTotal, double correntePorCamara,
            String disjuntorGeral, String tipoDistribuicao,
            int totalC10, int totalIDR) {
        this.correnteTotal = correnteTotal;
        this.correntePorCamara = correntePorCamara;
        this.disjuntorGeral = disjuntorGeral;
        this.tipoDistribuicao = tipoDistribuicao;
        this.totalC10 = totalC10;
        this.totalIDR = totalIDR;
    }

    // ── Getters ────────────────────────────────────────────
    public int getId() {
        return id;
    }

    public double getCorrenteTotal() {
        return correnteTotal;
    }

    public double getCorrentePorCamara() {
        return correntePorCamara;
    }

    public String getDisjuntorGeral() {
        return disjuntorGeral;
    }

    public String getTipoDistribuicao() {
        return tipoDistribuicao;
    }

    public int getTotalC10() {
        return totalC10;
    }

    public int getTotalIDR() {
        return totalIDR;
    }

    public int getIdPainel() {
        return idPainel;
    }

    // ── Setters ────────────────────────────────────────────
    public void setId(int id) {
        this.id = id;
    }

    public void setCorrenteTotal(double v) {
        this.correnteTotal = v;
    }

    public void setCorrentePorCamara(double v) {
        this.correntePorCamara = v;
    }

    public void setDisjuntorGeral(String v) {
        this.disjuntorGeral = v;
    }

    public void setTipoDistribuicao(String v) {
        this.tipoDistribuicao = v;
    }

    public void setTotalC10(int v) {
        this.totalC10 = v;
    }

    public void setTotalIDR(int v) {
        this.totalIDR = v;
    }

    public void setIdPainel(int idPainel) {
        this.idPainel = idPainel;
    }

    // ── toString ───────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
                "Corrente Total    : %.2f A%n"
                + "Corrente/Camera   : %.2f A%n"
                + "Disjuntor Geral   : %s%n"
                + "Distribuicao      : %s%n"
                + "Total Disj. C10   : %d pecas%n"
                + "Total IDR 25A     : %d pecas",
                correnteTotal, correntePorCamara,
                disjuntorGeral, tipoDistribuicao,
                totalC10, totalIDR
        );
    }
}
