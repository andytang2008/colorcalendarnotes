package offline.calendar.interfaces;

import offline.calendar.activities.NoteItem;
import offline.calendar.objects.CalendarDate;

/**
 * Created by ShirlyKadosh on 4/20/17.
 */

public interface OnDateSelectedListener {

    void onClick(int position, NoteItem model);

    void onDateSelected(CalendarDate date);
}
