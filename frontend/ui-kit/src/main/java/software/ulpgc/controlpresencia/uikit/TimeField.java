package software.ulpgc.controlpresencia.uikit;

import javax.swing.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

public class TimeField extends JSpinner {
    public TimeField(LocalTime initial) {
        super(new SpinnerDateModel(dateOf(initial), null, null, Calendar.MINUTE));
        setEditor(new DateEditor(this, "HH:mm"));
        Theme.small(this);
    }

    public LocalTime time() {
        Date date = (Date) getValue();
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalTime().withSecond(0).withNano(0);
    }

    private static Date dateOf(LocalTime time) {
        return Date.from(time.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant());
    }
}
