package br.com.agenciaviagem.apidestinos.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.agenciaviagem.apidestinos.model.Destino;
import br.com.agenciaviagem.apidestinos.service.DestinoService;

@RestController // classe controladora REST
@RequestMapping("/destinos") // URL base para todos os endpoints nesta classe
public class DestinoController {

    @Autowired
    private DestinoService servico;


    /**
     * Endpoint de Cadastro de Destinos de Viagem (POST)
     */
    @PostMapping
    public ResponseEntity<Destino> cadastrarDestino(@RequestBody Destino destino) {
        // @RequestBody avisa que o 'Destino' virá no corpo da requisição
        Destino novoDestino = servico.cadastrar(destino);
        // Retorna o destino criado e um status 201 (Created)
        return new ResponseEntity<>(novoDestino, HttpStatus.CREATED);
    }

    /**
     * Endpoint de Listagem de Destinos de Viagem (GET)
     */
    @GetMapping
    public ResponseEntity<List<Destino>> listarTodosOsDestinos() {
        List<Destino> destinos = servico.listarTodos();
        return new ResponseEntity<>(destinos, HttpStatus.OK);
    }
    
    /**
     * Endpoint de Pesquisa de Destinos (GET)
     */
    @GetMapping("/pesquisar")
    public ResponseEntity<List<Destino>> pesquisarDestinos(@RequestParam String termo) {
        // @RequestParam pega um parâmetro da URL, ex: /destinos/pesquisar?termo=paris
        List<Destino> resultados = servico.pesquisar(termo);
        return new ResponseEntity<>(resultados, HttpStatus.OK);
    }
    
    /**
        Endpoint de Visualização de Informações Detalhadas (GET)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Destino> buscarDestinoPorId(@PathVariable long id) {
        Optional<Destino> destino = servico.buscarPorId(id);
        
        if (destino.isPresent()) {
            return new ResponseEntity<>(destino.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    /**
     * Endpoint de Avaliação de Destino de Viagens (PATCH)
     */
    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<Destino> avaliarDestino(
            @PathVariable long id, 
            @RequestParam int nota) {
        
        // Validação simples da nota
        if (nota < 1 || nota > 10) {
            // Retorna 400 (Bad Request) se a nota for inválida
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Optional<Destino> destinoAtualizado = servico.avaliarDestino(id, nota);
        
        if (destinoAtualizado.isPresent()) {
            return new ResponseEntity<>(destinoAtualizado.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Endpoint de Exclusão de Destinos de Viagem (DELETE)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirDestino(@PathVariable long id) {
        boolean foiExcluido = servico.excluirDestino(id);
        
        if (foiExcluido) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}