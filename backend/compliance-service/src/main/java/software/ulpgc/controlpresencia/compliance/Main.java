package software.ulpgc.controlpresencia.compliance;

import software.ulpgc.controlpresencia.compliance.architecture.domain.AbsentRule;
import software.ulpgc.controlpresencia.compliance.architecture.domain.EarlyLeaveRule;
import software.ulpgc.controlpresencia.compliance.architecture.domain.IncidentRule;
import software.ulpgc.controlpresencia.compliance.architecture.domain.LateRule;
import software.ulpgc.controlpresencia.compliance.architecture.domain.PendingClockOutRule;
import software.ulpgc.controlpresencia.compliance.architecture.usecases.ViewAllDailyReportsUseCase;
import software.ulpgc.controlpresencia.compliance.architecture.usecases.ViewAllPeriodReportsUseCase;
import software.ulpgc.controlpresencia.compliance.architecture.usecases.ViewDailyReportUseCase;
import software.ulpgc.controlpresencia.compliance.architecture.usecases.ViewPeriodReportUseCase;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.HttpAssignmentClient;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.HttpClockingClient;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.HttpEmployeeClient;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.HttpScheduleClient;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.Webservice;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.endpoints.ViewAllDailyReportsEndPoint;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.endpoints.ViewAllPeriodReportsEndPoint;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.endpoints.ViewDailyReportEndPoint;
import software.ulpgc.controlpresencia.compliance.infrastructure.adapters.endpoints.ViewPeriodReportEndPoint;

import java.time.Duration;
import java.util.List;

public class Main {
    static void main(String[] args) {
        new Webservice(args[0], Integer.parseInt(args[1]),
                new ViewDailyReportEndPoint(dailyReport(args)),
                new ViewPeriodReportEndPoint(new ViewPeriodReportUseCase(dailyReport(args))),
                new ViewAllDailyReportsEndPoint(allDailyReports(args)),
                new ViewAllPeriodReportsEndPoint(new ViewAllPeriodReportsUseCase(allDailyReports(args)))
        ).start();
    }

    private static ViewAllDailyReportsUseCase allDailyReports(String[] args) {
        return new ViewAllDailyReportsUseCase(new HttpEmployeeClient(args[5]), dailyReport(args));
    }

    private static ViewDailyReportUseCase dailyReport(String[] args) {
        return new ViewDailyReportUseCase(new HttpClockingClient(args[2]), new HttpAssignmentClient(args[3]), new HttpScheduleClient(args[4]), rules());
    }

    private static List<IncidentRule> rules() {
        return List.of(new AbsentRule(), new LateRule(Duration.ofMinutes(3)), new EarlyLeaveRule(), new PendingClockOutRule());
    }
}
