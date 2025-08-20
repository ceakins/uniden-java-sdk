package io.github.ceakins.javauniden.examples;

import io.github.ceakins.javauniden.ScannerResponse;
import io.github.ceakins.javauniden.scanners.BCD996P2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class BCD996P2Example {

    private static final Logger log = LoggerFactory.getLogger(BCD996P2Example.class);

    public static void main(String[] args) {
        BCD996P2 scanner = BCD996P2.builder()
                .portDescriptor("COM4") // <--- UPDATE THIS to your scanner's port
                .baudRate(115200)
                .build();

        try (scanner) {
            scanner.connect();

            log.info("Querying scanner model...");
            ScannerResponse response = scanner.getModel();

            // Use the new, more reliable isSuccess() method
            if (response.isSuccess()) {
                // Use getValue() to log the clean model name
                log.info("Scanner model is: {}", response.getValue());
            } else {
                log.error("Failed to get scanner model. Response: {}", response.getRawResponse());
            }

            log.info("Attempting to press the 'SCAN' key...");
            ScannerResponse keyResponse = scanner.pressKey("SCAN");
            if (keyResponse.isSuccess()) {
                log.info("Successfully sent 'SCAN' keypress.");
            } else {
                log.warn("Could not send 'SCAN' keypress, response was: {}", keyResponse.getRawResponse());
            }

            log.info("Attempting to get firmware version...");
            ScannerResponse firmwareResponse = scanner.getFirmwareVersion();
            if (firmwareResponse.isSuccess()) {
                log.info("Successfully gotten firmware version, it is {}.", firmwareResponse.getValue());
            } else {
                log.warn("Could not get firmware version, response was: {}", firmwareResponse.getRawResponse());
            }

        } catch (IOException e) {
            log.error("Error connecting to scanner on port '{}'.", scanner.getPortDescriptor());
            log.error("Please ensure the scanner is connected, powered on, and the port name is correct.", e);
        } catch (IllegalStateException e) {
            log.error("Scanner was not connected or is in an invalid state.", e);
        }
    }
}