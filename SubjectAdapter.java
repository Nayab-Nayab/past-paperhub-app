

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

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.ViewHolder> {

    Context context;
    ArrayList<String> list, masterList;
    ArrayList<Integer> selectedItems = new ArrayList<>();
    boolean isSelectionMode = false, isAdmin;

    SubjectActivity.SelectionListener listener;
    DBHelper dbHelper;






    public SubjectAdapter(Context context, ArrayList<String> list, ArrayList<String> masterList,
                          SubjectActivity.SelectionListener listener, DBHelper dbHelper, boolean isAdmin
                          ) {
        this.context = context;
        this.list = list;
        this.masterList = masterList;
        this.listener = listener;
        this.dbHelper = dbHelper;
        this.isAdmin = isAdmin;


    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int pos) {

        holder.txtView.setText(list.get(pos));
        holder.cb.setVisibility(isSelectionMode ? View.VISIBLE : View.GONE);
        holder.cb.setChecked(selectedItems.contains(pos));
        holder.ivEdit.setVisibility(isAdmin ? View.VISIBLE : View.GONE);

        holder.itemView.setOnClickListener(v -> {
            Log.d("DEBUG_CLICK", "Item clicked: " + list.get(pos) + " | isAdmin: " + isAdmin);
            if (isSelectionMode) toggleSelection(pos);
            else {
                Intent i = new Intent(context, YearsActivity.class);
                i.putExtra("subject", list.get(pos));
                i.putExtra("isAdmin", isAdmin);
                context.startActivity(i);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {

            Log.d("DEBUG_LONGCLICK", "Long click | isAdmin: " + isAdmin);
            if (!isAdmin) return true;
            if (!isSelectionMode) { isSelectionMode = true; listener.onSelectionStarted(); }
            toggleSelection(pos); return true;
        });

       /* holder.ivEdit.setOnClickListener(v -> { if (isAdmin) showEditDialog(pos); });*/
        if (isAdmin) {


            holder.ivEdit.setVisibility(View.VISIBLE);
            Log.d("DEBUG_EDIT", "Edit icon visible? " + isAdmin);

            holder.ivEdit.setOnClickListener(v -> showEditDialog(pos));
        } else {
            holder.ivEdit.setVisibility(View.GONE); // student
        }
    }

    private void toggleSelection(int pos) {
        if (selectedItems.contains(pos)) selectedItems.remove(Integer.valueOf(pos));
        else selectedItems.add(pos);
        listener.onSelectionChanged(selectedItems.size());
        notifyItemChanged(pos);
    }

    public ArrayList<String> getSelectedItems() {
        ArrayList<String> selected = new ArrayList<>();
        for (int pos : selectedItems) selected.add(list.get(pos));
        return selected;
    }

    public void selectAll() {
        selectedItems.clear();
        for (int i = 0; i < list.size(); i++) selectedItems.add(i);
        notifyDataSetChanged();
    }

    public void clearSelection() { selectedItems.clear(); isSelectionMode = false; notifyDataSetChanged(); }

    public void updateList(ArrayList<String> newList) { list = new ArrayList<>(newList); notifyDataSetChanged(); }

    private void showEditDialog(int pos) {
        Dialog d = new Dialog(context);
        d.setContentView(R.layout.add_update_lay);
        TextView txtTitle = d.findViewById(R.id.txtTitle);
        EditText edt = d.findViewById(R.id.edtName);
        Button btn = d.findViewById(R.id.btnAction);

        txtTitle.setText("Update Subject");
        edt.setText(list.get(pos));
        btn.setText("Update");

        btn.setOnClickListener(v -> {
            String newValue = edt.getText().toString().trim();
            if (!newValue.isEmpty()) {
                String oldValue = list.get(pos);
                list.set(pos, newValue);
                int masterIndex = masterList.indexOf(oldValue);
                if (masterIndex != -1) masterList.set(masterIndex, newValue);
                dbHelper.updateSubject(oldValue, newValue);
                notifyItemChanged(pos);
                d.dismiss();
            }
        });
        d.show();
    }

    @Override
    public int getItemCount() { return list.size(); }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtView; CheckBox cb; ImageView ivEdit;
        ViewHolder(View v) { super(v); txtView = v.findViewById(R.id.txtView); cb = v.findViewById(R.id.cbSelect); ivEdit = v.findViewById(R.id.ivEdit); }
    }
}

