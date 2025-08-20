package io.github.ceakins.javauniden;

import lombok.Getter;

/**
 * Represents a response from the Uniden scanner.
 * This class provides a structured way to interpret the raw string responses.
 */
@Getter
public class ScannerResponse {

    private final String rawResponse;

    /**
     * Constructs a ScannerResponse.
     * @param rawResponse The raw string received from the scanner.
     */
    public ScannerResponse(String rawResponse) {
        this.rawResponse = rawResponse != null ? rawResponse.trim() : "";
    }

    /**
     * Checks if the command resulted in a protocol error.
     * @return true if the response is "ERR".
     */
    public boolean isError() {
        return rawResponse.equals("ERR");
    }

    /**
     * Checks if the command resulted in a "Not Good" or invalid parameter response.
     * @return true if the response is "NG".
     */
    public boolean isNg() {
        return rawResponse.equals("NG");
    }

    /**
     * Checks if the command was successful. A successful command is any response
     * that is not an explicit error ("ERR") or "Not Good" ("NG"). This correctly
     * handles both simple "OK" responses and data responses like "MDL,BCD996P2".
     * @return true if the response does not indicate an error.
     */
    public boolean isSuccess() {
        return !isError() && !isNg();
    }

    /**
     * Extracts the value part of a data response.
     * For a response like "CMD,VALUE", this will return "VALUE".
     * For a simple response like "OK", this will return "OK".
     * @return The value portion of the response.
     */
    public String getValue() {
        String[] parts = rawResponse.split(",", 2);
        return parts.length > 1 ? parts[1] : rawResponse;
    }

    /**
     * Returns the raw response string.
     * @return The unmodified response from the scanner.
     */
    @Override
    public String toString() {
        return rawResponse;
    }
}