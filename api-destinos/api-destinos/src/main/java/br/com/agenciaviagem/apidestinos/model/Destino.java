package br.com.agenciaviagem.apidestinos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor // Gera um construtor sem argumentos
@AllArgsConstructor // Gera um construtor com todos os argumentos
public class Destino {

    private long id;
    private String nome;
    private String localizacao;
    private String informacoesDetalhadas;
    
    // Campos para calcular a média corretamente
    private double mediaAvaliacoes = 0.0;
    private int totalAvaliacoes = 0;
    
}