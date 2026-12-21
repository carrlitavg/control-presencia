package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

public class DateField extends JSpinner {
    public DateField(LocalDate initial) {
        super(new SpinnerDateModel(dateOf(initial), null, null, Calendar.DAY_OF_MONTH));
        setEditor(new DateEditor(this, "dd/MM/yyyy"));
        Theme.small(this);
    }

    public LocalDate date() {
        Date date = (Date) getValue();
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private static Date dateOf(LocalDate date) {
        return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
