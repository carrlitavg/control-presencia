package software.ulpgc.controlpresencia.schedule;

import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.AddHolidayUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.DefineScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewDaySlotsUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.FileScheduleStore;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.AddHolidayEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.DefineScheduleEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewDaySlotsEndPoint;

import java.nio.file.Path;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new DefineScheduleEndPoint(new DefineScheduleUseCase(store())),
                new ViewDaySlotsEndPoint(new ViewDaySlotsUseCase(store())),
                new AddHolidayEndPoint(new AddHolidayUseCase(store()))
        ).start();
    }

    private static ScheduleStore store() {
        return new FileScheduleStore(Path.of("schedules"));
    }
}
