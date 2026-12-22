package software.ulpgc.controlpresencia.schedule;

import com.zaxxer.hikari.HikariDataSource;
import software.ulpgc.controlpresencia.schedule.architecture.ports.ScheduleStore;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.AddHolidayUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.DefineScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewAllSchedulesUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewDaySlotsUseCase;
import software.ulpgc.controlpresencia.schedule.architecture.usecases.ViewScheduleUseCase;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.PostgresScheduleStore;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.AddHolidayEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.DefineScheduleEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewAllSchedulesEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewDaySlotsEndPoint;
import software.ulpgc.controlpresencia.schedule.infrastructure.adapters.endpoints.ViewScheduleEndPoint;

import javax.sql.DataSource;

public class Main {
    private static final DataSource database = database();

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
        return new PostgresScheduleStore(database);
    }

    private static DataSource database() {
        HikariDataSource database = new HikariDataSource();
        database.setJdbcUrl(System.getenv("DATABASE_URL"));
        return database;
    }
}
