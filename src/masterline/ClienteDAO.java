package masterline;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Classe de acesso
 * a dados para a entidade Cliente. Implementa as operações CRUD no banco de
 * dados MySQL.
 *
 * @author MasterLine
 * @version 1.0
 */
public class ClienteDAO {

    private ConexaoBanco conexaoBanco;

    public ClienteDAO(ConexaoBanco conexaoBanco) {
        this.conexaoBanco = conexaoBanco;
    }

    /**
     * Insere um novo cliente no banco de dados.
     *
     * @param cliente objeto Cliente a ser salvo
     */
    public void salvar(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, cidade, estado, contato) VALUES (?, ?, ?, ?)";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCidade());
            stmt.setString(3, cliente.getEstado());
            stmt.setString(4, cliente.getContato());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    cliente.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao salvar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    /**
     * Retorna todos os clientes cadastrados no banco.
     *
     * @return lista de clientes
     */
    public List<Cliente> buscarTodos() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY nome";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCliente(rs));
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao buscar todos: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return lista;
    }

    /**
     * Busca um cliente pelo seu ID.
     *
     * @param id identificador do cliente
     * @return objeto Cliente ou null se não encontrado
     */
    public Cliente buscarPorId(int id) {
        String sql = "SELECT * FROM cliente WHERE id = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCliente(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao buscar por id: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return null;
    }

    /**
     * Pesquisa clientes por nome e/ou cidade (LIKE parcial).
     *
     * @param nome termo de busca no nome (pode ser vazio)
     * @param cidade termo de busca na cidade (pode ser vazio)
     * @return lista de clientes que atendem ao filtro
     */
    public List<Cliente> pesquisar(String nome, String cidade) {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente WHERE nome LIKE ? AND cidade LIKE ? ORDER BY nome";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + (nome == null ? "" : nome) + "%");
            stmt.setString(2, "%" + (cidade == null ? "" : cidade) + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearCliente(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao pesquisar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return lista;
    }

    /**
     * Verifica se já existe um cliente com o mesmo nome e cidade.
     *
     * @param nome nome do cliente
     * @param cidade cidade do cliente
     * @param idIgnorar id a ignorar na verificação (-1 para nenhum)
     * @return true se já existir duplicidade
     */
    public boolean clienteJaExiste(String nome, String cidade, int idIgnorar) {
        String sql = "SELECT COUNT(*) FROM cliente WHERE nome = ? AND cidade = ? AND id != ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, cidade);
            stmt.setInt(3, idIgnorar);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao verificar duplicidade: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
        return false;
    }

    /**
     * Atualiza os dados de um cliente existente.
     *
     * @param cliente objeto Cliente com dados atualizados
     */
    public void atualizar(Cliente cliente) {
        String sql = "UPDATE cliente SET nome=?, cidade=?, estado=?, contato=? WHERE id=?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getCidade());
            stmt.setString(3, cliente.getEstado());
            stmt.setString(4, cliente.getContato());
            stmt.setInt(5, cliente.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao atualizar: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    /**
     * Remove um cliente do banco de dados pelo ID.
     *
     * @param id identificador do cliente a ser removido
     */
    public void excluir(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";
        try (Connection conn = conexaoBanco.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[ClienteDAO] Erro ao excluir: " + e.getMessage());
        } finally {
            conexaoBanco.desconectar();
        }
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("cidade"),
                rs.getString("estado"),
                rs.getString("contato")
        );
    }

}
