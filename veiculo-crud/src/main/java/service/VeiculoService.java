package service;

import dao.VeiculoDAO;
import model.Veiculo;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

/**
 * ==========================================================
 * ETAPA 3 - REGRAS DE NEGÓCIO (IF / ELSE)
 * ==========================================================
 * Esta classe é a "porteira" do sistema: nenhum dado chega
 * ao banco sem passar por uma validação aqui. Cada método
 * usa estruturas IF/ELSE para decidir se a operação pode
 * continuar ou se deve ser interrompida com uma mensagem
 * de erro clara para quem está usando o sistema.
 * ==========================================================
 */
public class VeiculoService {

    private final VeiculoDAO veiculoDAO = new VeiculoDAO();

    // ---------- REGRA: CADASTRAR ----------
    public void cadastrarVeiculo(Veiculo veiculo) {

        if (veiculo.getPlaca() == null || veiculo.getPlaca().trim().isEmpty()) {
            // Regra 1: placa é obrigatória
            throw new IllegalArgumentException("A placa do veículo é obrigatória.");

        } else if (veiculo.getAno() < 1950 || veiculo.getAno() > Year.now().getValue() + 1) {
            // Regra 2: ano precisa estar dentro de uma faixa plausível
            throw new IllegalArgumentException("Ano de fabricação inválido.");

        } else if (veiculoDAO.buscarPorPlaca(veiculo.getPlaca()) != null) {
            // Regra 3: não pode existir duas vezes a mesma placa
            throw new IllegalArgumentException("Já existe um veículo cadastrado com esta placa.");

        } else {
            // Todas as validações passaram: veículo nasce ativo e é gravado
            veiculo.setAtivo(true);
            veiculoDAO.inserir(veiculo);
        }
    }

    // ---------- REGRA: ATUALIZAR ----------
    public void atualizarVeiculo(Veiculo veiculo) {

        Veiculo existente = veiculoDAO.buscarPorId(veiculo.getId());

        if (existente == null) {
            // Regra 1: só é possível atualizar um veículo que já existe
            throw new IllegalArgumentException("Veículo não encontrado para atualização.");

        } else if (!existente.isAtivo()) {
            // Regra 2: veículo inativo (desativado/baixado) não pode ser editado
            throw new IllegalStateException("Não é possível atualizar um veículo inativo.");

        } else if (veiculo.getAno() > Year.now().getValue() + 1) {
            // Regra 3: mesma validação de ano aplicada na atualização
            throw new IllegalArgumentException("Ano de fabricação inválido.");

        } else {
            veiculoDAO.atualizar(veiculo);
        }
    }

    // ---------- REGRA: REMOVER (exclusão lógica) ----------
    public void removerVeiculo(int id) {

        Veiculo existente = veiculoDAO.buscarPorId(id);

        if (existente == null) {
            // Regra 1: não dá para remover o que não existe
            throw new IllegalArgumentException("Veículo não encontrado.");

        } else if (!existente.isAtivo()) {
            // Regra 2: evita remover duas vezes o mesmo veículo
            throw new IllegalStateException("Veículo já está inativo.");

        } else {
            // Regra de negócio: em vez de apagar do banco, apenas inativa (exclusão lógica)
            existente.setAtivo(false);
            veiculoDAO.atualizar(existente);
        }
    }

    // ---------- REGRA: LISTAR APENAS OS VEÍCULOS ATIVOS ----------
    public List<Veiculo> listarTodosAtivos() {
        List<Veiculo> todos = veiculoDAO.listarTodos();
        List<Veiculo> ativos = new ArrayList<>();

        for (Veiculo veiculo : todos) {
            if (veiculo.isAtivo()) {
                // Regra: veículos inativados (exclusão lógica) não aparecem na listagem padrão
                ativos.add(veiculo);
            } else {
                // ignorado propositalmente
            }
        }
        return ativos;
    }

    // ---------- REGRA: CONSULTA SIMPLES, SEM VALIDAÇÃO ADICIONAL ----------
    public Veiculo consultarPorId(int id) {
        Veiculo veiculo = veiculoDAO.buscarPorId(id);

        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo não encontrado.");
        } else {
            return veiculo;
        }
    }
}
