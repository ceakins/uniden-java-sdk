package io.github.ceakins.javauniden;

import java.io.IOException;

/**
 * A master class containing the implementation for a comprehensive set of Uniden scanner commands.
 * Specific scanner models can extend this class to inherit all command methods.
 */
public abstract class UnidenCommandSet extends UnidenScanner {

    protected UnidenCommandSet(String portDescriptor, int baudRate) {
        super(portDescriptor, baudRate);
    }

    // --- System & Status Commands ---

    public ScannerResponse getModel() throws IOException {
        sendCommand("MDL");
        return readResponse();
    }

    public ScannerResponse getFirmwareVersion() throws IOException {
        sendCommand("VER");
        return readResponse();
    }

    public ScannerResponse reboot() throws IOException {
        sendCommand("RBT");
        return readResponse();
    }

    public ScannerResponse powerOff() throws IOException {
        sendCommand("POF");
        return readResponse();
    }

    public ScannerResponse clearAllMemory() throws IOException {
        sendCommand("CAM");
        return readResponse();
    }

    public ScannerResponse pressKey(String key) throws IOException {
        String command = String.format("KEY,%s", key.toUpperCase());
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse setBacklight(int mode, int brightness) throws IOException {
        String command = String.format("BSL,%d,%d", mode, brightness);
        sendCommand(command);
        return readResponse();
    }

    // --- Programming & Scanning Control ---

    public ScannerResponse enterProgrammingMode() throws IOException {
        sendCommand("PRG");
        return readResponse();
    }

    public ScannerResponse exitProgrammingMode() throws IOException {
        sendCommand("EPG");
        return readResponse();
    }

    // --- System & Channel Management ---

    public ScannerResponse getSystemInfo(String systemId) throws IOException {
        String command = String.format("SIN,%s", systemId);
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse getChannelInfo(String channelId) throws IOException {
        String command = String.format("CIN,%s", channelId);
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse deleteChannel(String channelId) throws IOException {
        String command = String.format("DLT,%s", channelId);
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse setChannelFrequency(String channelId, String frequency) throws IOException {
        String command = String.format("SCF,%s,%s", channelId, frequency);
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse setChannelName(String channelId, String name) throws IOException {
        String command = String.format("SCN,%s,%s", channelId, name);
        sendCommand(command);
        return readResponse();
    }

    public ScannerResponse setChannelModulation(String channelId, String modulation) throws IOException {
        String command = String.format("SMO,%s,%s", channelId, modulation);
        sendCommand(command);
        return readResponse();
    }

    // --- NEW: Trunking & Conventional System Programming Commands ---

    /**
     * Sets the parameters for a trunking system.
     * @param systemIndex The index of the system (e.g., 0-499).
     * @param systemName The name of the system.
     * @param systemType The type of trunked system (e.g., "MOT", "EDCS", "P25S").
     * @param otherParams A string of additional comma-separated parameters.
     * @return The response from the scanner.
     * @throws IOException if a communication error occurs.
     */
    public ScannerResponse setTrunkingSystem(int systemIndex, String systemName, String systemType, String otherParams) throws IOException {
        String command = String.format("STS,%d,%s,%s,%s", systemIndex, systemName, systemType, otherParams);
        sendCommand(command);
        return readResponse();
    }

    /**
     * Sets the parameters for a group of channels in a conventional system.
     * @param groupIndex The index of the group (e.g., "S0.G0").
     * @param groupName The name of the group.
     * @param otherParams A string of additional comma-separated parameters.
     * @return The response from the scanner.
     * @throws IOException if a communication error occurs.
     */
    public ScannerResponse setConventionalGroup(String groupIndex, String groupName, String otherParams) throws IOException {
        String command = String.format("SCG,%s,%s,%s", groupIndex, groupName, otherParams);
        sendCommand(command);
        return readResponse();
    }

    /**
     * Sets the parameters for a site within a trunked system.
     * @param siteIndex The index of the site (e.g., "S0.S0").
     * @param siteName The name of the site.
     * @param otherParams A string of additional comma-separated parameters.
     * @return The response from the scanner.
     * @throws IOException if a communication error occurs.
     */
    public ScannerResponse setTrunkingSite(String siteIndex, String siteName, String otherParams) throws IOException {
        String command = String.format("SIT,%s,%s,%s", siteIndex, siteName, otherParams);
        sendCommand(command);
        return readResponse();
    }
}