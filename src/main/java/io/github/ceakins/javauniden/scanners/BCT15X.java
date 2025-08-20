package io.github.ceakins.javauniden.scanners;

import io.github.ceakins.javauniden.UnidenCommandSet;
import lombok.Builder;

/**
 * Represents the Uniden BCT15X Scanner.
 * Inherits a full set of commands from UnidenCommandSet.
 */
public class BCT15X extends UnidenCommandSet {

    @Builder
    public BCT15X(String portDescriptor, int baudRate) {
        super(portDescriptor, baudRate);
    }
}