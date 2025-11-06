package com.flowbank.api;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaRepository contaRepository;
    private final UsuarioRepository usuarioRepository; // <-- agora sendo usado

    public ContaController(ContaRepository contaRepository, UsuarioRepository usuarioRepository) {
        this.contaRepository = contaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping("/usuario/{idUsuario}")
    public Conta criarContaParaUsuario(@PathVariable Long idUsuario, @RequestBody Conta conta) {

        // Buscar usuário
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        // Gerar número aleatório ex: 38472-9
        String numeroGerado = String.format("%05d-%d", (int)(Math.random() * 100000), (int)(Math.random() * 10));
        conta.setNumero(numeroGerado);

        // Definir agência padrão
        conta.setAgencia("0001");

        // Definir saldo inicial caso não informado
        if (conta.getSaldo() == null) {
            conta.setSaldo(0.0);
        }

        // Associar usuário à conta
        conta.setUsuario(usuario);

        return contaRepository.save(conta);
    }

    @GetMapping
    public List<Conta> listar() {
        return contaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Conta buscar(@PathVariable Long id) {
        return contaRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id) {
        contaRepository.deleteById(id);
    }

    @PostMapping("/pagar")
public String pagar(@RequestBody PagamentoDTO pagamento) {

    Conta contaOrigem = contaRepository.findById(pagamento.getIdOrigem())
            .orElseThrow(() -> new RuntimeException("Conta de origem não encontrada!"));

    Conta contaDestino = contaRepository.findById(pagamento.getIdDestino())
            .orElseThrow(() -> new RuntimeException("Conta de destino não encontrada!"));

    if (contaOrigem.getSaldo() < pagamento.getValor()) {
        return "❌ Saldo insuficiente!";
    }

    contaOrigem.setSaldo(contaOrigem.getSaldo() - pagamento.getValor());
    contaDestino.setSaldo(contaDestino.getSaldo() + pagamento.getValor());

    contaRepository.save(contaOrigem);
    contaRepository.save(contaDestino);

    return "✅ Pagamento realizado com sucesso!";
}

@GetMapping("/teste")
public String teste() {
    return "Controller funcionando!";
}

}
