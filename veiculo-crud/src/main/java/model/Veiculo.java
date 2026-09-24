package model;

/**
 * ==========================================================
 * ETAPA 1 - CRIAÇÃO DAS VARIÁVEIS (Modelo / Entidade)
 * ==========================================================
 * Esta classe representa o objeto "Veiculo" do mundo real
 * dentro do sistema. Cada atributo abaixo é uma VARIÁVEL DE
 * INSTÂNCIA: guarda um pedaço de informação sobre um veículo
 * específico e será usada por todas as outras camadas
 * (DAO e Service) do sistema.
 * ==========================================================
 */
public class Veiculo {

    // ---------- VARIÁVEIS (atributos da classe) ----------
    private int id;             // identificador único gerado pelo banco de dados
    private String placa;       // placa do veículo, ex: "ABC1D23"
    private String marca;       // fabricante, ex: "Toyota"
    private String modelo;      // modelo, ex: "Corolla"
    private int ano;            // ano de fabricação, ex: 2023
    private String cor;         // cor do veículo
    private boolean ativo;      // indica se o veículo está ativo (true) ou inativo (false)

    // ---------- CONSTRUTORES ----------

    // Construtor vazio, exigido por frameworks e pelo DAO ao montar objetos vindos do banco
    public Veiculo() {
    }

    // Construtor usado ao CADASTRAR um veículo novo (sem id, pois o banco quem gera)
    public Veiculo(String placa, String marca, String modelo, int ano, String cor) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.ativo = true; // regra simples: todo veículo novo nasce ativo
    }

    // Construtor completo, usado quando o DAO reconstrói o objeto a partir de uma linha do banco
    public Veiculo(int id, String placa, String marca, String modelo, int ano, String cor, boolean ativo) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
        this.ativo = ativo;
    }

    // ---------- GETTERS E SETTERS (acesso controlado às variáveis) ----------

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "id=" + id +
                ", placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", ano=" + ano +
                ", cor='" + cor + '\'' +
                ", ativo=" + ativo +
                '}';
    }
}
