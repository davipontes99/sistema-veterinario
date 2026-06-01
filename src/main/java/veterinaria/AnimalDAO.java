package veterinaria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) responsável por todas as operações
 * de banco de dados da entidade Animal.
 */
public class AnimalDAO {

    // ─────────────────────────────────────────────────────────────
    //  INSERT
    // ─────────────────────────────────────────────────────────────

    /**
     * Insere um novo animal no banco de dados.
     * @return true se inserido com sucesso, false caso contrário.
     */
    public boolean inserir(Animal animal) {
        String sql = "INSERT INTO animais "
                   + "(nome, raca, cor, tamanho, peso, porte, "
                   + " tem_enfermidade, enfermidade, remedio) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        try {
            conn = Conexao.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, animal.getNome());
            ps.setString(2, animal.getRaca());
            ps.setString(3, animal.getCor());
            ps.setString(4, animal.getTamanho());
            ps.setDouble(5, animal.getPeso());
            ps.setString(6, animal.getPorte());
            ps.setBoolean(7, animal.isTemEnfermidade());
            ps.setString(8, animal.getEnfermidade());   // pode ser null
            ps.setString(9, animal.getRemedio());       // pode ser null

            int linhas = ps.executeUpdate();

            if (linhas > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    animal.setId(keys.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir animal: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return false;
    }

    // ─────────────────────────────────────────────────────────────
    //  SELECT — listar todos
    // ─────────────────────────────────────────────────────────────

    /** Retorna todos os animais cadastrados. */
    public List<Animal> listarTodos() {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animais ORDER BY nome";

        Connection conn = null;
        try {
            conn = Conexao.obterConexao();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar animais: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return lista;
    }

    // ─────────────────────────────────────────────────────────────
    //  SELECT — buscar por ID
    // ─────────────────────────────────────────────────────────────

    /** Busca um animal pelo ID. Retorna null se não encontrado. */
    public Animal buscarPorId(int id) {
        String sql = "SELECT * FROM animais WHERE id = ?";
        Connection conn = null;

        try {
            conn = Conexao.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapear(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar animal por ID: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return null;
    }

    // ─────────────────────────────────────────────────────────────
    //  SELECT — buscar por nome
    // ─────────────────────────────────────────────────────────────

    /** Busca animais cujo nome contenha o termo informado (case-insensitive). */
    public List<Animal> buscarPorNome(String termo) {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animais WHERE nome LIKE ? ORDER BY nome";

        Connection conn = null;
        try {
            conn = Conexao.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + termo + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar por nome: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return lista;
    }

    // ─────────────────────────────────────────────────────────────
    //  UPDATE
    // ─────────────────────────────────────────────────────────────

    /**
     * Atualiza todos os dados de um animal existente.
     * O animal deve ter o campo id preenchido.
     * @return true se pelo menos 1 linha foi alterada.
     */
    public boolean alterar(Animal animal) {
        String sql = "UPDATE animais SET "
                   + "nome = ?, raca = ?, cor = ?, tamanho = ?, "
                   + "peso = ?, porte = ?, tem_enfermidade = ?, "
                   + "enfermidade = ?, remedio = ? "
                   + "WHERE id = ?";

        Connection conn = null;
        try {
            conn = Conexao.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, animal.getNome());
            ps.setString(2, animal.getRaca());
            ps.setString(3, animal.getCor());
            ps.setString(4, animal.getTamanho());
            ps.setDouble(5, animal.getPeso());
            ps.setString(6, animal.getPorte());
            ps.setBoolean(7, animal.isTemEnfermidade());
            ps.setString(8, animal.getEnfermidade());
            ps.setString(9, animal.getRemedio());
            ps.setInt(10, animal.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao alterar animal: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return false;
    }

    // ─────────────────────────────────────────────────────────────
    //  DELETE
    // ─────────────────────────────────────────────────────────────

    /**
     * Remove um animal do banco pelo ID.
     * @return true se deletado com sucesso.
     */
    public boolean deletar(int id) {
        String sql = "DELETE FROM animais WHERE id = ?";
        Connection conn = null;

        try {
            conn = Conexao.obterConexao();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao deletar animal: " + e.getMessage());
        } finally {
            Conexao.fechar(conn);
        }
        return false;
    }

    // ─────────────────────────────────────────────────────────────
    //  HELPER — mapear ResultSet → Animal
    // ─────────────────────────────────────────────────────────────

    private Animal mapear(ResultSet rs) throws SQLException {
        Animal a = new Animal();
        a.setId(rs.getInt("id"));
        a.setNome(rs.getString("nome"));
        a.setRaca(rs.getString("raca"));
        a.setCor(rs.getString("cor"));
        a.setTamanho(rs.getString("tamanho"));
        a.setPeso(rs.getDouble("peso"));
        a.setPorte(rs.getString("porte"));
        a.setTemEnfermidade(rs.getBoolean("tem_enfermidade"));
        a.setEnfermidade(rs.getString("enfermidade"));
        a.setRemedio(rs.getString("remedio"));

        Timestamp ts = rs.getTimestamp("data_cadastro");
        if (ts != null) {
            a.setDataCadastro(ts.toLocalDateTime()
                    .format(java.time.format.DateTimeFormatter
                            .ofPattern("dd/MM/yyyy HH:mm")));
        }
        return a;
    }
}
