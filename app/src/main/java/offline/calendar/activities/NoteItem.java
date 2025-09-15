package offline.calendar.activities;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class NoteItem {
    private int id;
    private String content;
    private String completed;
    private String timeStamp;

    public NoteItem() {
        // Empty constructor
    }

    public NoteItem(int id, String content, String completed, String timeStamp) {
        this.id = id;
        this.content = content;
        this.completed = completed;
        this.timeStamp = timeStamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCompleted() {
        return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(String timeStamp) {


       /* SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());

        try {
            Date date = inputFormat.parse(timeStamp);
            this.timeStamp = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            this.timeStamp = timeStamp; // Set the original timestamp string if there's an error
        }*/

        this.timeStamp = timeStamp;
    }

    // Add a method to format timestamp as needed
    public String getFormattedTimestamp() {
      //  SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        SimpleDateFormat inputFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());

        try {
            Date date = inputFormat.parse(timeStamp);
            return outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return timeStamp; // Return the original timestamp string if there's an error
        }
    }
}

/**
public class NoteItem {
    private int id;
    private String content;
    private String completed;
    private String timeStamp;

    public NoteItem(int id, String content, String completed, String timeStamp) {
        this.id = id;
        this.content = content;
        this.completed = completed;
        this.timeStamp = timeStamp;
    }

    public int getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCompleted() {
        return completed;
    }

    public void setCompleted(String completed) {
        this.completed = completed;
    }

    public String getTimeStamp() {
        return timeStamp;
    }


    public void setTimeStamp(String timeStamp) {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());

        try {
            Date date = inputFormat.parse(timeStamp);
            this.timeStamp = outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            this.timeStamp = timeStamp; // Set the original timestamp string if there's an error
        }
    }



    // Add a method to format timestamp as needed
    public String getFormattedTimestamp() {
        SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());

        try {
            Date date = inputFormat.parse(timeStamp);
            return outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return timeStamp; // Return the original timestamp string if there's an error
        }
    }

}*/

/*    public String getFormattedTimestamp() {
        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        SimpleDateFormat outputFormat = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());

        try {
            Date date = inputFormat.parse(timeStamp);
            return outputFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return timeStamp; // Return the original timestamp string if there's an error
        }
    }*/