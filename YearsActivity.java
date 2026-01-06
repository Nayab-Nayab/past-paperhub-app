
package com.example.madproject;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class YearsActivity extends AppCompatActivity implements YearAdapter.SelectionListener {

    RecyclerView rvYears;
    YearAdapter adapter;
    ArrayList<String> yearList;
    Toolbar toolbar;
    ActionMode actionMode;

    String subjectName;
    DBHelper dbHelper;
    boolean isAdmin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_years);


        dbHelper = new DBHelper(this);


        subjectName = getIntent().getStringExtra("subject");
        isAdmin = getIntent().getBooleanExtra("isAdmin", false);

        Log.d("DEBUG_ROLE", "isAdmin = " + isAdmin);

        toolbar = findViewById(R.id.toolbarYears);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(subjectName + " - Years");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        rvYears = findViewById(R.id.rvYears);
        rvYears.setLayoutManager(new LinearLayoutManager(this));

        // 🔥 LOAD YEARS FROM DATABASE
        yearList = dbHelper.getYearsForSubject(subjectName);
        // 1️⃣ Check if DB has any years for this subject
        if (dbHelper.getYearsForSubject(subjectName).isEmpty()) {
            // 2️⃣ Insert default years
            dbHelper.insertPaper(subjectName, "Year 1", "Sample Paper", "", false);
            dbHelper.insertPaper(subjectName, "Year 2", "Sample Paper", "", false);
            dbHelper.insertPaper(subjectName, "Year 3", "Sample Paper", "", false);
            dbHelper.insertPaper(subjectName, "Year 4", "Sample Paper", "", false);
        }

// 3️⃣ Load years from DB (existing + default just inserted)
        yearList = dbHelper.getYearsForSubject(subjectName);

        adapter = new YearAdapter(this, yearList, this, subjectName,isAdmin);
        rvYears.setAdapter(adapter);
        adapter.notifyDataSetChanged();
    }

    // ---------- Toolbar menu ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.opt_menu, menu);
        menu.findItem(R.id.opt_new).setVisible(isAdmin);
        Log.d("DEBUG_MENU", "Add button visible? " + isAdmin);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.opt_new) {
            showAddDialog();
            return true;
        }
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ---------- Add Year ----------
    private void showAddDialog() {
        Dialog d = new Dialog(this);
        d.setContentView(R.layout.add_update_lay);

        EditText edt = d.findViewById(R.id.edtName);
        Button btn = d.findViewById(R.id.btnAction);
        btn.setText("Add");

        btn.setOnClickListener(v -> {
            String newYear = edt.getText().toString().trim();
            if (!newYear.isEmpty() && !yearList.contains(newYear)) {
                yearList.add(newYear);
                adapter.notifyItemInserted(yearList.size() - 1);

                // Optional: insert a dummy entry into DB to link subject+year
                dbHelper.insertPaper(subjectName, newYear, "Sample Paper", "", false);

                d.dismiss();
            }
        });
        d.show();
    }

    // ---------- SelectionListener methods ----------

    @Override
    public void onSelectionStarted() {
        if (actionMode == null) {
            actionMode = startSupportActionMode(actionModeCallback);
        }
    }

    @Override
    public void onSelectionChanged(int count) {
        if (actionMode != null) {
            actionMode.setTitle(count + " selected");
            if (count == 0) actionMode.finish();
        }
    }

    // ---------- Contextual Action Mode ----------
    ActionMode.Callback actionModeCallback = new ActionMode.Callback() {
        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {
            getMenuInflater().inflate(R.menu.context_menu, menu);
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) { return false; }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            if (item.getItemId() == R.id.about_delete) {
                adapter.deleteSelected();
                mode.finish();
                return true;
            }
            if (item.getItemId() == R.id.about_selectAll) {
                adapter.selectAll();
                return true;
            }
            return false;
        }

        @Override
        public void onDestroyActionMode(ActionMode mode) {
            adapter.clearSelection();
            actionMode = null;
        }
    };
}
