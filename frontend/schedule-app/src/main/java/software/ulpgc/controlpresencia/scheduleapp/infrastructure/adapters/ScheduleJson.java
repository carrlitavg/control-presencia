package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import software.ulpgc.controlpresencia.scheduleapp.architecture.domain.InvalidScheduleException;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;

import java.time.LocalTime;
import java.util.Collection;

public class ScheduleJson {
    private static final String MODEL = "software.ulpgc.controlpresencia.schedule.architecture.model.";
    private static final String DOMAIN = "software.ulpgc.controlpresencia.schedule.architecture.domain.";

    public static JsonObject of(ScheduleDraft draft) {
        JsonObject json = new JsonObject();
        json.addProperty("name", draft.name());
        json.add("schedule", scheduleOf(draft));
        json.add("rules", rulesOf(draft));
        return json;
    }

    private static JsonObject scheduleOf(ScheduleDraft draft) {
        JsonObject data = new JsonObject();
        if (draft.type() == ScheduleType.Continuous) {
            data.add("slot", slotOf(draft.slots().get(0)));
            return typed(MODEL + "ContinuousSchedule", data);
        }
        if (draft.type() == ScheduleType.Split) {
            data.add("first", slotOf(draft.slots().get(0)));
            data.add("second", slotOf(draft.slots().get(1)));
            return typed(MODEL + "SplitSchedule", data);
        }
        data.addProperty("start", draft.shiftStart().toString());
        data.add("rotation", rotationOf(draft));
        return typed(MODEL + "ShiftSchedule", data);
    }

    private static JsonArray rotationOf(ScheduleDraft draft) {
        JsonArray rotation = new JsonArray();
        draft.slots().forEach(slot -> rotation.add(dayOf(slot)));
        return rotation;
    }

    private static JsonObject dayOf(String slot) {
        if (slot.equalsIgnoreCase("libre")) {
            return typed(MODEL + "DayOff", new JsonObject());
        }
        JsonObject data = new JsonObject();
        data.add("slot", slotOf(slot));
        return typed(MODEL + "ContinuousSchedule", data);
    }

    private static JsonObject slotOf(String slot) {
        if (slot.split("-").length != 2) {
            throw new InvalidScheduleException("Cada franja se escribe como 08:00-15:00");
        }
        JsonObject json = new JsonObject();
        json.addProperty("start", LocalTime.parse(slot.split("-")[0].trim()).toString());
        json.addProperty("end", LocalTime.parse(slot.split("-")[1].trim()).toString());
        return json;
    }

    private static JsonArray rulesOf(ScheduleDraft draft) {
        JsonArray rules = new JsonArray();
        if (!draft.days().isEmpty()) {
            rules.add(ruleOf("DaysOfWeekRule", "days", draft.days()));
        }
        if (!draft.holidays().isEmpty()) {
            rules.add(ruleOf("HolidaysRule", "holidays", draft.holidays()));
        }
        return rules;
    }

    private static JsonObject ruleOf(String rule, String field, Collection<?> values) {
        JsonArray array = new JsonArray();
        values.forEach(value -> array.add(value.toString()));
        JsonObject data = new JsonObject();
        data.add(field, array);
        return typed(DOMAIN + rule, data);
    }

    private static JsonObject typed(String type, JsonObject data) {
        JsonObject json = new JsonObject();
        json.addProperty("type", type);
        json.add("data", data);
        return json;
    }
}
