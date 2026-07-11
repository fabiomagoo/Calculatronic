package br.com.fabiomagoo.calculatronic.domain.operations;

/**
 * <p><b>Domain Core Contract - Sealed Interface Pattern</b></p>
 *
 * <p><b>Architecture Reason:</b> Traditional OO systems use interfaces to allow infinite, unpredictable extensions.
 * However, a calculator domain has a fixed mathematical scope.
 * Sealing this interface bounds the domain explicitly.</p>
 *
 * <p><b>SOLID & Java Design:</b>
 * <ul>
 *   <li><b>Java Feature (Sealed Types):</b> Enables <b>Compile-time Exhaustiveness Checking</b>. By locking
 *   down the allowed subtypes, the Java compiler mathematically verifies that no logical branches are missed.</li>
 *   <li>s<b>O</b>lid Controls exactly <i>how</i> the application is open for expansion.
 *   Adding an operation requires a new permit, and the compiler instantly flags where that logic must be fulfilled.</li>
 * </ul>
 * </p>
 */
public sealed interface Operation permits Division, Subtraction, Addiction {





}