package br.edu.faculdade.passeios;

public record passeio(
        String nome,
        String regiao,
        int minutos,
        double valor) { }
