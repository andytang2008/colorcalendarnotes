package offline.calendar.activities;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import offline.calendar.R;

public class ActivityTraditionalEdit extends AppCompatActivity {

    private TextView textViewContent;
    CalendarDatabaseHelper dbHelper;
    int noteId;
    private NotesAdapter mAdapter;// = new NotesAdapter(this);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_traditional_edit);
        dbHelper = new CalendarDatabaseHelper(this);

        // Retrieve the TextView for content
        textViewContent = findViewById(R.id.traditionalEditViewContent);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            noteId = extras.getInt("noteId", -1);
            if (noteId != -1) {
                displayContentForNoteId(noteId);
            }
        }


        mAdapter = new NotesAdapter(getApplicationContext());



        Button saveButton = findViewById(R.id.traditionalButtonSave);
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get the content from the EditText

                String content = textViewContent.getText().toString();

                String completed = "0"; // Assuming it's a string in your database

                // Use the dbHelper to update or insert the content
                int affectedRows = dbHelper.updateNote(noteId, content, completed);
                int position = getIntent().getIntExtra("positionList", -1);
                Log.d("PositionLog", "Position: " + position);
                //mAdapter = getIntent().getParcelableExtra("mAdapter");
                String SAVE_OR_DELETE_REQUEST_CODE="";
                if (affectedRows > 0) {
                    SAVE_OR_DELETE_REQUEST_CODE="0";  //Save
                   // Toast.makeText(ActivityTraditionalEdit.this, "Content saved!", Toast.LENGTH_SHORT).show();
                   // mAdapter.notifyItemChanged(position);
                    Intent resultIntent = new Intent();
                    resultIntent.putExtra("positionList", position);
                    resultIntent.putExtra("updatedContent", content);
                    resultIntent.putExtra("noteId", noteId);
                    resultIntent.putExtra("SAVE_DELETE_REQUEST_CODE", "0");
                    setResult(Activity.RESULT_OK, resultIntent);
                    Log.d("ActivityResult", "Intent extras set successfully");
                } else {
                   // Toast.makeText(ActivityTraditionalEdit.this, "Error saving content", Toast.LENGTH_SHORT).show();
                    Log.e("ActivityResult", "Error setting intent extras");
                    setResult(RESULT_CANCELED);
                }
                finish();
            }
        });  // saveButton.setOnClickListener

     /*   Button deleteButton = findViewById(R.id.traditionalButtonDelete); //works
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int deletedRows = dbHelper.deleteNote(noteId);
                // return true;
                if (deletedRows > 0) {
                    Toast.makeText(getApplicationContext(), "Record deleted successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Failed to delete record", Toast.LENGTH_SHORT).show();
                }
                // Create an Intent to return to the previous activity
                Intent intent = new Intent(getApplicationContext(), DisplayNotesActivity.class);
                startActivity(intent);

            }
        });//deleteButton.setOnClickListener*/
        Button deleteButton = findViewById(R.id.traditionalButtonDelete); //works
       /* deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int deletedRows = dbHelper.deleteNote(noteId);
                // return true;
                     String SAVE_OR_DELETE_REQUEST_CODE="";
                if (deletedRows > 0) {
                    SAVE_OR_DELETE_REQUEST_CODE="1";  //delete
                    Intent deleteResultIntent = new Intent();
                    deleteResultIntent.putExtra("deletedNoteId", noteId);
                    deleteResultIntent.putExtra("SAVE_DELETE_REQUEST_CODE", "1");
                    setResult(Activity.RESULT_OK, deleteResultIntent);
                    Log.d("ActivityResult", "Delete Intent extras set successfully");

                } else {
                    Log.e("ActivityResult", "Error setting delete intent extras");
                    setResult(RESULT_CANCELED);
                }
                // Create an Intent to return to the previous activity
                finish();
            }
        });*/

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(ActivityTraditionalEdit.this);
                builder.setTitle("Confirm Delete");
                builder.setMessage("Are you sure you want to delete this note?");

                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        int deletedRows = dbHelper.deleteNote(noteId);

                        String SAVE_OR_DELETE_REQUEST_CODE = "";
                        if (deletedRows > 0) {
                            SAVE_OR_DELETE_REQUEST_CODE = "1";  //delete
                            Intent deleteResultIntent = new Intent();
                            deleteResultIntent.putExtra("deletedNoteId", noteId);
                            deleteResultIntent.putExtra("SAVE_DELETE_REQUEST_CODE", "1");
                            setResult(Activity.RESULT_OK, deleteResultIntent);
                            Log.d("ActivityResult", "Delete Intent extras set successfully");

                        } else {
                            Log.e("ActivityResult", "Error setting delete intent extras");
                            setResult(RESULT_CANCELED);
                        }
                        finish();
                    }
                });

                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });
    }

    private void displayContentForNoteId(int noteId) {

        // Assuming you have a method to retrieve content by noteId
        String content = dbHelper.getContentForNoteId(String.valueOf(noteId));
        // Set the retrieved content in the TextView
        textViewContent.setText(content);
    }

}
