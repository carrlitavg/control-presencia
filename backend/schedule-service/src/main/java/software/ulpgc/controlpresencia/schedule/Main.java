package software.ulpgc.controlpresencia.schedule;

import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.AddHolidayUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.DefineScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewAllSchedulesUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewDaySlotsUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.SqliteScheduleStore;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.AddHolidayEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.DefineScheduleEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewAllSchedulesEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewDaySlotsEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewScheduleEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new DefineScheduleEndPoint(new DefineScheduleUseCase(store())),
                new ViewScheduleEndPoint(new ViewScheduleUseCase(store())),
                new ViewAllSchedulesEndPoint(new ViewAllSchedulesUseCase(store())),
                new ViewDaySlotsEndPoint(new ViewDaySlotsUseCase(store())),
                new AddHolidayEndPoint(new AddHolidayUseCase(store()))
        ).start();
    }

    private static ScheduleStore store() {
        return new SqliteScheduleStore(Path.of("schedule.db"));
    }
}
