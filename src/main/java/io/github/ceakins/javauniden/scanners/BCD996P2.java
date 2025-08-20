package io.github.ceakins.javauniden.scanners;

import io.github.ceakins.javauniden.ScannerResponse;
import io.github.ceakins.javauniden.UnidenCommandSet;
import lombok.Builder;

import java.io.IOException;

/**
 * Represents the Uniden BCD996P2 Scanner.
 * Inherits a full set of commands from UnidenCommandSet and explicitly
 * blocks commands that are not supported by this model.
 */
public class BCD996P2 extends UnidenCommandSet {

    @Builder
    public BCD996P2(String portDescriptor, int baudRate) {
        super(portDescriptor, baudRate);
    }

    /**
     * This command is not supported by the BCD996P2.
     * Overriding the inherited method to throw an exception provides compile-time
     * safety and immediate feedback to the developer.
     *
     * @throws UnsupportedOperationException always.
     */
    @Override
    public ScannerResponse reboot() throws IOException {
        throw new UnsupportedOperationException("The reboot command (RBT) is not supported by the BCD996P2 model.");
    }
}