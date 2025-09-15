package offline.calendar.activities;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Date;
import java.util.List;
import java.util.Locale;

import offline.calendar.R;

public class DisplayNotesActivity extends AppCompatActivity {
    private Button buttonAdd;
    private CalendarDatabaseHelper dbHelper;

    private LayoutInflater mInflater;
    private NotesAdapter mAdapter;

    private NotesAdapter adapter;
  /*  @Override
    protected void onResume() {
        super.onResume();
        // Reload the data in displayNotesActivity here
    }
*/

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_display_notes, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_search) {
            Intent intent = new Intent(getBaseContext(), SearchActivity.class); //Andy changed from   Intent intent = new Intent(getBaseContext(), dict.offline.dictionary_wordlist4.SearchActivity.class);
            startActivity(intent);
            return true;
        }

        if (id == R.id.action_search2) {
            Intent intent = new Intent(getBaseContext(), SearchActivity.class); //Andy changed from   Intent intent = new Intent(getBaseContext(), dict.offline.dictionary_wordlist4.SearchActivity.class);
            startActivity(intent);
            return true;
        }
        if (id == R.id.action_quit) {
            // Create an Intent for MainActivity
            Intent mainIntent = new Intent(DisplayNotesActivity.this, MainActivity.class);
            startActivity(mainIntent);
            // Finish the current activity (DisplayNotesActivity)
            finish();
            return true;
        }

        // Handle other menu items if needed

        return super.onOptionsItemSelected(item);
    }

    /*@Override  //deprecated
    public void onBackPressed() {
        // Create an Intent for MainActivity
        Intent mainIntent = new Intent(this, MainActivity.class);
        startActivity(mainIntent);

        // Finish the current activity (DisplayNotesActivity)
        finish();
        super.onBackPressed();
    }*/

    List<NoteItem> noteItems;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_notes);
        mAdapter = new NotesAdapter(this);

        Toolbar toolbar_display_notes = findViewById(R.id.toolbar_display_notes);
        setSupportActionBar(toolbar_display_notes);

        dbHelper = new CalendarDatabaseHelper(this);
        // CalendarDatabaseHelper.getInstance(this).open();
        dbHelper.open();
         noteItems = dbHelper.getAllNotes();
        dbHelper.close();
        //  CalendarDatabaseHelper.getInstance(this).close();


        RecyclerView recyclerView = findViewById(R.id.recycler_view_notes);
        adapter = new NotesAdapter(noteItems, this, mInflater);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAddRecordPopup(fab);
            }
        });

        OnBackPressedCallback callback = new OnBackPressedCallback(true /* enabled by default */) {
            @Override
            public void handleOnBackPressed() {
                // Create an Intent for MainActivity
                Intent mainIntent = new Intent(DisplayNotesActivity.this, MainActivity.class);
                startActivity(mainIntent);

                // Finish the current activity (DisplayNotesActivity)
                finish();
            }
        };
        // Add the callback to the OnBackPressedDispatcher
        getOnBackPressedDispatcher().addCallback(this, callback);

    }

    //List<NoteItem> notesList;


   public void startForResult(Intent intent) {
        int i = 1;
        if (intent != null && intent.resolveActivity(getPackageManager()) != null) {
            // The intent is valid and has a target component
            Log.d("StartForResult", "Activity result launcher Item1 clicked!");
            editActivityResultLaunch.launch(intent);
        } else {
            // The intent is either null or doesn't have a valid target component
            Log.e("StartForResult", "Invalid intent!");
        }
    }

    /*public void startForResult(Intent intent) {
        if (intent != null && intent.resolveActivity(getPackageManager()) != null) {

            String SAVE_DELETE_REQUEST_CODE = intent.getStringExtra("SAVE_DELETE_REQUEST_CODE");
            Log.e("SAVE_DELETE_REQUEST_CODE:", SAVE_DELETE_REQUEST_CODE);
            // The intent is valid and has a target component
            if (SAVE_DELETE_REQUEST_CODE.equals("0")) {
                editActivityResultLaunch.launch(intent);
            } else if (SAVE_DELETE_REQUEST_CODE.equals("1")) {
                deleteActivityResultLaunch.launch(intent);
            } else {
                Log.e("StartForResult", "Invalid request code!");
            }
        } else {
            // The intent is either null or doesn't have a valid target component
            Log.e("StartForResult", "Invalid intent!");
        }
    }*/

  /*  private final ActivityResultLauncher<Intent> deleteActivityResultLaunch = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();
                    if (data != null) {
                        String deletedNoteId = data.getStringExtra("deletedNoteId");
                        String DELETE_REQUEST_CODE = data.getStringExtra("DELETE_REQUEST_CODE");

                        // Handle the result of the delete operation here
                        if (DELETE_REQUEST_CODE.equals("1")) {
                            // The delete operation was successful
                            // Use deletedNoteId if needed
                        } else {
                            // The delete operation was canceled or failed
                        }
                    }
                }
            }
    );*/

    private MainActivity mainActivity;

    public void setMainActivity(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
    }
    public ActivityResultLauncher<Intent> editActivityResultLaunch = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    //Toast.makeText(getApplicationContext(), " Activity result laugcher Item 2 clicked!", Toast.LENGTH_SHORT).show();
                    Log.d("ActivityResult", "Activity result launcher Item 2 clicked!");
                    Log.d("ActivityResult", "Result code: " + result.getResultCode());
                    Intent data = result.getData();
                   // if (result.getResultCode() ==  Activity.RESULT_OK) {
                    if (result.getResultCode() ==  Activity.RESULT_OK) {
                       // Intent data = result.getData();

                        // Extract note-related data from the Intent
                        int noteId = data.getIntExtra("noteId", -1);
                        int position = data.getIntExtra("positionList", -1);
                      //  String updatedContent = data.getStringExtra("updatedContent");
                        String updatedContent = data.getStringExtra("updatedContent");
                        Log.d("ActivityResult", "Updated content: " + updatedContent);

                        Log.d("ActivityResult", "Note ID: " + noteId);
                        Log.d("ActivityResult", "Is updatedContent empty: " + TextUtils.isEmpty(updatedContent));
                        // Update the database.
                        if (noteId != -1 && !TextUtils.isEmpty(updatedContent)) {
                            // Use your dbHelper to update or insert the content
                            int affectedRows = dbHelper.updateNote(noteId, updatedContent, "0");

                            if (affectedRows > 0) {
                                Log.d("ActivityResult", "Content saved!");
                            } else {
                                Log.d("ActivityResult", "Content saved!");
                            }

                            //finish();

                            // Refresh the UI (assuming mAdapter is your NotesAdapter)
                            NoteItem updatedNoteItem = dbHelper.query(noteId);
                            Log.d("DisplayNotesActivity", "Before update - ID: " + updatedNoteItem.getId() + ", Content: " + updatedNoteItem.getContent());
                            noteItems.set(position, updatedNoteItem);
                            Log.d("DisplayNotesActivity", "Before update - ID: " + updatedNoteItem.getId() + ", Content: " + updatedNoteItem.getContent());
                            adapter.notifyItemChanged(position); //GPT use adapter, don't use madapter.
                            //mAdapter.notifyDataSetChanged();
                        } else {
                            Log.d("ActivityResult", "Invalid data received");
                        }
                    }
                    String SAVE_DELETE_REQUEST_CODE = data.getStringExtra("SAVE_DELETE_REQUEST_CODE");

                    if(SAVE_DELETE_REQUEST_CODE.equals("1")){
                        Log.d("SAVE_DELETE_REQUEST_CODE", "delete procedure is called");
                        int deletedNoteId = data.getIntExtra("deletedNoteId", -1);
                        for (int i = 0; i < noteItems.size(); i++) {
                            if (noteItems.get(i).getId() == deletedNoteId) {
                                noteItems.remove(i);
                                adapter.notifyItemRemoved(i);
                                break;
                            }
                        }
                        //Intent intent = new Intent(getApplicationContext(), DeleteActivityForMainActivity.class);
                       // intent.putExtra("selectedDate", mSelectedDate);
                       // (MainActivity)deleteActivityLauncher.launch(intent);


                    }//if(SAVE_DELETE_REQUEST_CODE.equals("1"))

                } // public void onActivityResult(ActivityResult result)
            }//new ActivityResultCallback<ActivityResult>()
    );

    private void showAddRecordPopup(FloatingActionButton fab) {
        LayoutInflater inflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
        View popupView = inflater.inflate(R.layout.popup_add_record, null);

        EditText editTextContentPopup = popupView.findViewById(R.id.editTextContentPopup);
        Button buttonSave = popupView.findViewById(R.id.buttonSave);

        // Create the popup window
      //  int width = LinearLayout.LayoutParams.WRAP_CONTENT;
     //   int height = LinearLayout.LayoutParams.WRAP_CONTENT;

        int width = 800; // Specify a custom width (in pixels)
        int height = 800; // Specify a custom height (in pixels)
        boolean focusable = true; // Let touches outside the popup also dismiss it
        final PopupWindow popupWindow = new PopupWindow(popupView, width, height, focusable);
            int color = ContextCompat.getColor(this, R.color.middle_yellow);
        popupWindow.setBackgroundDrawable(new ColorDrawable(color));
        // Set up interactions in the popup
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String content = editTextContentPopup.getText().toString();
                if (!content.isEmpty()) {

                    SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
                    String todayTimestamp = dateFormat.format(new Date());
                    boolean recordExists = dbHelper.checkRecordExistsForDate(todayTimestamp);

                    long result = dbHelper.insertNote(content,"0");
                            if (recordExists) {
                                // Display a warning message to the user
                                Toast.makeText(getApplicationContext(), "A record for today already exists.", Toast.LENGTH_SHORT).show();
                            } else {
                                // Proceed with inserting the record
                                long resultx = dbHelper.insertNote(content,"0");
                                if (resultx != -1) {
                                    // Record inserted successfully
                                    // You can add further handling here
                                    editTextContentPopup.setText(""); // Clear the content field
                                    popupWindow.dismiss(); // Dismiss the popup
                                } else {
                                    // Insertion failed
                                    // Handle the error
                                }
                            }
                } else {
                    // Content field is empty, handle accordingly
                }
            }
        });

        // Show the popup window
        popupWindow.showAtLocation(findViewById(android.R.id.content), Gravity.CENTER, 0, 0);
    }
}



