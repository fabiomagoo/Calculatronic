package br.com.fabiomagoo.calculatronic.domain.operations;

/**
 * Interface selada que restringe quais operações existem no sistema.
 * Garante o controle de exaustividade em tempo de compilação.
 */
public sealed interface Operation permits Division, Subtract, Sum {





}