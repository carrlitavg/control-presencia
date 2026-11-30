package software.ulpgc.controlpresencia.schedule.infrastructure.adapters;

import com.google.gson.*;

import java.lang.reflect.Type;
import java.time.LocalTime;

public class LocalTimeConverter implements JsonSerializer<LocalTime>, JsonDeserializer<LocalTime> {
    @Override
    public JsonElement serialize(LocalTime time, Type type, JsonSerializationContext context) {
        return new JsonPrimitive(time.toString());
    }

    @Override
    public LocalTime deserialize(JsonElement json, Type type, JsonDeserializationContext context) {
        return LocalTime.parse(json.getAsString());
    }
}
