package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.util.List;

public class InterfaceConverter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    private final List<Class<? extends T>> types;

    public InterfaceConverter(List<Class<? extends T>> types) {
        this.types = types;
    }

    @Override
    public JsonElement serialize(T object, Type type, JsonSerializationContext context) {
        JsonObject json = new JsonObject();
        json.addProperty("type", object.getClass().getSimpleName());
        json.add("data", context.serialize(object));
        return json;
    }

    @Override
    public T deserialize(JsonElement json, Type type, JsonDeserializationContext context) {
        return context.deserialize(fieldOf(json, "data"), typeNamed(fieldOf(json, "type").getAsString()));
    }

    private JsonElement fieldOf(JsonElement json, String name) {
        if (!json.isJsonObject() || !json.getAsJsonObject().has(name)) {
            throw new JsonParseException(name + " is required");
        }
        return json.getAsJsonObject().get(name);
    }

    private Class<? extends T> typeNamed(String name) {
        return types.stream()
                .filter(type -> type.getSimpleName().equals(name))
                .findFirst()
                .orElseThrow(() -> new JsonParseException("Unknown type: " + name));
    }
}
