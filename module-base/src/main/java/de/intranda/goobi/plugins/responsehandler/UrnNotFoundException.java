package de.intranda.goobi.plugins.responsehandler;

import org.apache.http.client.ClientProtocolException;

/**
 * Thrown when the URN service reports that a URN is not registered (HTTP 404).
 */
public class UrnNotFoundException extends ClientProtocolException {

    private static final long serialVersionUID = -2365470235465409822L;

    public UrnNotFoundException(String message) {
        super(message);
    }
}
