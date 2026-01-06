

package com.example.madproject;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.BoolRes;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;

public class YearAdapter extends RecyclerView.Adapter<YearAdapter.ViewHolder> {

    String subjectName;
    Context context;
    ArrayList<String> list;

    ArrayList<Integer> selectedItems = new ArrayList<>();
    boolean isSelectionMode = false;

   SelectionListener listener;

    DBHelper dbHelper; // add this
    Boolean isAdmin;

    public YearAdapter(Context context, ArrayList<String> list,
                       SelectionListener listener, String subjectName, Boolean isAdmin) {
        this.context = context;
        this.list = list;
        this.listener = listener;
        this.subjectName = subjectName;
        this.isAdmin = isAdmin;

        dbHelper = new DBHelper(context); // initialize DBHelper here
    }

    public interface SelectionListener {
        void onSelectionStarted();
        void onSelectionChanged(int count);
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        holder.txtView.setText(list.get(position));
        holder.cb.setVisibility(isSelectionMode ? View.VISIBLE : View.GONE);
        holder.cb.setChecked(selectedItems.contains(position));

        // ---------- SINGLE CLICK ----------
        holder.itemView.setOnClickListener(v -> {

            Log.d("DEBUG_CLICK", "Item clicked: " + list.get(position) + " | isAdmin: " + isAdmin);
            if (isSelectionMode) toggleSelection(position);
            else {
                Intent i = new Intent(context, PapersActivity.class);
                i.putExtra("subject", subjectName);
                i.putExtra("year", list.get(position));
                i.putExtra("isAdmin", isAdmin);

                context.startActivity(i);
            }
        });

        // ---------- LONG CLICK ----------
        holder.itemView.setOnLongClickListener(v -> {

            Log.d("DEBUG_LONGCLICK", "Long click | isAdmin: " + isAdmin);
            if (!isAdmin) return false; // 🚫 student: no long press

            if (!isSelectionMode) {
                isSelectionMode = true;
                listener.onSelectionStarted();
            }
            toggleSelection(position);
            return true;
        });

        // ---------- EDIT ICON ----------

        if (isAdmin) {
            holder.ivEdit.setVisibility(View.VISIBLE);

            Log.d("DEBUG_EDIT", "Edit icon visible? " + isAdmin);

            holder.ivEdit.setOnClickListener(v -> showEditDialog(position));
        } else {
            holder.ivEdit.setVisibility(View.GONE);
        }
    }

    private void toggleSelection(int pos) {
        if (selectedItems.contains(pos))
            selectedItems.remove(Integer.valueOf(pos));
        else
            selectedItems.add(pos);

        listener.onSelectionChanged(selectedItems.size());
        notifyDataSetChanged();
    }

    public void deleteSelected() {
        Collections.sort(selectedItems, Collections.reverseOrder());
        for (int pos : selectedItems) {

            String yearToDelete = list.get(pos);

            // Delete all papers in this year for the subject
            ArrayList<Paper> papers = dbHelper.getPapers(subjectName, yearToDelete);
            for (Paper p : papers) {
                dbHelper.deletePaper(p.getId()); // assumes Paper has getId()

            }
            list.remove(pos);
        }
        clearSelection();
        notifyDataSetChanged();
    }

    public void selectAll() {
        selectedItems.clear();
        for (int i = 0; i < list.size(); i++) selectedItems.add(i);
        listener.onSelectionChanged(selectedItems.size());
        notifyDataSetChanged();
    }

    public void clearSelection() {
        selectedItems.clear();
        isSelectionMode = false;
        listener.onSelectionChanged(0);
    }

    private void showEditDialog(int pos) {
        Dialog d = new Dialog(context);
        d.setContentView(R.layout.add_update_lay);

        EditText edt = d.findViewById(R.id.edtName);
        Button btn = d.findViewById(R.id.btnAction);

        edt.setText(list.get(pos));
        btn.setText("Update");

        btn.setOnClickListener(v -> {
            if (!edt.getText().toString().isEmpty()) {


                String oldYear = list.get(pos);
                String newYear = edt.getText().toString();

                // Update year for all papers in this subject
                ArrayList<Paper> papers = dbHelper.getPapers(subjectName, oldYear);
                for (Paper p : papers) {
                    dbHelper.updatePaper(p.getId(), p.getSubject(), newYear, p.getPaperName(), p.getFilePath(), p.isFinal());
                }

                list.set(pos, edt.getText().toString());
                notifyItemChanged(pos);
                d.dismiss();
            }
        });
        d.show();
    }

    @Override
    public int getItemCount() { return list.size(); }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtView;
        CheckBox cb;
        ImageView ivEdit;

        ViewHolder(View v) {
            super(v);
            txtView = v.findViewById(R.id.txtView);
            cb = v.findViewById(R.id.cbSelect);
            ivEdit = v.findViewById(R.id.ivEdit);
        }
    }
}
