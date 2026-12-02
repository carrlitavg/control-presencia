package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.*;

import java.lang.reflect.Type;

public class InterfaceConverter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    @Override
    public JsonElement serialize(T object, Type type, JsonSerializationContext context) {
        JsonObject json = new JsonObject();
        json.addProperty("type", object.getClass().getName());
        json.add("data", context.serialize(object));
        return json;
    }

    @Override
    public T deserialize(JsonElement json, Type type, JsonDeserializationContext context) {
        return context.deserialize(dataOf(json), classOf(json));
    }

    private JsonElement dataOf(JsonElement json) {
        return json.getAsJsonObject().get("data");
    }

    private Class<?> classOf(JsonElement json) {
        try {
            return Class.forName(json.getAsJsonObject().get("type").getAsString());
        } catch (ClassNotFoundException e) {
            throw new JsonParseException(e);
        }
    }
}
