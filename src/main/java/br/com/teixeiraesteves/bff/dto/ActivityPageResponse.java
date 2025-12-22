package br.com.teixeiraesteves.bff.dto;

import java.util.List;

/**
 * DTO de paginação de atividades no BFF.
 *
 * - 'atividades' é uma lista genérica (Object) porque o BFF só repassa o JSON.
 *   O SRV serializa Activity -> JSON; aqui recebemos isso como objetos dinâmicos.
 * - 'total', 'page', 'limit' precisam ter os mesmos nomes usados no SRV
 *   para o mapeamento JSON funcionar naturalmente.
 */
public record ActivityPageResponse(
        List<Object> atividades,
        long total,
        int page,
        int limit
) {}