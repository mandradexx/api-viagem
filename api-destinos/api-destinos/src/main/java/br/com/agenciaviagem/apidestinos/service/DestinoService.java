package br.com.agenciaviagem.apidestinos.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.agenciaviagem.apidestinos.model.Destino;

@Service // Marca esta classe como um Serviço gerenciado pelo Spring
public class DestinoService {

    // banco de dados simulado
    private final List<Destino> repositorio = new ArrayList<>();
    // gerador de IDs simples para garantir que sejam únicos
    private final AtomicLong contadorId = new AtomicLong();

    // Construtor para adicionar alguns dados de exemplo quando a API iniciar
    public DestinoService() {
        cadastrar(new Destino(0, "Paris", "França", "A cidade luz, famosa pela Torre Eiffel e sua gastronomia.", 4.5, 100));
        cadastrar(new Destino(0, "Tóquio", "Japão", "Metrópole vibrante que mistura o ultramoderno com o tradicional.", 4.8, 80));
        cadastrar(new Destino(0, "Rio de Janeiro", "Brasil", "Conhecido pelo Cristo Redentor, Pão de Açúcar e suas praias.", 4.3, 120));
    }


    /**
     * Cadastrar os destinos de viagem
     */
    public Destino cadastrar(Destino destino) {
        // Gera um novo ID único
        long novoId = contadorId.incrementAndGet();
        destino.setId(novoId);
        
        // Salva na lista
        repositorio.add(destino);
        return destino;
    }

    /**
     * Listar todos os destinos de viagem disponíveis
     */
    public List<Destino> listarTodos() {
        return new ArrayList<>(repositorio); // Retorna uma cópia da lista
    }

    /**
     * Pesquisar destinos por nome ou localização
     */
    public List<Destino> pesquisar(String termo) {
        if (termo == null || termo.trim().isEmpty()) {
            return listarTodos(); // Se a pesquisa for vazia, retorna tudo
        }
        
        String termoBusca = termo.toLowerCase();
        
        return repositorio.stream()
                .filter(destino -> 
                    destino.getNome().toLowerCase().contains(termoBusca) ||
                    destino.getLocalizacao().toLowerCase().contains(termoBusca)
                )
                .collect(Collectors.toList());
    }

    /**
     * Visualizar informações detalhadas (Helper)
     * Cria um método para buscar por ID, que será usado pelo Controller.
     */
    public Optional<Destino> buscarPorId(long id) {
        // Procura na lista um destino com o ID correspondente
        return repositorio.stream()
                .filter(destino -> destino.getId() == id)
                .findFirst();
    }

    /**
     * Avaliação de Destino de Viagens
     */
    public Optional<Destino> avaliarDestino(long id, int novaAvaliacao) {
        // Primeiro, encontra o destino
        Optional<Destino> destinoOpt = buscarPorId(id);
        
        if (destinoOpt.isPresent()) {
            Destino destino = destinoOpt.get();
            
            // Lógica para calcular a nova média
            double somaTotalNotas = destino.getMediaAvaliacoes() * destino.getTotalAvaliacoes();
            int novoTotalAvaliacoes = destino.getTotalAvaliacoes() + 1;
            double novaMedia = (somaTotalNotas + novaAvaliacao) / novoTotalAvaliacoes;
            
            // Atualiza o destino
            destino.setMediaAvaliacoes(novaMedia);
            destino.setTotalAvaliacoes(novoTotalAvaliacoes);
            
            return Optional.of(destino);
        }
        
        return Optional.empty(); // Retorna vazio se não encontrou o ID
    }

    /**
     * Exclusão de Destinos de Viagem
     */
    public boolean excluirDestino(long id) {
        // Tenta remover o destino da lista pelo ID. 
        // removeIf retorna 'true' se algo foi removido.
        return repositorio.removeIf(destino -> destino.getId() == id);
    }
    
}