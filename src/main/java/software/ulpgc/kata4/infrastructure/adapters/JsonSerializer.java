package software.ulpgc.kata4.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.kata4.application.ports.Serializer;

public class JsonSerializer implements Serializer {
    private final Gson gson;

    public JsonSerializer(Gson gson) {
        this.gson = gson;
    }

    @Override
    public String serialize(Object data) {
        return gson.toJson(data);
    }
}