package masterline;

import java.sql.*;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Classe de acesso
 * a dados para a entidade Resultado. Implementa as operações CRUD no banco de
 * dados MySQL.
 *
 * @author MasterLine
 * @version 1.0
 */
public class ResultadoDAO {

    private ConexaoBanco conexaoBanco;

    public ResultadoDAO(ConexaoBanco conexaoBanco) {
        this.conexaoBanco = conexaoBanco;
    }

    /**
     * Insere um novo resultado no banco de dados.
     *
     * @param resultado objeto Resultado a ser salvo
     */
    public void salvar(Resultado resultado) {
        String sql = "INSERT INTO resultado (corrente_total, corrente_camara, "
                + "disjuntor_geral, distribuicao, total_c10, total_idr, id_painel) "
                + "VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDouble(1, resultado.getCorrenteTotal());
            stmt.setDouble(2, resultado.getCorrentePorCamara());
            stmt.setString(3, resultado.getDisjuntorGeral());
            stmt.setString(4, resultado.getTipoDistribuicao());
            stmt.setInt(5, resultado.getTotalC10());
            stmt.setInt(6, resultado.getTotalIDR());
            stmt.setInt(7, resultado.getIdPainel());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    resultado.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("[ResultadoDAO] Erro ao salvar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    /**
     * Busca o resultado de um painel específico.
     *
     * @param idPainel identificador do painel
     * @return objeto Resultado ou null se não encontrado
     */
    public Resultado buscarPorPainel(int idPainel) {
        String sql = "SELECT * FROM resultado WHERE id_painel = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idPainel);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearResultado(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[ResultadoDAO] Erro ao buscar por painel: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return null;
    }

    /**
     * Remove um resultado do banco de dados pelo ID.
     *
     * @param id identificador do resultado a ser removido
     */
    public void excluir(int id) {
        String sql = "DELETE FROM resultado WHERE id = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[ResultadoDAO] Erro ao excluir: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    private Resultado mapearResultado(ResultSet rs) throws SQLException {
        Resultado r = new Resultado(
                rs.getDouble("corrente_total"),
                rs.getDouble("corrente_camara"),
                rs.getString("disjuntor_geral"),
                rs.getString("distribuicao"),
                rs.getInt("total_c10"),
                rs.getInt("total_idr")
        );
        r.setId(rs.getInt("id"));
        r.setIdPainel(rs.getInt("id_painel"));
        return r;
    }
}
