package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ==========================================================
 * ETAPA 2 - INTEGRAÇÃO COM O BANCO DE DADOS (parte 1)
 * ==========================================================
 * Esta classe é responsável exclusivamente por ABRIR a
 * conexão com o banco de dados usando JDBC. Nenhuma outra
 * classe do sistema deve saber COMO essa conexão é aberta —
 * ela apenas pede uma conexão pronta para uso.
 * ==========================================================
 */
public class ConnectionFactory {

    // ---------- VARIÁVEIS DE CONFIGURAÇÃO DA CONEXÃO ----------
    private static final String URL = "jdbc:mysql://localhost:3306/cadastro_veiculos";
    private static final String USUARIO = "root";
    private static final String SENHA = "sua_senha_aqui";

    /**
     * Abre e devolve uma conexão ativa com o banco de dados.
     * Lança uma exceção em tempo de execução se a conexão falhar,
     * para que a camada superior (DAO) saiba que algo deu errado.
     */
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USUARIO, SENHA);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados: " + e.getMessage(), e);
        }
    }
}
