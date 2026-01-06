
package com.example.madproject;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Collections;

public class SubjectActivity extends AppCompatActivity {
    String role; // store user role

    Toolbar toolbar;
    RecyclerView recyclerView;
    SubjectAdapter adapter;
    ActionMode actionMode;

    ArrayList<String> subjectList, filteredList;
    boolean isAdmin = true;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);


        isAdmin = getIntent().getBooleanExtra("isAdmin", false);

        Log.d("DEBUG_ROLE", "isAdmin = " + isAdmin);


        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        dbHelper = new DBHelper(this);

        if (dbHelper.isTableEmpty("subject")) {
            dbHelper.insertSubject("DSA");
            dbHelper.insertSubject("MAD");
            dbHelper.insertSubject("TOA");
            dbHelper.insertSubject("Calculus");
            dbHelper.insertSubject("AI");
        }

        subjectList = dbHelper.getAllSubjects();
        filteredList = new ArrayList<>(subjectList);

        adapter = new SubjectAdapter(this, filteredList, subjectList, new SelectionListener() {
            @Override
            public void onSelectionChanged(int count) {
                if (!isAdmin) return;
                if (count > 0) {
                    if (actionMode == null) {
                        actionMode = startSupportActionMode(actionCallback);
                        toolbar.setVisibility(View.GONE);
                    }
                    actionMode.setTitle(count + " selected");
                } else if (actionMode != null) actionMode.finish();
            }

            @Override
            public void onSelectionStarted() { }
        }, dbHelper, isAdmin);

        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.opt_menu, menu);

        menu.findItem(R.id.opt_new).setVisible(isAdmin);
        Log.d("DEBUG_MENU", "Add button visible? " + isAdmin);

        SearchView searchView = (SearchView) menu.findItem(R.id.opt_search).getActionView();
        searchView.setQueryHint("Search subject...");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) { return false; }
            @Override
            public boolean onQueryTextChange(String newText) { filterSubjects(newText); return true; }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.opt_new) { showAddSubjectDialog(); return true; }
        if (item.getItemId() == R.id.opt_sorting) { showSortingMenu(); return true; }
        return super.onOptionsItemSelected(item);
    }

    private void filterSubjects(String text) {
        filteredList.clear();
        if (text.isEmpty()) filteredList.addAll(subjectList);
        else {
            text = text.toLowerCase();
            for (String s : subjectList) if (s.toLowerCase().contains(text)) filteredList.add(s);
        }
        adapter.updateList(filteredList);
    }

    private void showAddSubjectDialog() {
        if (!isAdmin) return;

        View view = getLayoutInflater().inflate(R.layout.add_update_lay, null);
        EditText edtName = view.findViewById(R.id.edtName);
        Button btn = view.findViewById(R.id.btnAction);
        btn.setText("Add");

        AlertDialog dialog = new AlertDialog.Builder(this).setView(view).create();

        btn.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            if (name.isEmpty()) { edtName.setError("Enter subject name"); return; }

            dbHelper.insertSubject(name);
            subjectList.clear();
            subjectList.addAll(dbHelper.getAllSubjects());
            filterSubjects("");
            dialog.dismiss();
        });

        dialog.show();
    }

    private void showSortingMenu() {
        PopupMenu popupMenu = new PopupMenu(this, toolbar);
        popupMenu.getMenuInflater().inflate(R.menu.sort_menu, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.sort_az) Collections.sort(subjectList);
            else if (item.getItemId() == R.id.sort_za) Collections.sort(subjectList, Collections.reverseOrder());
            filterSubjects(""); return true;
        });
        popupMenu.show();
    }

    private final ActionMode.Callback actionCallback = new ActionMode.Callback() {
        @Override public boolean onCreateActionMode(ActionMode mode, Menu menu) { mode.getMenuInflater().inflate(R.menu.context_menu, menu); return true; }
        @Override public boolean onPrepareActionMode(ActionMode mode, Menu menu) { return false; }
        @Override public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            if (item.getItemId() == R.id.about_delete) {
                for (String s : adapter.getSelectedItems()) dbHelper.deleteSubject(s);
                subjectList.clear();
                subjectList.addAll(dbHelper.getAllSubjects());
                filterSubjects("");
                mode.finish();
                return true;
            }
            if (item.getItemId() == R.id.about_selectAll) { adapter.selectAll(); return true; }
            return false;
        }
        @Override public void onDestroyActionMode(ActionMode mode) { adapter.clearSelection(); actionMode = null; toolbar.setVisibility(View.VISIBLE); }
    };

    public interface SelectionListener { void onSelectionChanged(int count); void onSelectionStarted(); }
}




