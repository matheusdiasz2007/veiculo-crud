package dao;

import model.Veiculo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ==========================================================
 * ETAPA 2 - INTEGRAÇÃO COM O BANCO DE DADOS (parte 2)
 * ==========================================================
 * Esta classe concentra todo o CRUD (Create, Read, Update,
 * Delete) do sistema. Cada método monta um comando SQL,
 * usa a conexão fornecida pela ConnectionFactory e traduz o
 * resultado de volta para objetos Veiculo (ou vice-versa).
 * Nenhuma regra de negócio deve existir aqui — apenas o
 * "como conversar com o banco".
 * ==========================================================
 */
public class VeiculoDAO {

    // ---------- CREATE ----------
    public void inserir(Veiculo veiculo) {
        String sql = "INSERT INTO veiculo (placa, marca, modelo, ano, cor, ativo) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getPlaca());
            stmt.setString(2, veiculo.getMarca());
            stmt.setString(3, veiculo.getModelo());
            stmt.setInt(4, veiculo.getAno());
            stmt.setString(5, veiculo.getCor());
            stmt.setBoolean(6, veiculo.isAtivo());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir veículo: " + e.getMessage(), e);
        }
    }

    // ---------- READ (todos) ----------
    public List<Veiculo> listarTodos() {
        String sql = "SELECT * FROM veiculo";
        List<Veiculo> veiculos = new ArrayList<>();

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                veiculos.add(montarVeiculo(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar veículos: " + e.getMessage(), e);
        }
        return veiculos;
    }

    // ---------- READ (por id) ----------
    public Veiculo buscarPorId(int id) {
        String sql = "SELECT * FROM veiculo WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return montarVeiculo(rs);
                }
                return null; // não encontrado
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar veículo por id: " + e.getMessage(), e);
        }
    }

    // ---------- READ (por placa, usado nas regras de negócio) ----------
    public Veiculo buscarPorPlaca(String placa) {
        String sql = "SELECT * FROM veiculo WHERE placa = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, placa);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return montarVeiculo(rs);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar veículo por placa: " + e.getMessage(), e);
        }
    }

    // ---------- UPDATE ----------
    public void atualizar(Veiculo veiculo) {
        String sql = "UPDATE veiculo SET marca = ?, modelo = ?, ano = ?, cor = ?, ativo = ? WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, veiculo.getMarca());
            stmt.setString(2, veiculo.getModelo());
            stmt.setInt(3, veiculo.getAno());
            stmt.setString(4, veiculo.getCor());
            stmt.setBoolean(5, veiculo.isAtivo());
            stmt.setInt(6, veiculo.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar veículo: " + e.getMessage(), e);
        }
    }

    // ---------- DELETE ----------
    public void deletar(int id) {
        String sql = "DELETE FROM veiculo WHERE id = ?";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar veículo: " + e.getMessage(), e);
        }
    }

    // ---------- MÉTODO AUXILIAR: transforma uma linha do ResultSet em objeto Veiculo ----------
    private Veiculo montarVeiculo(ResultSet rs) throws SQLException {
        return new Veiculo(
                rs.getInt("id"),
                rs.getString("placa"),
                rs.getString("marca"),
                rs.getString("modelo"),
                rs.getInt("ano"),
                rs.getString("cor"),
                rs.getBoolean("ativo")
        );
    }
}
