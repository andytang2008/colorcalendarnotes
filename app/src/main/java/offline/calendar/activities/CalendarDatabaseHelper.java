package offline.calendar.activities;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CalendarDatabaseHelper extends SQLiteOpenHelper {

    // Database information


    private static CalendarDatabaseHelper instance;

    public static synchronized CalendarDatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new CalendarDatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }
    private SQLiteDatabase db;

    // Rest of your code...

    public void open() {
        db = getWritableDatabase();
    }

    public void close() {
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
    private static final String DATABASE_NAME = "calendarDatabase";
    private static final int DATABASE_VERSION = 2;

    // Table and column names
    //
    private static final String TABLE_NOTES = "calendarNotes";
    private static final String TABLE_NOTES_TRASH = "calendarNotesTrash";
    public static final String COLUMN_ID = "note_ID";
    public static final String COLUMN_CONTENT = "note_Content";
    public static final String COLUMN_COMPLETED = "note_Completed";
    public static final String COLUMN_TIMESTAMP = "note_timeStamp";

    public static final String COLUMN_PHOTOlINK = "note_photoLink";
    public static final String COLUMN_SOUNDlINK = "note_soundLink";
    public static final String COLUMN_VIDEOlINK = "note_videoLink";
    public static final String COLUMN_CLOUDlINK = "note_cloudLink";
    public static final String COLUMN_CLOUDTYPE = "note_cloudType";
    public static final String COLUMN_OTHERDATA = "note_otherData";

    private SQLiteDatabase mWritableDB;
    private SQLiteDatabase mReadableDB;
    private Context mContext;

    // Create table SQL statement
   /* private static final String CREATE_TABLE_NOTES = "CREATE TABLE " +
            TABLE_NOTES + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_CONTENT + " TEXT, " +
            COLUMN_COMPLETED + " TEXT DEFAULT '0', " +
            COLUMN_TIMESTAMP + " TEXT UNIQUE DEFAULT CURRENT_DATE" +  // Set as UNIQUE
            ")";*/

    private static final String CREATE_TABLE_NOTES = "CREATE TABLE " +
            TABLE_NOTES + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_CONTENT + " TEXT, " +
            COLUMN_COMPLETED + " TEXT DEFAULT '0', " +
            COLUMN_TIMESTAMP + " TEXT UNIQUE DEFAULT CURRENT_DATE, " +  // Set as UNIQUE
            COLUMN_PHOTOlINK + " TEXT, " +
            COLUMN_SOUNDlINK + " TEXT, " +
            COLUMN_VIDEOlINK + " TEXT, " +
            COLUMN_CLOUDlINK + " TEXT, " +
            COLUMN_CLOUDTYPE + " TEXT, " +
            COLUMN_OTHERDATA + " TEXT" +
            ")";

    private static final String CREATE_TABLE_NOTES_TRASH = "CREATE TABLE " +
            TABLE_NOTES_TRASH + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_CONTENT + " TEXT, " +
            COLUMN_COMPLETED + " TEXT DEFAULT '0', " +
            COLUMN_TIMESTAMP + " TEXT UNIQUE DEFAULT CURRENT_DATE, " +  // Set as UNIQUE
            COLUMN_PHOTOlINK + " TEXT, " +
            COLUMN_SOUNDlINK + " TEXT, " +
            COLUMN_VIDEOlINK + " TEXT, " +
            COLUMN_CLOUDlINK + " TEXT, " +
            COLUMN_CLOUDTYPE + " TEXT, " +
            COLUMN_OTHERDATA + " TEXT" +
            ")";

    /*    private static final String CREATE_TABLE_NOTES = "CREATE TABLE " +
            TABLE_NOTES + "(" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_CONTENT + " TEXT, " +
            COLUMN_COMPLETED + " TEXT DEFAULT '0', " +
            COLUMN_TIMESTAMP + " DATE UNIQUE DEFAULT CURRENT_DATE" +  // Set as UNIQUE
            ")";*/

    public CalendarDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        mContext = context;
       // SQLiteDatabase db = this.getReadableDatabase();
        mWritableDB = getWritableDatabase();
        mReadableDB = getReadableDatabase();
    }



    @Override
    public void onCreate(SQLiteDatabase db) {


        Log.d(TAG, "WORD_LIST_TABLE_CREATE created.");

        SharedPreferences sharedPreferences = mContext.getSharedPreferences("MyPreferences", Context.MODE_PRIVATE);
        boolean isFirstRun = sharedPreferences.getBoolean("isFirstRun", true);
        //db.execSQL(WORD_LIST_TABLE_TRASH_CREATE);
        //fillDatabaseWithData(db
        if (isFirstRun) {
            db.execSQL(CREATE_TABLE_NOTES);
            db.execSQL(CREATE_TABLE_NOTES_TRASH);  //store the deleted records.
            fillDatabaseWithData(db);
        }
    }

    public void fillDatabaseWithData(SQLiteDatabase db) {

        /*String[] content = {"Test1","Test2"};
        String[] completed = {"0","1"};*/
        String[] content = {"Test1"};
        String[] completed = {"0"};

        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
        String currentTimestamp = dateFormat.format(new Date());

        for (int i = 0; i < content.length; i++) {
            ContentValues values = new ContentValues();

            values.put(COLUMN_CONTENT, content[i]);
            values.put(COLUMN_COMPLETED, completed[i]);
            values.put(COLUMN_TIMESTAMP, currentTimestamp);

            db.insert(TABLE_NOTES, null, values);
            Log.d("DatabaseDebug1", "Inserted content: " + content[i]);

            logTableContents(db);
        }
    }

    private void logTableContents(SQLiteDatabase db) {
        Cursor cursor = db.query(TABLE_NOTES, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            int idIndex = cursor.getColumnIndex(COLUMN_ID);
            int contentIndex = cursor.getColumnIndex(COLUMN_CONTENT);
            int completedIndex = cursor.getColumnIndex(COLUMN_COMPLETED);
            int timestampIndex = cursor.getColumnIndex(COLUMN_TIMESTAMP);
            do {
                int id = cursor.getInt(idIndex);
                String contentValue = contentIndex != -1 ? cursor.getString(contentIndex) : null;
                String completedValue = completedIndex != -1 ? cursor.getString(completedIndex) : null;
                String timestampValue = timestampIndex != -1 ? cursor.getString(timestampIndex) : null; // Add this line

                Log.d("DatabaseDebug2", "ID: " + id + ", Content: " + contentValue + ", Completed: " + completedValue + ", Timestamp: " + timestampValue); // Modify this line
            } while (cursor.moveToNext());
        }

        cursor.close();
    }

    public void deleteNote(String selectedDate) {

        open();
        // Define the WHERE clause to specify which row(s) to delete
        String selection = COLUMN_TIMESTAMP + " = ?";
        String[] selectionArgs = { selectedDate };

        // Perform the deletion
        db.delete(TABLE_NOTES, selection, selectionArgs);

        // Close the database connection
       close();
    }


    public int deleteNote(int noteId) {

        open();
        // Define the WHERE clause to specify which row(s) to delete
        String selection = COLUMN_ID + " = ?";
        String[] selectionArgs = { String.valueOf(noteId) };

        // Perform the deletion
        int deletedRows = db.delete(TABLE_NOTES, selection, selectionArgs);

        // Close the database connection
        close();
        return deletedRows;

    }

    public long insertNote(String content, String completed) {
      //  CalendarDate dateEditActivity=CalendarViewPagerAdapter.mSelectedDate;
       // SQLiteDatabase db = this.getWritableDatabase();
        open();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_COMPLETED, completed);
        values.put(COLUMN_TIMESTAMP, getDateTime()); // Add this line to include the timestamp

        // Insert the new row, returning the primary key value of the new row
        long newRowId = db.insert(TABLE_NOTES, null, values);

        // Close the database connection
       close();

        return newRowId;
    }

    public boolean checkRecordExistsForDate(String date) {
      open();

        String selection = COLUMN_TIMESTAMP + " = ?";
        String[] selectionArgs = { date };

        Cursor cursor = db.query(
                TABLE_NOTES,
                null,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        boolean recordExists = cursor.moveToFirst();

        cursor.close();
        close();

        return recordExists;
    }


    public long insertNoteWithDate(String content, String completed,String date) {

        //  CalendarDate dateEditActivity=CalendarViewPagerAdapter.mSelectedDate;


        // SQLiteDatabase db = this.getWritableDatabase();
        open();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_COMPLETED, completed);
        values.put(COLUMN_TIMESTAMP, date); // Add this line to include the timestamp

        // Insert the new row, returning the primary key value of the new row
        long newRowId = db.insert(TABLE_NOTES, null, values);

        // Close the database connection
        close();

        return newRowId;
    }
  /*  private String getDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        Date date = new Date();
        return dateFormat.format(date);
    }*/


    private String getDateTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
        Date date = new Date();
        return dateFormat.format(date);
    }

    // Method to update an existing note
    public int updateNote(int noteId, String content, String completed) {
        open();

        ContentValues values = new ContentValues();
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_COMPLETED, completed);

        // Update the row(s), returning the number of affected rows
        int affectedRows = db.update(TABLE_NOTES, values, COLUMN_ID + " = ?",
                new String[]{String.valueOf(noteId)});
      close();
        return affectedRows;
    }

    public int updateNoteWithDate(String content, String completed, String date) {
        // SQLiteDatabase db = this.getWritableDatabase();
        open();
        ContentValues values = new ContentValues();
        values.put(COLUMN_CONTENT, content);
        values.put(COLUMN_COMPLETED, completed);
        values.put(COLUMN_TIMESTAMP, date);

        // Update the row(s), returning the number of affected rows
      //  int affectedRows = db.update(TABLE_NOTES, values, COLUMN_ID + " = ?", new String[]{String.valueOf(noteId)});

        int affectedRows=db.update(TABLE_NOTES, values, COLUMN_TIMESTAMP + " = ?", new String[]{date});
        // Close the database connection
        // db.close();
        close();
        return affectedRows;
    }

    public List<NoteItem> getAllNotes() {

        List<NoteItem> notesList = new ArrayList<>();
      //  SQLiteDatabase db = this.getReadableDatabase();
open();
        String[] projection = {
                COLUMN_ID,
                COLUMN_CONTENT,
                COLUMN_COMPLETED,
                COLUMN_TIMESTAMP
        };

        Cursor cursor = db.query(
                TABLE_NOTES,
                projection,
                null,
                null,
                null,
                null,
                null
        );

        while (cursor.moveToNext()) {
            int id = (int) cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID));
            String content = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT));
            String completed = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_COMPLETED));
            String timestamp = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIMESTAMP));

            NoteItem noteItem = new NoteItem(id, content, completed, timestamp);
            notesList.add(noteItem);
        }


        cursor.close();
     //   db.close();
        close();
        return notesList;
    }



    public NoteItem query(String date) {
        open();
        Log.d("Date Value", date);
        String query = "SELECT * FROM " + TABLE_NOTES +
                " WHERE " + COLUMN_TIMESTAMP + " = '" + date + "'";

        Cursor cursor = null;
        NoteItem entry = new NoteItem();
        try {
            /*if (mReadableDB == null || !mReadableDB.isOpen()) {
                mReadableDB = getReadableDatabase();
            }*/

            if (!mReadableDB.isOpen()) {
                mReadableDB = getReadableDatabase();
            }
           cursor = mReadableDB.rawQuery(query, null);

            int numRows = cursor.getCount();
            Log.d("Cursor Info", "Number of rows in cursor: " + numRows);




            if (cursor != null && cursor.moveToFirst()) {
              //  if (cursor != null ) {
                //entry = new NoteItem();
                int idIndex = cursor.getColumnIndex(COLUMN_ID);
                int contentIndex = cursor.getColumnIndex(COLUMN_CONTENT);
               int timestampIndex = cursor.getColumnIndex(COLUMN_TIMESTAMP);

                Log.d("Cursor Index", "ID Index: " + idIndex);
                Log.d("Cursor Index", "Content Index: " + contentIndex);
                Log.d("Cursor Index", "Timestamp Index: " + timestampIndex);

                entry.setId(cursor.getInt(idIndex));
                entry.setContent(cursor.getString(contentIndex));
                entry.setTimeStamp(cursor.getString(timestampIndex));

                if (idIndex >= 0) {
                    entry.setId(cursor.getInt(idIndex));
                }
                if (contentIndex >= 0) {
                    entry.setContent(cursor.getString(contentIndex));
                }
                if (timestampIndex >= 0) {
                    entry.setTimeStamp(cursor.getString(timestampIndex));
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "QUERY EXCEPTION! " + e);
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }
//close();
        return entry;
    }



    public NoteItem query(int noteid) {
        open();
        Log.d("Note ID Value", String.valueOf(noteid));
        String query = "SELECT * FROM " + TABLE_NOTES +
                " WHERE " + COLUMN_ID + " = '" + String.valueOf(noteid) + "'";

        Cursor cursor = null;
        NoteItem entry = new NoteItem();

        try {
            if (!mReadableDB.isOpen()) {
                mReadableDB = getReadableDatabase();
            }
            cursor = mReadableDB.rawQuery(query, null);

            int numRows = cursor.getCount();
            Log.d("Cursor Info", "Number of rows in cursor: " + numRows);

            if (cursor != null && cursor.moveToFirst()) {
                int idIndex = cursor.getColumnIndex(COLUMN_ID);
                int contentIndex = cursor.getColumnIndex(COLUMN_CONTENT);
                int timestampIndex = cursor.getColumnIndex(COLUMN_TIMESTAMP);

                Log.d("Cursor Index", "ID Index: " + idIndex);
                Log.d("Cursor Index", "Content Index: " + contentIndex);
                Log.d("Cursor Index", "Timestamp Index: " + timestampIndex);

                entry.setId(cursor.getInt(idIndex));
                entry.setContent(cursor.getString(contentIndex));
                entry.setTimeStamp(cursor.getString(timestampIndex));

                if (idIndex >= 0) {
                    entry.setId(cursor.getInt(idIndex));
                }
                if (contentIndex >= 0) {
                    entry.setContent(cursor.getString(contentIndex));
                }
                if (timestampIndex >= 0) {
                    entry.setTimeStamp(cursor.getString(timestampIndex));
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "QUERY EXCEPTION! " + e);
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }

        return entry;
    }

    public String getContentForNoteId(String noteId) {
        open();
        String content = null;
        Toast.makeText(mContext.getApplicationContext(), "noteId: " + noteId, Toast.LENGTH_SHORT).show();
        // Define the query to retrieve content for a specific note ID
       /* String query = "SELECT " + COLUMN_CONTENT + " FROM " + TABLE_NOTES +
                " WHERE " + COLUMN_ID + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(noteId)});*/

        String query = "SELECT " + COLUMN_CONTENT + " FROM " + TABLE_NOTES +
                " WHERE " + COLUMN_ID + " = '" + noteId + "'";
        Cursor cursor = db.rawQuery(query, null);


        if (cursor != null && cursor.moveToFirst()) {
            int columnIndex = cursor.getColumnIndex(COLUMN_CONTENT);
            if (columnIndex >= 0) {
                content = cursor.getString(columnIndex);
            }

            Toast.makeText(mContext.getApplicationContext(), "Column Index: " + columnIndex, Toast.LENGTH_SHORT).show();
            Toast.makeText(mContext.getApplicationContext(), "Content: " + content, Toast.LENGTH_SHORT).show();
            cursor.close();

        }
         close();
        return content;
    }


   /* public Cursor search(String searchTerm) {
       open();

        // Define the columns you want to retrieve (e.g., content and timestamp)
        String[] projection = {COLUMN_CONTENT, COLUMN_TIMESTAMP};

        // Define the selection criteria (WHERE clause)
        String selection = COLUMN_CONTENT + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + searchTerm + "%"};

        // Define how the results should be ordered (optional)
        String sortOrder = COLUMN_TIMESTAMP + " DESC";

        // Perform the query
        Cursor cursor = db.query(
                TABLE_NOTES,       // The table to query
                projection,       // The columns to return
                selection,        // The columns for the WHERE clause
                selectionArgs,    // The values for the WHERE clause
                null,             // Don't group the rows
                null,             // Don't filter by row groups
                sortOrder         // The sort order
        );
         close();
        return cursor;
    }*/
   public Cursor search(String searchString) {
       open();
       Cursor cursor = null;
       try {
           if (mReadableDB == null) {
               mReadableDB = getReadableDatabase();
           }

           String[] columns = {COLUMN_CONTENT, COLUMN_TIMESTAMP}; // Define the columns you want to retrieve
           String where = COLUMN_CONTENT + " LIKE ?"; // Define the WHERE clause

           // Use the LIKE operator to perform a search on the content column
           cursor = mReadableDB.query(TABLE_NOTES, columns, where, new String[]{"%" + searchString + "%"}, null, null, null);
       } catch (Exception e) {
           Log.d(TAG, "SEARCH EXCEPTION! " + e);
       }
       //close();
       return cursor;
   }

    /*public Cursor search(String searchString) {
        open();  // Assuming this opens the database

        Cursor cursor = null;
        try {
            if (mReadableDB == null) {
                mReadableDB = getReadableDatabase();
            }

            String[] columns = {COLUMN_CONTENT, COLUMN_TIMESTAMP};
            String where = COLUMN_CONTENT + " LIKE ?";

            cursor = mReadableDB.query(TABLE_NOTES, columns, where, new String[]{"%" + searchString + "%"}, null, null, null);

            return cursor; // Return the cursor

        } catch (Exception e) {
            Log.d(TAG, "SEARCH EXCEPTION! " + e);
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();  // Close the cursor if it's not null and not already closed
            }

            close(); // Close the database
        }

        return null; // Return null in case of an exception
    }*/
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.w(CalendarDatabaseHelper.class.getName(),
                "Upgrading database from version " + oldVersion + " to "
                        + newVersion + ", which will preserve data");

        // Step 1: Backup Data (Optional but recommended)

        // Step 2: Create a Temporary Table
        db.execSQL("CREATE TABLE " + TABLE_NOTES + "_temp (" +
                COLUMN_ID + " INTEGER PRIMARY KEY, " +
                COLUMN_CONTENT +" TEXT, " +
                COLUMN_COMPLETED +" TEXT, " +
                COLUMN_TIMESTAMP + " TEXT );");

        // Step 3: Migrate Data
     //   db.execSQL("INSERT INTO " + TABLE_NOTES + "_temp (" + COLUMN_ID + ", " + COLUMN_CONTENT + ", " + COLUMN_COMPLETED + ") " +
        //        "SELECT " + COLUMN_ID + ", " + COLUMN_CONTENT + ", " + COLUMN_COMPLETED + " FROM " + TABLE_NOTES);
        db.execSQL("INSERT INTO " + TABLE_NOTES + "_temp (" +
                COLUMN_ID + ", " + COLUMN_CONTENT + ", " + COLUMN_COMPLETED + ", " + COLUMN_TIMESTAMP + ") " +
                "SELECT " + COLUMN_ID + ", " + COLUMN_CONTENT + ", " + COLUMN_COMPLETED + ", " + COLUMN_TIMESTAMP + " FROM " + TABLE_NOTES);
        // Step 4: Drop Old Table
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTES);

        // Step 5: Rename Temporary Table
        db.execSQL("ALTER TABLE " + TABLE_NOTES + "_temp RENAME TO " + TABLE_NOTES);
        // Step 6: Handle Edge Cases (if needed)
    }

}
