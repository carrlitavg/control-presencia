package software.ulpgc.controlpresencia.assignment.infrastructure.adapters.endpoints;

import io.javalin.http.Context;

public class Parameters {
    public static String required(Context context, String name) {
        if (context.queryParam(name) == null || context.queryParam(name).isBlank()) {
            throw new IllegalArgumentException(name + " is required");
        }
        return context.queryParam(name);
    }
}
