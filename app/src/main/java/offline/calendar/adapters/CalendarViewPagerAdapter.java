package offline.calendar.adapters;

//import android.support.v4.view.PagerAdapter;
//import android.support.v4.view.ViewPager;

import static android.view.View.FIND_VIEWS_WITH_CONTENT_DESCRIPTION;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import offline.calendar.activities.CalendarDatabaseHelper;
import offline.calendar.activities.MainActivity;
import offline.calendar.activities.NoteItem;
import offline.calendar.interfaces.OnDateSelectedListener;
import offline.calendar.interfaces.OnDayViewClickListener;
import offline.calendar.objects.CalendarDate;
import offline.calendar.objects.CalendarMonth;
import offline.calendar.views.CalendarDayView;
import offline.calendar.views.CalendarMonthView;

public class CalendarViewPagerAdapter extends PagerAdapter implements OnDayViewClickListener {

    private ViewPager mViewPager;
    private List<CalendarMonth> mData;
    private CalendarDate mSelectedDate;
    private OnDateSelectedListener mListener;

    private Context ContextFromMainActivity;
   // private List<NoteItem> DataFromMainActivity = new ArrayList<NoteItem>();
    public List<NoteItem> noteItemList = new ArrayList<>();
   // private List<NoteItem> noteItemList3 = new ArrayList<>();

  /*  private List<NoteItem> noteItemList2 = Arrays.asList(
            new NoteItem(1, "First note", "0", "2023-10-30"),
            new NoteItem(2, "Second note", "0", "2023-10-31"),
            new NoteItem(3, "Third note", "0", "2023-11-01")
    );*/

    public CalendarViewPagerAdapter(Context context,List<NoteItem> data) {
        //this.DataFromMainActivity = data;
        this.noteItemList.addAll(data);
        Log.d("--noteItemList Type", noteItemList.getClass().getName());
        //Toast.makeText(context, "Size in noteItemList CalendarViewPagerAdapter: " + noteItemList.size(), Toast.LENGTH_SHORT).show();
        //int size = noteItemList.size();
        // Toast.makeText(context, "Size in noteItemList: " + size, Toast.LENGTH_SHORT).show();
        //Toast.makeText(context, "Number of records in noteItemList in CalendarViewPagerAdapter: " + noteItemList.size(), Toast.LENGTH_SHORT).show();
        ContextFromMainActivity = context;
        //Toast.makeText(ContextFromMainActivity, "Number of records in CalendarViewPagerAdapter: " + DataFromMainActivity.size(), Toast.LENGTH_SHORT).show();
        }

    public CalendarViewPagerAdapter(List<CalendarMonth> list, ViewPager viewPager) {
        mData = list;
        mViewPager = viewPager;
        mSelectedDate = new CalendarDate(Calendar.getInstance());
    }

    public CalendarViewPagerAdapter(ViewPager viewPager) {
        mViewPager = viewPager;
    }
    MainActivity mainActivity;

    List<NoteItem> notesList;
    @Override
    public Object instantiateItem(ViewGroup container, int position ) {

        CalendarMonth month = mData.get(position);
        // System.out.println("noteItemList size noteItemList instantiateItem0 "+noteItemList.size());
        // Toast.makeText(mContext, "Size in noteItemList instantiateItem: " + noteItemList.size(), Toast.LENGTH_SHORT).show();
        // Toast.makeText(container.getContext(), "Size in noteItemList instantiateItem: " + noteItemList.size(), Toast.LENGTH_SHORT).show();
        //List<NoteItem> noteItemList4 = new ArrayList<>();
        CalendarDatabaseHelper dbHelper = new CalendarDatabaseHelper(container.getContext());
        notesList = dbHelper.getAllNotes();
      //  Toast.makeText(container.getContext(), "*Total items in noteItemList*: " + notesList.size(), Toast.LENGTH_SHORT).show();
       // Toast.makeText(container.getContext(), "Size in noteItemList instantiateItem: " + notesList.size(), Toast.LENGTH_SHORT).show();
        CalendarMonthView monthView = new CalendarMonthView(container.getContext(), notesList);
         //GPT change the calendar day color with data in database.
        //CalendarMonthView monthView2 = new CalendarMonthView(container.getContext(),noteItemList, mark);
        monthView.setSelectedDate(mSelectedDate);
        monthView.setOnDayViewClickListener(this);
        monthView.buildView(month);
        (container).addView(monthView, 0);
        monthView.setTag(month);
        return monthView;
        //CalendarMonthView monthView = new CalendarMonthView(container.getContext(), DataFromMainActivity);
    }

    @Override
    public int getCount() {
        return mData.size();
    }

    @Override
    public void destroyItem(ViewGroup collection, int position, Object view) {
        collection.removeView((View) view);
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
      //  MainActivity mainActivity = (MainActivity) view.getContext();
        return view == object;
    }

    @Override
    public int getItemPosition(Object object) {
        View view = (View) object;
        CalendarMonth month = (CalendarMonth) view.getTag();
        int position = mData.indexOf(month);

        if (position >= 0) {
            return position;
        } else {
            return POSITION_NONE;
        }
    }

    public void addNext(CalendarMonth month) {
        mData.add(month);
        notifyDataSetChanged();
    }

    public void addPrev(CalendarMonth month) {
        mData.add(0, month);
        notifyDataSetChanged();
    }

    public String getItemPageHeader(int position) {
        return mData.get(position).toString();
    }

    public CalendarMonth getItem(int position) {
        return mData.get(position);
    }

    public void setOnDateSelectedListener(OnDateSelectedListener listener) {
        mListener = listener;

        if (mListener != null) {
            mListener.onDateSelected(
                    new CalendarDate(mSelectedDate)
            );
        }
    }
    private Context mContext;

    public CalendarViewPagerAdapter(Context context) {
        mContext = context;
    }

    @Override
    public void onDayViewClick(CalendarDayView view) {
        mainActivity = (MainActivity) view.getContext();
        // unset old selection
        //Toast.makeText(mainActivity, "**decorateSelection 1st call**: " + mSelectedDate, Toast.LENGTH_SHORT).show();
        Log.d("my onDayViewClick", "**decorateSelection 1st call**:");
        decorateSelection(mSelectedDate.toString(), false);

        // set new selection
        mSelectedDate = view.getDate();

        //Toast.makeText(mainActivity, "**decorateSelection 2nd call**: " + mSelectedDate, Toast.LENGTH_SHORT).show();
        Log.d("my onDayViewClick", "**decorateSelection 2nd call**:");
        decorateSelection(mSelectedDate.toString(), true);

        Log.d("Calendar date selected", mSelectedDate.toString());
        if (mListener != null) {
            mListener.onDateSelected(
                    new CalendarDate(mSelectedDate)
            );
        }
   }
    public void decorateSelection(String tag, boolean isSelected) {
        //private void decorateSelection(String tag, boolean isSelected) {
       // Toast.makeText(mainActivity, "**decorateSelection Happened**: " + tag, Toast.LENGTH_SHORT).show();

        Log.d("my onDayViewClick", "**decorateSelection Happened**:");
        ArrayList<View> output = new ArrayList<>();
        mViewPager.findViewsWithText(output, tag, FIND_VIEWS_WITH_CONTENT_DESCRIPTION);

         Log.d("Debug", "Number of views found: " + output.size());

        for (View outputView : output) {
            Log.d("Debug", "Processing view: " + outputView.toString());
            CalendarDayView dayView = (CalendarDayView) outputView;
                if (isSelected) {

                   // dayView.setPurpleSolidOvalBackground();
                    dayView.setRedSolidOvalBackground();
                } else {
                   //      dayView.unsetPurpleSolidOvalBackground();
                    CalendarDate datePrevouslyClicked = dayView.getDate();
                    String dateString = datePrevouslyClicked.toString();
                 //   Toast.makeText(mainActivity, dateString, Toast.LENGTH_SHORT).show();  //it will display the previous day user clicked.
                    if (dateExistsInDatabase(datePrevouslyClicked)) {
                        dayView.setGreenSolidOvalBackground();
                    } else {
                        dayView.unsetPurpleSolidOvalBackground();
                    }
                }
            }

        }

    private boolean dateExistsInDatabase(CalendarDate datePrevouslyClicked) {
        //Toast.makeText(mainActivity, "**Date Previously Clicked**: " + datePrevouslyClicked.toString(), Toast.LENGTH_SHORT).show();
        Log.d("my onDayViewClick", "**Date Previously Clicked**:");

        //reinitialize the database to noteList, if directly using memory notesList,not from the database, it will has some conflict.
        CalendarDatabaseHelper dbHelper = new CalendarDatabaseHelper(mViewPager.getContext());
        notesList = dbHelper.getAllNotes();
        Log.d("my onDayViewClick", "Pager adapter Number of items in notesList: " + notesList.size());
        for (NoteItem item : notesList) {
            if (item.getTimeStamp().equals(datePrevouslyClicked.toString())) {
                return true;
            }
        }
        return false;
    }

}

  /*int mPreviousColor;
    private void decorateSelection(String tag, boolean isSelected) {
        ArrayList<View> output = new ArrayList<>();
        mViewPager.findViewsWithText(output, tag, FIND_VIEWS_WITH_CONTENT_DESCRIPTION);
        for (View outputView : output) {
            CalendarDayView dayView = (CalendarDayView) outputView;
            if (isSelected) {
                 mPreviousColor = dayView.getCurrentColor();
                dayView.setPurpleSolidOvalBackground();
            } else {
                if (mPreviousColor != -1) {
                   // dayView.unsetPurpleSolidOvalBackground();
                    dayView.setBackgroundColor(mPreviousColor);
                    mPreviousColor = -1;
                }
            }

        }*/


 /*   public void decorateAfterDeleteSelection(String selectedDate, boolean isSelected) {
        // Log.d("Child Count", mViewPager.getChildCount());
      Toast.makeText(mContext, "Child Count: "+selectedDate,Toast.LENGTH_SHORT).show();

        CalendarDate calendarDate = getCalendarDateFromString(selectedDate);
        CalendarDayView calendarDayView = new CalendarDayView(mContext, calendarDate);

        calendarDayView.unsetPurpleSolidOvalBackground();
    }*/
