package io.github.ceakins.javauniden;

import com.fazecast.jSerialComm.SerialPort;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@Getter
public abstract class UnidenScanner implements AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(UnidenScanner.class);

    protected final String portDescriptor;
    protected final int baudRate;
    protected SerialPort serialPort;
    protected OutputStream outputStream;
    protected InputStream inputStream;

    protected UnidenScanner(String portDescriptor, int baudRate) {
        this.portDescriptor = portDescriptor;
        this.baudRate = baudRate;
    }

    public void connect() throws IOException {
        serialPort = SerialPort.getCommPort(portDescriptor);
        serialPort.setBaudRate(baudRate);
        serialPort.setComPortTimeouts(SerialPort.TIMEOUT_READ_BLOCKING, 1000, 0);

        if (!serialPort.openPort()) {
            throw new IOException("Failed to open serial port: " + portDescriptor);
        }
        outputStream = serialPort.getOutputStream();
        inputStream = serialPort.getInputStream();
        log.info("Successfully connected to scanner on port {} at {} baud.", portDescriptor, baudRate);
    }

    public void disconnect() {
        if (serialPort != null && serialPort.isOpen()) {
            if (serialPort.closePort()) {
                log.info("Successfully disconnected from scanner.");
            } else {
                log.error("Failed to close the serial port.");
            }
        }
    }

    @Override
    public void close() {
        disconnect();
    }

    protected void sendCommand(String command) throws IOException {
        if (serialPort == null || !serialPort.isOpen()) {
            throw new IllegalStateException("Scanner is not connected.");
        }
        log.debug("Sending command: {}", command);
        outputStream.write((command + "\r").getBytes());
        outputStream.flush();
    }

    protected ScannerResponse readResponse() throws IOException {
        if (serialPort == null || !serialPort.isOpen()) {
            throw new IllegalStateException("Scanner is not connected.");
        }
        byte[] readBuffer = new byte[1024];
        int numRead = inputStream.read(readBuffer);
        String response = new String(readBuffer, 0, numRead);
        log.debug("Received response: '{}'", response.trim());
        return new ScannerResponse(response);
    }
}