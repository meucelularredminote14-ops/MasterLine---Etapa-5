package masterline;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * MasterLine — Sistema de Gestão de Painéis Elétricos de Linha Gerencia a
 * conexão com o banco de dados MySQL. IMPORTANTE: Altere URL, USUARIO e SENHA
 * conforme seu ambiente.
 *
 * @author MasterLine
 * @version 1.0
 */
public class ConexaoBanco {

    // ── Configurações da conexão ───────────────────────────
    private static final String URL = "jdbc:mysql://localhost:3306/masterline";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private Connection conexao;

    // ── Conectar ───────────────────────────────────────────
    /**
     * Abre a conexão com o banco de dados MySQL.
     *
     * @return objeto Connection ativo
     * @throws SQLException em caso de falha na conexão
     */
    public Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexao = DriverManager.getConnection(URL, USUARIO, SENHA);
            System.out.println("[MasterLine] Conexao com banco estabelecida");
            return conexao;
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado. Verifique se o Connector/J está nas Libraries do projeto.", e);
        } catch (SQLException e) {
            System.out.println("[MasterLine] ERRO ao conectar: " + e.getMessage());
            throw e;
        }
    }

    // ── Desconectar ────────────────────────────────────────
    /**
     * Fecha a conexão com o banco de dados.
     */
    public void desconectar() {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("[MasterLine] Conexao encerrada.");
            }
        } catch (SQLException e) {
            System.out.println("[MasterLine] ERRO ao desconectar: " + e.getMessage());
        }
    }

    // ── Getter ─────────────────────────────────────────────
    public Connection getConexao() {
        return conexao;
    }
}
