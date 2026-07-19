package masterline;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Classe de acesso
 * a dados para a entidade Painel. Implementa as operações CRUD no banco de
 * dados MySQL.
 *
 * @author MasterLine
 * @version 1.0
 */
public class PainelDAO {

    private ConexaoBanco conexaoBanco;

    public PainelDAO(ConexaoBanco conexaoBanco) {
        this.conexaoBanco = conexaoBanco;
    }

    /**
     * Insere um novo painel no banco de dados.
     *
     * @param painel objeto Painel a ser salvo
     */
    public void salvar(Painel painel) {
        String sql = "INSERT INTO painel (nome, tensao, pot_resfriados, qtd_pontos_resf, "
                + "pot_congelados, qtd_camaras_cong, pot_casa_maquinas, tipo_controlador, "
                + "usa_xweb, disj_trifasico, observacoes, corrente_camara_manual, id_cliente) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, painel.getNome());
            stmt.setInt(2, painel.getTensao());
            stmt.setDouble(3, painel.getPotResfriados());
            stmt.setInt(4, painel.getQtdPontosResfriados());
            stmt.setDouble(5, painel.getPotCongelados());
            stmt.setInt(6, painel.getQtdCamarasCongelados());
            stmt.setDouble(7, painel.getPotCasaMaquinas());
            stmt.setString(8, painel.getTipoControlador());
            stmt.setBoolean(9, painel.isUsaXweb());
            stmt.setString(10, painel.getDisjTrifasico());
            stmt.setString(11, painel.getObservacoes());
            stmt.setDouble(12, painel.getCorrentePorCamaraManual());
            stmt.setInt(13, painel.getIdCliente());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    painel.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao salvar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    /**
     * Retorna todos os painéis cadastrados no banco.
     *
     * @return lista de painéis
     */
    public List<Painel> buscarTodos() {
        List<Painel> lista = new ArrayList<>();
        String sql = "SELECT * FROM painel ORDER BY nome";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearPainel(rs));
            }
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao buscar todos: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return lista;
    }

    /**
     * Retorna todos os painéis de um cliente específico.
     *
     * @param idCliente identificador do cliente
     * @return lista de painéis do cliente
     */
    public List<Painel> buscarPorCliente(int idCliente) {
        List<Painel> lista = new ArrayList<>();
        String sql = "SELECT * FROM painel WHERE id_cliente = ? ORDER BY nome";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idCliente);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearPainel(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao buscar por cliente: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return lista;
    }

    /**
     * Busca um painel pelo seu ID.
     *
     * @param id identificador do painel
     * @return objeto Painel ou null se não encontrado
     */
    public Painel buscarPorId(int id) {
        String sql = "SELECT * FROM painel WHERE id = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPainel(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao buscar por id: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return null;
    }

    /**
     * Atualiza os dados de um painel existente.
     *
     * @param painel objeto Painel com dados atualizados
     */
    public void atualizar(Painel painel) {
        String sql = "UPDATE painel SET nome=?, tensao=?, pot_resfriados=?, qtd_pontos_resf=?, "
                + "pot_congelados=?, qtd_camaras_cong=?, pot_casa_maquinas=?, tipo_controlador=?, "
                + "usa_xweb=?, disj_trifasico=?, observacoes=?, corrente_camara_manual=? WHERE id=?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, painel.getNome());
            stmt.setInt(2, painel.getTensao());
            stmt.setDouble(3, painel.getPotResfriados());
            stmt.setInt(4, painel.getQtdPontosResfriados());
            stmt.setDouble(5, painel.getPotCongelados());
            stmt.setInt(6, painel.getQtdCamarasCongelados());
            stmt.setDouble(7, painel.getPotCasaMaquinas());
            stmt.setString(8, painel.getTipoControlador());
            stmt.setBoolean(9, painel.isUsaXweb());
            stmt.setString(10, painel.getDisjTrifasico());
            stmt.setString(11, painel.getObservacoes());
            stmt.setDouble(12, painel.getCorrentePorCamaraManual());
            stmt.setInt(13, painel.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao atualizar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    /**
     * Remove um painel do banco de dados pelo ID.
     *
     * @param id identificador do painel a ser removido
     */
    public void excluir(int id) {
        String sql = "DELETE FROM painel WHERE id = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[PainelDAO] Erro ao excluir: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    private Painel mapearPainel(ResultSet rs) throws SQLException {
        Painel p = new Painel(
                rs.getString("nome"),
                rs.getInt("tensao"),
                rs.getDouble("pot_resfriados"),
                rs.getInt("qtd_pontos_resf"),
                rs.getDouble("pot_congelados"),
                rs.getInt("qtd_camaras_cong"),
                rs.getDouble("pot_casa_maquinas"),
                rs.getString("tipo_controlador"),
                rs.getBoolean("usa_xweb"),
                rs.getString("disj_trifasico"),
                rs.getInt("id_cliente")
        );
        p.setId(rs.getInt("id"));
        p.setObservacoes(rs.getString("observacoes"));
        p.setCorrentePorCamaraManual(rs.getDouble("corrente_camara_manual"));
        return p;
    }

}
