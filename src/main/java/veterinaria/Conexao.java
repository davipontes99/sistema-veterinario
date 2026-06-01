package veterinaria;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gerencia a conexão com o banco de dados MySQL.
 * Ajuste URL, USUARIO e SENHA conforme seu ambiente.
 */
public class Conexao {

    // ──────────────────────────────────────────────────────────────
    //  ⚙️  CONFIGURE AQUI OS DADOS DO SEU MYSQL
    // ──────────────────────────────────────────────────────────────
    private static final String URL      = "jdbc:mysql://localhost:3306/veterinaria"
                                         + "?useSSL=false&serverTimezone=America/Sao_Paulo"
                                         + "&characterEncoding=UTF-8";
    private static final String USUARIO  = "root";        // ← seu usuário
    private static final String SENHA    = "sua_senha";   // ← sua senha
    // ──────────────────────────────────────────────────────────────

    /** Abre e retorna uma conexão com o banco. */
    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /** Fecha a conexão com segurança (ignora nulo). */
    public static void fechar(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    /** Testa se a conexão está funcionando. */
    public static boolean testarConexao() {
        try (Connection conn = obterConexao()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("Falha na conexão: " + e.getMessage());
            return false;
        }
    }
}
