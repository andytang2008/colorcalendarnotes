package offline.calendar.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import offline.calendar.R;
import offline.calendar.adapters.CalendarViewPagerAdapter;

public class DeleteActivityForMainActivity extends Activity {
    CalendarViewPagerAdapter adapter2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        String selectedDate = getIntent().getStringExtra("selectedDate");
     //   adapter2 = new CalendarViewPagerAdapter(getApplicationContext());
      //  adapter2.decorateAfterDeleteSelection(selectedDate, true);
        CalendarDatabaseHelper dbHelper = new CalendarDatabaseHelper(getApplicationContext());
        dbHelper.deleteNote(selectedDate);
        // Create a new Intent to send back the selected date
        Intent resultIntent = new Intent();
        resultIntent.putExtra("selectDataReturned", selectedDate);
        setResult(Activity.RESULT_OK, resultIntent);
        finish();

        //GPT and andy: attention if you put below 2 lines before finish(), after you delete a day's data in dayview, the default chose date will go to today with red color.
       //Intent intent = new Intent(DeleteActivityForMainActivity.this, MainActivity.class);
      //  startActivity(intent);


    }
}