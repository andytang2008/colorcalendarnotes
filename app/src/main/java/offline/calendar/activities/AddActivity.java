package offline.calendar.activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import offline.calendar.R;
import offline.calendar.adapters.CalendarViewPagerAdapter;

public class AddActivity extends AppCompatActivity {

    private EditText editTextContent;
    private Button buttonSave;

    private boolean modeInsert;
    String selectedDate;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        selectedDate = getIntent().getStringExtra("selectedDate");

        CalendarDatabaseHelper dbHelper = new CalendarDatabaseHelper(this);

       // SQLiteDatabase db = dbHelper.getWritableDatabase();

        editTextContent = findViewById(R.id.editTextContent);
        buttonSave = findViewById(R.id.buttonSave);


        int noteId = getIntent().getIntExtra("noteId", 0);
            NoteItem  noteItem = dbHelper.query(selectedDate);
            String content = noteItem.getContent(); // You'll need to implement this method in CalendarDatabaseHelper
            editTextContent.setText(content);
            if (content==null){
                modeInsert=true;
            }else
            {
                modeInsert=false;
            }


        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveRecord(dbHelper,selectedDate,modeInsert);



             Intent resultIntent = new Intent();
                resultIntent.putExtra("selectDataReturned", selectedDate);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
  }

    CalendarViewPagerAdapter adapter;

    List<NoteItem> notesList;
    private void saveRecord(  CalendarDatabaseHelper dbHelper, String selectedDate, Boolean modeInsert) {
        String content = editTextContent.getText().toString();
        Log.d("My Content in editactivity", "Content: " + content);
        Log.d("My selectedDate in editactivity", "selectedDate: " + selectedDate);

        String completed = "0";  // Set the default value for completed

        int noteId = getIntent().getIntExtra("noteId", 0);
        long newRowId = -1;

        if (noteId == 0) {
            // Insert new note
            //long newRowId = dbHelper.insertNote(content, completed);
            if (modeInsert) {
                 newRowId = dbHelper.insertNoteWithDate(content, completed, selectedDate);
            }else{
                 newRowId = dbHelper.updateNoteWithDate(content, "1", selectedDate);
            }


            if (newRowId != -1) {
               // Toast.makeText(this, "Record saved successfully", Toast.LENGTH_SHORT).show();
            } else {
                //Toast.makeText(this, "Error saving record", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Update existing note
            int affectedRows = dbHelper.updateNote(noteId, content, completed);

            if (affectedRows > 0) {
             //   Toast.makeText(this, "Record updated successfully", Toast.LENGTH_SHORT).show();
            } else {
               // Toast.makeText(this, "Error updating record", Toast.LENGTH_SHORT).show();
            }
        }
       // CalendarViewPagerAdapter.decorateSelection(selectedDate, true);


        //andy below 2 lines caused the code running in error when adding records. after commenting out, the errors is gone for null records in  mViewPager.findViewsWithText(output, tag, FIND_VIEWS_WITH_CONTENT_DESCRIPTION);
        //after commenting 2 lines below, after adding and editing the record, the current selector mouse, didn't reset up to the today (11/03/2023). it just stay on the modified day. very good.
      //  adapter = new CalendarViewPagerAdapter(getApplicationContext());
             //     adapter.decorateSelection(selectedDate, true);
       /* CalendarDatabaseHelper dbHelperM = new CalendarDatabaseHelper(getApplicationContext());
        notesList = dbHelperM.getAllNotes();
        CalendarMonthView CMV = new CalendarMonthView(getApplicationContext(),notesList);
        CMV.buildGridView(selectedMonth);*/
        /*Intent intent = new Intent(AddActivity.this, MainActivity.class);
        startActivity(intent);*/
    }
}
