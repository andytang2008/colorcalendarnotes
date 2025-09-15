package offline.calendar.activities;

import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import offline.calendar.R;

public class SearchActivity extends AppCompatActivity {

   // private static final String TAG = EditWordActivity.class.getSimpleName();
    private CalendarDatabaseHelper mDB;

    private EditText mEditNoteView;
    private EditText mEditExplanationView;
    private TextView mTextView;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        mDB = new CalendarDatabaseHelper(this);

        mEditNoteView = ((EditText) findViewById(R.id.search_notes));

        mTextView = ((TextView) findViewById(R.id.search_result));
    }

    // Click handler for Search button.
    public void showResult(View view) {
        String content = mEditNoteView.getText().toString();
        // String explanation=mEditExplanationView.getText().toString();
        String searchResult_title_without_color="Result for " + content + ":\n\n";
       // String colorCode_searchResultTitle="#301f00";
        String colorCode_searchResultTitle = String.format("#%06X", (0xFFFFFF & ContextCompat.getColor(this, R.color.colorSearchResultTitle)));
        SpannableString searchResult_title_with_color = highlightTextWithBackgroundColor(searchResult_title_without_color, colorCode_searchResultTitle);
        mTextView.setText(searchResult_title_with_color);

        // Search for the word in the database.
        //Cursor cursor = mDB.search(word);
        Cursor cursor = mDB.search(content);  //Andy, attention this search method came from WordListOpenHelper.java
        // You must move the cursor to the first item.
        cursor.moveToFirst();
        // Only process a non-null cursor with rows.
        if (cursor != null & cursor.getCount() > 0) {
            int index_content;
            int index_timestamp;
            String result_content;
            String result_timestamp;
            String result_total;
            // String result_colored;
            // Iterate over the cursor, while there are entries.
            do {
                // Don't guess at the column index. Get the index for the named column.
                index_content = cursor.getColumnIndex(CalendarDatabaseHelper.COLUMN_CONTENT);
                index_timestamp = cursor.getColumnIndex(CalendarDatabaseHelper.COLUMN_TIMESTAMP);
                // Get the value from the column for the current cursor.
                result_content = cursor.getString(index_content);
                result_timestamp = cursor.getString(index_timestamp);
                // Add result to what's already in the text view.
                result_total = result_content + " : " + result_timestamp + "\n\n";


               //String colorCode = "#392400";
               // String colorCode = "#FF1B5E20";
               // String colorCode = "#FF1B5E20";

                String colorCode = String.format("#%06X", (0xFFFFFF & ContextCompat.getColor(this, R.color.colorSearchResult)));


                SpannableString result_total_with_background = highlightTextWithBackgroundColor(result_total, colorCode);
                mTextView.append(result_total_with_background);
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            mTextView.append(getString(R.string.no_result));
        }
        //mDB.close();  //Be careful, it may cause the problem. close mDB will erase cursor at the same time.
    }
    private SpannableString highlightTextWithBackgroundColor(String text, String colorCode) {
        SpannableString spannableString = new SpannableString(text);

        BackgroundColorSpan backgroundColorSpan = new BackgroundColorSpan(Color.parseColor(colorCode));
        spannableString.setSpan(backgroundColorSpan, 0, spannableString.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        return spannableString;
    }

}