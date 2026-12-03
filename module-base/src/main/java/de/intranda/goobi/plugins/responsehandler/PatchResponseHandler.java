package de.intranda.goobi.plugins.responsehandler;

import java.io.IOException;

import jakarta.json.JsonException;

import org.apache.http.HttpResponse;

public class PatchResponseHandler extends UrnResponseHandler {

    @Override
    public String handleResponse(HttpResponse response) throws IOException, JsonException {
        initialize(response);
        if (status == 204) {
            return "success";
        }
        if (status == 404) {
            throw new UrnNotFoundException("Error: 404 -> URN is not registered");
        }

        handleErrorStates();

        //unreacheable
        return "failed";
    }

}
