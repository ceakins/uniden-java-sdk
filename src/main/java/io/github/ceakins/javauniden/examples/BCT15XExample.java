package io.github.ceakins.javauniden.examples;

import io.github.ceakins.javauniden.ScannerResponse;
import io.github.ceakins.javauniden.scanners.BCT15X;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * An example class demonstrating how to use the BCT15X scanner SDK.
 */
public class BCT15XExample {

    private static final Logger log = LoggerFactory.getLogger(BCT15XExample.class);

    public static void main(String[] args) {
        // Use the builder to create a scanner instance
        BCT15X scanner = BCT15X.builder()
                .portDescriptor("COM3") // Replace with your scanner's serial port
                .baudRate(115200)       // Replace with your scanner's baud rate
                .build();

        // Use a try-with-resources block to ensure the connection is automatically closed
        try (scanner) {
            log.info("Connecting to scanner on {}...", scanner.getPortDescriptor());
            scanner.connect();

            log.info("Sending reboot command...");
            ScannerResponse response = scanner.reboot();

            // Use the new, more reliable isSuccess() method
            if (response.isSuccess()) {
                log.info("Reboot command was successful. Scanner response: '{}'", response.getRawResponse());
            } else {
                // This single else block handles both "ERR" and "NG" cases.
                log.error("Reboot command failed. Scanner response: '{}'", response.getRawResponse());
            }

        } catch (IOException e) {
            log.error("Error connecting to scanner on port '{}'.", scanner.getPortDescriptor());
            log.error("Please ensure the scanner is connected, powered on, and the port name is correct.", e);
        } catch (IllegalStateException e) {
            log.error("Scanner was not connected or is in an invalid state.", e);
        }
    }
}