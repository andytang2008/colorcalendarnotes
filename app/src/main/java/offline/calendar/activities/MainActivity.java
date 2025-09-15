package offline.calendar.activities;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Calendar;
import java.util.List;

import offline.calendar.R;
import offline.calendar.adapters.CalendarViewPagerAdapter;
import offline.calendar.interfaces.OnDateSelectedListener;
import offline.calendar.objects.CalendarDate;
import offline.calendar.objects.CalendarMonth;
import offline.calendar.views.CalendarMonthView;
import offline.calendar.views.CustomCalendarView;

public class MainActivity extends AppCompatActivity implements OnDateSelectedListener {

    private CalendarDatabaseHelper mDB;
    private TextView mTextDay;
    private TextView mTextDayOfWeek;
    private CustomCalendarView mCustomCalendar;
    private CalendarDatabaseHelper dbHelper;

    private String mSelectedDate;
    CalendarMonth selectedMonth;

    private RecyclerView mRecyclerView;
    //private WordListAdapter mAdapter;
    private NotesAdapter mAdapter;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {  //import android.view.menu Andy
        //getMenuInflater().inflate(R.menu.main_menu, menu);
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_search) {
            Intent intent = new Intent(getBaseContext(), SearchActivity.class); //Andy changed from   Intent intent = new Intent(getBaseContext(), dict.offline.dictionary_wordlist4.SearchActivity.class);
            startActivity(intent);
            return true;
        } else if (id == R.id.action_search2) {
            Intent intent = new Intent(getBaseContext(), SearchActivity.class); //Andy changed from   Intent intent = new Intent(getBaseContext(), dict.offline.dictionary_wordlist4.SearchActivity.class);
            startActivity(intent);
            return true;
        }else if (id == R.id.all_notes_records) {
            openAllNotesDisplay(mSelectedDate);
            return true;
        }        else if (id == R.id.action_privacy_policy) {
            openPrivacyPolicy();
            return true;
        }else if (id == R.id.action_help) {
            openHelpPage();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    public void onAddButtonClick(View view) {
        // Add your logic for handling the "Add/Edit" button click event here
        //Toast.makeText(this, "Button clicked", Toast.LENGTH_SHORT).show();
       // addAddButton(mainActivity, view);
    }

    List<NoteItem> notesList;

  @Override
    public void onClick(int position, NoteItem model) {
      //  Intent intent = new Intent(MainActivity.this, ActivityTraditionalEdit.class);
     //   intent.putExtra("noteId", model.getId());
      //  intent.putExtra("content", model.getContent());
       // startForResult(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mAdapter = new NotesAdapter(this);

        //      //mToolbar = (Toolbar) findViewById(R.id.toolbar);
        //    setSupportActionBar(mToolbar);
        //   getSupportActionBar().setDisplayShowTitleEnabled(false);

        Log.d("xxxMainActivity", "onCreate called");
        mTextDay = (TextView) findViewById(R.id.activity_main_text_day_of_month);
        mTextDayOfWeek = (TextView) findViewById(R.id.activity_main_text_day_of_week);
        mCustomCalendar = (CustomCalendarView) findViewById(R.id.activity_main_view_custom_calendar);
        mCustomCalendar.setOnDateSelectedListener(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        CalendarDatabaseHelper dbHelperM = new CalendarDatabaseHelper(getApplicationContext());
        notesList = dbHelperM.getAllNotes();
     //   Toast.makeText(this, "Number of NoteItems: " + notesList.size(), Toast.LENGTH_SHORT).show();
        CalendarViewPagerAdapter adapter = new CalendarViewPagerAdapter(this, notesList);



    }

   /* @Override
    protected void onResume() {
        super.onResume();
        reloadData();
    }*/

    private void reloadData() {

        CalendarDatabaseHelper dbHelperM = new CalendarDatabaseHelper(getApplicationContext());
        notesList = dbHelperM.getAllNotes();
        // Toast.makeText(this, "Reloaded data. Number of NoteItems: " + notesList.size(), Toast.LENGTH_SHORT).show();
        Log.d("MainActivity", "Reloaded data. Number of NoteItems: " + notesList.size());
        //   Toast.makeText(this, "Number of NoteItems: " + notesList.size(), Toast.LENGTH_SHORT).show();
       CalendarViewPagerAdapter adapter = new CalendarViewPagerAdapter(this, notesList);
    //    ViewPager viewPager = findViewById(R.id.activity_main_view_pager); // Replace with your ViewPager's ID
   //    viewPager.setAdapter(adapter);

        /*CalendarViewPagerAdapter adapter = new CalendarViewPagerAdapter(getSupportFragmentManager(), fragmentsList);
        ViewPager viewPager = findViewById(R.id.activity_main_view_pager);
        viewPager.setAdapter(adapter);*/
        //viewPager.setAdapter(adapter);
        //adapter.notifyDataSetChanged();

        String targetDate = "12/13/2023";
        for (NoteItem note : notesList) {
            Log.d("MainActivity:", "for loop running.");
            if (note.getTimeStamp().equals(targetDate)) {
                // Assuming there is a method getContent() in NoteItem class
                String content = note.getContent();

                Log.d("MainActivity", "note.getTimeStamp().equals(targetDate): happened.");
                Log.d("MainActivity", "Content for " + targetDate + ": " + content);
                // Toast.makeText(this, "note.getTimeStamp().equals(targetDate)" + ": happened." , Toast.LENGTH_SHORT).show();
                // Toast.makeText(this, "Content for " + targetDate + ": " + content, Toast.LENGTH_SHORT).show();
                break;  // Stop iterating once the first matching date is found
            }
        }

        /// adapter.setViewPager(mViewPager);
        //  mViewPager.setAdapter(adapter);
        Log.d("CalendarMonthView", "Before building view - notesList count: " + notesList.size());
        for (NoteItem item : notesList) {
            Log.d("before CalendarMonthView", "Itemxx Timestamp: " + item.getTimeStamp());
        }

        CalendarMonthView CMV = new CalendarMonthView(getApplicationContext(),notesList);
        Log.d("CalendarMonthView", "Selected Monthxxx: " + selectedMonth);
        CMV.buildView(selectedMonth);

     //   ViewPager viewPager = findViewById(R.id.activity_main_view_pager); // Replace with your ViewPager's ID
    //    viewPager.setAdapter(adapter);
        //  CMV.buildGridView(selectedMonth);
    }
    private static final int REQUEST_CODE_ADD_ACTIVITY = 1;


    @Override
    public void onDateSelected(CalendarDate date) {
        mTextDay.setText(date.dayToString());
        mTextDayOfWeek.setText(date.dayOfWeekToStringName());
        mSelectedDate = date.toString();
        displayNotes(mSelectedDate);
       //Toast.makeText(this, "Selected Date: " + date.toString(), Toast.LENGTH_SHORT).show();

        Calendar calendar = Calendar.getInstance();
        calendar.set(date.getYear(), date.getMonth(), 1);
       selectedMonth = new CalendarMonth(calendar);

        Button editButton = findViewById(R.id.myEditButton);
        // Set an OnClickListener
        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle button click here

                Toast.makeText(MainActivity.this, "Edit Button Clicked", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, AddActivity.class);
                intent.putExtra("selectedDate", mSelectedDate);
                addActivityLauncher.launch(intent);
            }
        });

       Button deleteButton = findViewById(R.id.myDeleteButton);
       /* deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Delete Button Clicked", Toast.LENGTH_SHORT).show();
               // Toast.makeText(getApplicationContext(), "Selected Date: " + mSelectedDate, Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, DeleteActivityForMainActivity.class);
                intent.putExtra("selectedDate", mSelectedDate);

              //  startActivity(intent); //directly call delete activity without use ActivityResultLauncher
                deleteActivityLauncher.launch(intent);
            }
        });*/

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Confirm Delete");
                builder.setMessage("Are you sure you want to delete?");

                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User clicked "Yes", perform the delete action here
                        Intent intent = new Intent(MainActivity.this, DeleteActivityForMainActivity.class);
                        intent.putExtra("selectedDate", mSelectedDate);
                        deleteActivityLauncher.launch(intent);
                    }
                });

                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // User clicked "No", do nothing or dismiss the dialog
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });
    }



   private ActivityResultLauncher<Intent> deleteActivityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();  //We cannot use data directly, GPT , we have to use intent
                    // Handle the result if needed
                    String dateFromEditActivity = data.getStringExtra("selectDataReturned");
                  //  Toast.makeText(this, "Deleted Selected Date: " + dateFromEditActivity, Toast.LENGTH_SHORT).show();
                    Log.d("***delete SelectedDate***", "SelectedDate: " + dateFromEditActivity);
                    //MainActivity mainActivity = (MainActivity) getApplicationContext();
                  // CalendarDatabaseHelper dbHelper= new CalendarDatabaseHelper(getApplicationContext());
                    //CalendarDatabaseHelper   dbHelper = new CalendarDatabaseHelper(this);
                // NoteItem  noteItem = dbHelper.query(dateFromEditActivity); //you already delete the date from database., no way to query from database again.
                    //   MainActivity mainActivity = (MainActivity) getApplicationContext();
                    TextView textViewIDx = findViewById(R.id.textViewID);
                    Log.d("TextViewID", "Value: " + textViewIDx);
                    TextView textViewContentx = findViewById(R.id.textViewContent);
                    TextView textViewTimestampx = findViewById(R.id.textViewTimestamp);

                    textViewIDx.setText("ID: " + 0);
                    textViewContentx.setText("Content: " + "");
                    textViewTimestampx.setText("Timestamp: " + "");
                }
              /*  CalendarDatabaseHelper dbHelperM = new CalendarDatabaseHelper(getApplicationContext());
                notesList = dbHelperM.getAllNotes();
                CalendarMonthView CMV = new CalendarMonthView(getApplicationContext(),notesList);
                CMV.buildGridView(selectedMonth);*/

            }
    );
  CalendarViewPagerAdapter adapter;
    private ActivityResultLauncher<Intent> addActivityLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {

                    Intent data = result.getData();  //We cannot use data directly, GPT , we have to use intent
                    // Handle the result if needed
                    String dateFromEditActivity = data.getStringExtra("selectDataReturned");

                    Log.d("***SelectedDate***", "SelectedDate: " + dateFromEditActivity);
                    //MainActivity mainActivity = (MainActivity) getApplicationContext();
                    //    CalendarDatabaseHelper dbHelper= new CalendarDatabaseHelper(mainActivity);

                    CalendarDatabaseHelper   dbHelper = new CalendarDatabaseHelper(this);
                    NoteItem  noteItem = dbHelper.query(dateFromEditActivity);

                    Log.d("***NoteItem***", "Content: " + noteItem.getContent());

                    //getWindow().getDecorView().invalidate();
                    //Log.d("***SelectedDate***", "SelectedDate: " + selectedDate);

                    Log.d("NoteItem***", "********************: " + noteItem.getId());
                    Log.d("NoteItem***", "ID: " + noteItem.getId());
                    Log.d("NoteItem***", "Content: " + noteItem.getContent());
                    Log.d("NoteItem***", "Timestamp: " + noteItem.getTimeStamp());
                    // Update TextViews with noteItem information

                    //   MainActivity mainActivity = (MainActivity) getApplicationContext();
                    TextView textViewIDx = findViewById(R.id.textViewID);
                    Log.d("TextViewID", "Value: " + textViewIDx);
                    TextView textViewContentx = findViewById(R.id.textViewContent);
                    TextView textViewTimestampx = findViewById(R.id.textViewTimestamp);

                    if (noteItem.getId()!=0){
                        textViewIDx.setText("ID: " + noteItem.getId());
                        textViewContentx.setText("Content: " + noteItem.getContent());
                        textViewTimestampx.setText("Timestamp: " + noteItem.getTimeStamp());
                    }else{

                        textViewIDx.setText("ID: " + 0);
                        textViewContentx.setText("Content: " + "");
                        textViewTimestampx.setText("Timestamp: " + "");
                    }
   //Be careful  next 2 lines can cause the mouse pointer return to default curentl day.
                   // adapter = new CalendarViewPagerAdapter(this);

                  //  adapter = (CalendarViewPagerAdapter) mViewPager.getAdapter();
                    //adapter = new CalendarViewPagerAdapter(this);
                  // adapter.decorateSelection(dateFromEditActivity, false);
                    CalendarDatabaseHelper dbHelperM = new CalendarDatabaseHelper(getApplicationContext());
                    notesList = dbHelperM.getAllNotes();
                    CalendarMonthView CMV = new CalendarMonthView(getApplicationContext(),notesList);
                    CMV.buildGridView(selectedMonth);

                }
     });

  /*  @Override //don't use this one, this one is deprecated by android.
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_ADD_ACTIVITY) {
            if (resultCode == RESULT_OK) {
                // Data received from AddActivity
                String dateFromEditActivity = data.getStringExtra("selectDataReturned");

                Log.d("***SelectedDate***", "SelectedDate: " + dateFromEditActivity);
                //MainActivity mainActivity = (MainActivity) getApplicationContext();
            //    CalendarDatabaseHelper dbHelper= new CalendarDatabaseHelper(mainActivity);

                CalendarDatabaseHelper   dbHelper = new CalendarDatabaseHelper(this);
                NoteItem  noteItem = dbHelper.query(dateFromEditActivity);

                Log.d("***NoteItem***", "Content: " + noteItem.getContent());

                //getWindow().getDecorView().invalidate();
                //Log.d("***SelectedDate***", "SelectedDate: " + selectedDate);

                Log.d("NoteItem***", "********************: " + noteItem.getId());
                Log.d("NoteItem***", "ID: " + noteItem.getId());
                Log.d("NoteItem***", "Content: " + noteItem.getContent());
                Log.d("NoteItem***", "Timestamp: " + noteItem.getTimeStamp());
                // Update TextViews with noteItem information

             //   MainActivity mainActivity = (MainActivity) getApplicationContext();
                TextView textViewIDx = findViewById(R.id.textViewID);
                Log.d("TextViewID", "Value: " + textViewIDx);
                TextView textViewContentx = findViewById(R.id.textViewContent);
                TextView textViewTimestampx = findViewById(R.id.textViewTimestamp);

                if (noteItem.getId()!=0){
                    textViewIDx.setText("ID: " + noteItem.getId());
                    textViewContentx.setText("Content: " + noteItem.getContent());
                    textViewTimestampx.setText("Timestamp: " + noteItem.getTimeStamp());
                }else{

                    textViewIDx.setText("ID: " + 0);
                    textViewContentx.setText("Content: " + "");
                    textViewTimestampx.setText("Timestamp: " + "");
                }
                // Update UI or perform any other actions
            }
        }
    }*/

    public void displayNotes(String mSelectedDate ){
        CalendarDatabaseHelper dbHelper2 = new CalendarDatabaseHelper(getApplicationContext());
        NoteItem  noteItem = dbHelper2.query(mSelectedDate);
        Log.d("NoteItem***", "********************: " + noteItem.getId());
        Log.d("NoteItem", "ID: " + noteItem.getId());
        Log.d("NoteItem", "Content: " + noteItem.getContent());
        Log.d("NoteItem", "Timestamp: " + noteItem.getTimeStamp());
        // Update TextViews with noteItem information
        TextView textViewID = findViewById(R.id.textViewID);
        Log.d("TextViewID", "Value: " + textViewID);
        TextView textViewContent = findViewById(R.id.textViewContent);
        TextView textViewTimestamp = findViewById(R.id.textViewTimestamp);
        if (noteItem.getId()!=0){
            textViewID.setText("ID: " + noteItem.getId());
            textViewContent.setText("Content: " + noteItem.getContent());
            textViewTimestamp.setText("Timestamp: " + noteItem.getTimeStamp());
        }else{

            textViewID.setText("ID: " + 0);
            textViewContent.setText("Content: " + "");
            textViewTimestamp.setText("Timestamp: " + "");
        }
    }
    private void openAllNotesDisplay(String mSelectedDate) {
        Intent intent = new Intent(this, DisplayNotesActivity.class);
        startActivity(intent);
        finish(); //GPT shut down the mainactivity after launch the displaynotesActivity.
    }
    private void openPrivacyPolicy() {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/dunkenzhao/colorCalendarNotes/blob/main/Privacy_Policy_v1.1.md"));
        startActivity(browserIntent);
    }
    private void openHelpPage() {
        Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/dunkenzhao/colorCalendarNotes/blob/main/Help.md"));
        startActivity(browserIntent);
    }
}
