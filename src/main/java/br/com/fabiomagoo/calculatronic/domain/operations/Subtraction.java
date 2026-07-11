package br.com.fabiomagoo.calculatronic.domain.operations;

/**
 * <p><b>Immutable Data Carrier for Subtraction Operation</b></p>
 *
 * <p><b>Architecture Reason</b> It has no internal behavior, being just a DTO that hold the value needed for a subtraction</p>
 * <p><b>SOLID & Java Design</b>
 *  <ul>
 *      <li><b>S</b>olid: has only the responsability: to deal with how a subtraction structure value come</li>
 *      <li><b>Java Feature:</b> used record to make it immutable, thread safe and without boilerplate (getter,setters, hashCode, equals, toString)</li>
 *  </ul>
 *
 * </p>
 *
 * @param valor the numerical value to subtracted the calculatronic memory by.
 */
public record Subtraction(double valor) implements Operation{}
