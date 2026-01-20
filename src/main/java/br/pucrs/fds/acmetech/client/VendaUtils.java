package br.pucrs.fds.acmetech.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class VendaUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private VendaUtils() { }

    public static List<VendaClientModel> toList(InputStream json) throws IOException {
        return MAPPER.readValue(json, new TypeReference<List<VendaClientModel>>() {});
    }

    public static VendaClientModel toObject(InputStream json) throws IOException {
        return MAPPER.readValue(json, VendaClientModel.class);
    }

    public static String toJson(VendaClientModel v) throws IOException {
        return MAPPER.writeValueAsString(v);
    }
}
