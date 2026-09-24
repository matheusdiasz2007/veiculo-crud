import model.Veiculo;
import service.VeiculoService;

import java.util.List;
import java.util.Scanner;

/**
 * ==========================================================
 * ETAPA 4 - INTEGRAÇÃO FINAL (fluxo completo do CRUD)
 * ==========================================================
 * Esta classe é o ponto de entrada do sistema. Ela não fala
 * diretamente com o banco de dados nem contém regras de
 * negócio — apenas coleta a entrada do usuário e delega tudo
 * para a camada de Service, que por sua vez usa o DAO.
 *
 * Fluxo:  Main  ->  Service (regras If/Else)  ->  DAO (SQL)  ->  Banco
 * ==========================================================
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final VeiculoService veiculoService = new VeiculoService();

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    listar();
                    break;
                case 3:
                    atualizar();
                    break;
                case 4:
                    remover();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }

    private static void exibirMenu() {
        System.out.println("\n===== CADASTRO DE VEÍCULOS =====");
        System.out.println("1 - Cadastrar veículo");
        System.out.println("2 - Listar veículos");
        System.out.println("3 - Atualizar veículo");
        System.out.println("4 - Remover veículo");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void cadastrar() {
        System.out.print("Placa: ");
        String placa = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();
        System.out.print("Ano: ");
        int ano = Integer.parseInt(scanner.nextLine());
        System.out.print("Cor: ");
        String cor = scanner.nextLine();

        Veiculo veiculo = new Veiculo(placa, marca, modelo, ano, cor);

        try {
            veiculoService.cadastrarVeiculo(veiculo);
            System.out.println("Veículo cadastrado com sucesso!");
        } catch (RuntimeException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }

    private static void listar() {
        List<Veiculo> veiculos = veiculoService.listarTodosAtivos();
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
        } else {
            veiculos.forEach(System.out::println);
        }
    }

    private static void atualizar() {
        System.out.print("Id do veículo a atualizar: ");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            Veiculo veiculo = veiculoService.consultarPorId(id);

            System.out.print("Nova marca (" + veiculo.getMarca() + "): ");
            veiculo.setMarca(scanner.nextLine());
            System.out.print("Novo modelo (" + veiculo.getModelo() + "): ");
            veiculo.setModelo(scanner.nextLine());
            System.out.print("Novo ano (" + veiculo.getAno() + "): ");
            veiculo.setAno(Integer.parseInt(scanner.nextLine()));
            System.out.print("Nova cor (" + veiculo.getCor() + "): ");
            veiculo.setCor(scanner.nextLine());

            veiculoService.atualizarVeiculo(veiculo);
            System.out.println("Veículo atualizado com sucesso!");

        } catch (RuntimeException e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
        }
    }

    private static void remover() {
        System.out.print("Id do veículo a remover: ");
        int id = Integer.parseInt(scanner.nextLine());

        try {
            veiculoService.removerVeiculo(id);
            System.out.println("Veículo removido (inativado) com sucesso!");
        } catch (RuntimeException e) {
            System.out.println("Erro ao remover: " + e.getMessage());
        }
    }
}
