package offline.calendar.views;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;

import java.util.List;

import offline.calendar.R;
import offline.calendar.activities.NoteItem;
import offline.calendar.interfaces.OnDayViewClickListener;
import offline.calendar.objects.CalendarDate;
import offline.calendar.objects.CalendarMonth;
import offline.calendar.utils.Utils;


public class CalendarMonthView extends FrameLayout implements View.OnClickListener {

    private GridLayout mGridLayout;
    private ViewGroup mLayoutDays;
    private OnDayViewClickListener mListener;
    private CalendarDate mSelectedDate;
    //private List<NoteItem> DataFromMainActivity = new ArrayList<NoteItem>();

    List<NoteItem> data;
    public CalendarMonthView(Context context, List<NoteItem> data) {
        super(context);
            this.data=data;
        for (NoteItem item : data) {
            Log.d("CalendarMonthView", "Item Content monthview constructor: " + item.getContent() + ", Timestamp: " + item.getTimeStamp());
        }


       // Toast.makeText(getContext(), "Size in CAlendarMonthView: " + data.size(), Toast.LENGTH_SHORT).show();
       // this.DataFromMainActivity = data;
      //  Toast.makeText(getContext(), "Number of records in CalendarMonthView: " + DataFromMainActivity.size(), Toast.LENGTH_SHORT).show();
       // Toast.makeText(getContext(), "Value of mark variable: " + mark, Toast.LENGTH_SHORT).show(); // Add this line
        init();
    }

    public void setOnDayViewClickListener(OnDayViewClickListener listener) {
        mListener = listener;
    }

    public void setSelectedDate(CalendarDate selectedDate) {
        mSelectedDate = selectedDate;
    }

    private void init() {
       // Toast.makeText(getContext(), "Number of records in CalendarMonthView: " + DataFromMainActivity.size(), Toast.LENGTH_SHORT).show();
        inflate(getContext(), R.layout.view_calendar_month, this);
        mGridLayout = (GridLayout) findViewById(R.id.view_calendar_month_grid);
        mLayoutDays = (ViewGroup) findViewById(R.id.view_calendar_month_layout_days);
    }

    public void buildView(CalendarMonth calendarMonth) {
        buildDaysLayout();
        buildGridView(calendarMonth);
    }

    private void buildDaysLayout() {
        String[] days;
        days = getResources().getStringArray(R.array.days_sunday_array);

        for (int i = 0; i < mLayoutDays.getChildCount(); i++) {
            TextView textView = (TextView) mLayoutDays.getChildAt(i);
            textView.setText(days[i]);
        }
    }

    public void buildGridView(CalendarMonth calendarMonth) {
        int row = CalendarMonth.NUMBER_OF_WEEKS_IN_MONTH;
        int col = CalendarMonth.NUMBER_OF_DAYS_IN_WEEK;
        mGridLayout.setRowCount(row);
        mGridLayout.setColumnCount(col);

        int screenWidth = Utils.getScreenWidth(getContext());
        int width = screenWidth / col;

        for (CalendarDate date : calendarMonth.getDays()) {
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = width;
            params.height = LayoutParams.WRAP_CONTENT;

            CalendarDayView dayView = new CalendarDayView(getContext(), date);
            dayView.setContentDescription(date.toString());
            dayView.setLayoutParams(params);
            dayView.setOnClickListener(this);
            decorateDayView(dayView, date, calendarMonth.getMonth());
            mGridLayout.addView(dayView);

            boolean dateExistsInDatabase = checkIfDateExistsInDatabase(date); //GPT added check  whether some day has content in database.
            //boolean isToday=checkIsToday(date);
            boolean isToday = date.isToday();  //GPT date is the instance of CalenderDate which has a method named isToday()
            // If the date exists, change the background color
            if (dateExistsInDatabase) {
               // dayView.setBackgroundColor(getResources().getColor(R.color.app_red));
                dayView.setGreenSolidOvalBackground();
                if (isToday) {    //if it is today, just put background color to red
                    dayView.setRedSolidOvalBackground();
                }else{

                }
            }else{ // if date is not in data, set it in black. Andy added for onresume() in mainactivity.
             dayView.unsetPurpleSolidOvalBackground();
              //  dayView.setYelllowSolidOvalBackground();
            }
           // mGridLayout.addView(dayView);
        }
    }

    private boolean checkIfDateExistsInDatabase(CalendarDate date) {  //GPT added to check whether some day has content in database.
        // Iterate through your List<NoteItem> and check if 'date' exists

        Log.d("CheckDateInDatabasexxx", "Calendar month view Data size: " + data.size());
        for (NoteItem item : data) {
            if (item.getTimeStamp().equals(date.toString())) {
                Log.d("CheckDateInDatabasexxx", "Item Timestamp  bbbbb: " + item.getTimeStamp());
                return true;
            }
        }
        return false;
    }

    private void decorateDayView(CalendarDayView dayView, CalendarDate day, int month) {
        if (day.getMonth() != month) {
            dayView.setOtherMothTextColor();
        } else {
            dayView.setThisMothTextColor();
        }

        if (mSelectedDate != null && mSelectedDate.isDateEqual(day)) {
         //   dayView.setPurpleSolidOvalBackground();
            dayView.setRedSolidOvalBackground();  // if you use setGreenSolidOvalBackground() the default today will be green.
        } else {
            dayView.unsetPurpleSolidOvalBackground();
        }
    }

    @Override
    public void onClick(View view) {
        if (mListener != null) {
            mListener.onDayViewClick((CalendarDayView) view);
        }
    }
}
