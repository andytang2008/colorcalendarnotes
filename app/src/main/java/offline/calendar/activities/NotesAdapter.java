package offline.calendar.activities;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import offline.calendar.R;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.ViewHolder> {

    private List<NoteItem> notesList;
    private Context context;

    CalendarDatabaseHelper mDB;
    Context mContext;

    private final LayoutInflater mInflater;


    public NotesAdapter(List<NoteItem> notesList, Context context, LayoutInflater mInflater) {
        this.notesList = notesList;
        this.mContext = context;
        this.mInflater = mInflater;
    }


  /*  public interface OnClickListener {
        void onClick(int position, NoteItem model);
    }

 private OnClickListener clickListener;

  public void setOnClickListener(OnClickListener listener) {
        this.clickListener = listener;
    }*/

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.notes_item, parent, false);
        return new ViewHolder(view);
    }
    public NotesAdapter(Context context) {  //next 9 line added by andy and GPT
        mInflater = LayoutInflater.from(context);
    this.mContext = context;
        //  this.mInflater = LayoutInflater.from(context);

    }
    public void startForResult(Intent intent) {
        Log.d("startForResult1", "startForResult run 1st time when button clicked");
      //  ((DisplayNotesActivity) mContext).startForResult(intent);
        // if (context instanceof MainActivity) {
        if (mContext instanceof DisplayNotesActivity) { //Andy and GPT please use mConext, not context
            Log.d("startForResult2", "startForResult run 2nd time when button clicked");
          //  ((MainActivity) mContext).startForResult(intent);
            ((DisplayNotesActivity) mContext).startForResult(intent);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NoteItem noteItem = notesList.get(holder.getAdapterPosition());
        String content = noteItem.getContent();
        // Display the first 40 characters of the content field
        if (content.length() > 25) {
            content = content.substring(0, 25) + "...";
        }
          holder.noteContent.setText(content);
            holder.noteCompleted.setChecked(Boolean.parseBoolean(noteItem.getCompleted()));
          holder.noteTimestamp.setText(noteItem.getFormattedTimestamp()); //
        setClickListener(holder, noteItem);
    }

    private void setClickListener(ViewHolder holder, NoteItem noteItem) {
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(mContext, ActivityTraditionalEdit.class);
                intent.putExtra("noteId", noteItem.getId());
                intent.putExtra("content", noteItem.getContent());
                intent.putExtra("positionList", holder.getAdapterPosition());
                startForResult(intent);
            }
        });
    }



    @Override
    public int getItemCount() {
        return notesList.size();
    }

  public class ViewHolder extends RecyclerView.ViewHolder {
        TextView noteContent;
        CheckBox noteCompleted;
        TextView noteTimestamp; // Add this field

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
             noteContent = itemView.findViewById(R.id.note_content);
            noteCompleted = itemView.findViewById(R.id.note_completed);
           noteTimestamp = itemView.findViewById(R.id.note_timestamp); // Initialize the TextView

        }
    }
}
    /*  final  ViewHolder h = holder;
        h.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Open ActivityTraditionalEdit here
                //  Toast.makeText(mContext, "Item clicked!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(mContext, ActivityTraditionalEdit.class);
                intent.putExtra("noteId", noteItem.getId()); // You may pass any relevant
                intent.putExtra("content", noteItem.getContent());
                intent.putExtra("positionList", holder.getAdapterPosition());
                // intent.putExtra("mContext", mContext);
                // context.startActivity(intent);

                startForResult(intent);
            }
        });*/

      /*  holder.noteContent.setText(noteItem.getContent());
        holder.noteCompleted.setChecked(Boolean.parseBoolean(noteItem.getCompleted()));
        holder.noteTimestamp.setText(noteItem.getFormattedTimestamp()); // Set timestamp*/


           /* itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (clickListener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            clickListener.onClick(position, notesList.get(position));
                        }
                    }
                }
            });*/