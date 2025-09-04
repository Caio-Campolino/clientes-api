package com.exercicio.clientes;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private List<Cliente> lista = new ArrayList<>();

    // Listar todos os clientes
    @GetMapping
    public List<Cliente> getClientes() {
        return lista;
    }

    // Adicionar um cliente
    @PostMapping
    public Cliente addCliente(@RequestBody Cliente cliente) {
        lista.add(cliente);
        return cliente;
    }

    // Buscar cliente pelo CPF
    @GetMapping("/{cpf}")
    public Cliente getCliente(@PathVariable String cpf) {
        return lista.stream()
                .filter(c -> c.getCpf().equals(cpf))
                .findFirst()
                .orElse(null);
    }

    // Deletar cliente pelo CPF
    @DeleteMapping("/{cpf}")
    public String deleteCliente(@PathVariable String cpf) {
        lista.removeIf(c -> c.getCpf().equals(cpf));
        return "Cliente removido: " + cpf;
    }
}
