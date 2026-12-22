package software.ulpgc.controlpresencia.scheduleapp.infrastructure.adapters;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleDraft;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.ScheduleType;
import software.ulpgc.controlpresencia.scheduleapp.architecture.model.TimeSlot;

import java.util.Collection;

public class ScheduleJson {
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
            return typed("ContinuousSchedule", data);
        }
        if (draft.type() == ScheduleType.Split) {
            data.add("first", slotOf(draft.slots().get(0)));
            data.add("second", slotOf(draft.slots().get(1)));
            return typed("SplitSchedule", data);
        }
        data.addProperty("start", draft.shiftStart().toString());
        data.add("rotation", rotationOf(draft));
        return typed("ShiftSchedule", data);
    }

    private static JsonArray rotationOf(ScheduleDraft draft) {
        JsonArray rotation = new JsonArray();
        draft.slots().forEach(slot -> rotation.add(dayOf(slot)));
        return rotation;
    }

    private static JsonObject dayOf(TimeSlot slot) {
        if (slot == TimeSlot.DAY_OFF) {
            return typed("DayOff", new JsonObject());
        }
        JsonObject data = new JsonObject();
        data.add("slot", slotOf(slot));
        return typed("ContinuousSchedule", data);
    }

    private static JsonObject slotOf(TimeSlot slot) {
        JsonObject json = new JsonObject();
        json.addProperty("start", slot.start().toString());
        json.addProperty("end", slot.end().toString());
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
        return typed(rule, data);
    }

    private static JsonObject typed(String type, JsonObject data) {
        JsonObject json = new JsonObject();
        json.addProperty("type", type);
        json.add("data", data);
        return json;
    }
}
