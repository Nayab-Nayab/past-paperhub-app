/*
package com.example.madproject;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class PapersActivity extends AppCompatActivity {

    RecyclerView rvPapers;
    PaperAdapter adapter;
    ArrayList<Paper> paperList;

    DBHelper dbHelper;
    String subject, year;
    String name;
    boolean isAdmin = true; // toggle admin/student
    public static final int PICK_PDF_REQUEST = 101;

    public int replacePaperId = -1; // to track which paper to replace

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_papers);

        isAdmin = getIntent().getBooleanExtra("isAdmin", false);
        subject = getIntent().getStringExtra("subject");
        year = getIntent().getStringExtra("year");

        Log.d("DEBUG_ROLE", "isAdmin = " + isAdmin);


        dbHelper = new DBHelper(this);

        rvPapers = findViewById(R.id.rvPapers);
        rvPapers.setLayoutManager(new LinearLayoutManager(this));

        paperList = dbHelper.getPapers(subject, year);

        // if no papers exist → add a dummy "No Paper Available"
        if (paperList.isEmpty()) {
            paperList.add(new Paper(-1, "", "", "No Paper Available", "", false));
        }

        adapter = new PaperAdapter(this, paperList, isAdmin);
        rvPapers.setAdapter(adapter);

        FloatingActionButton btnAddPaper = findViewById(R.id.btnAddPaper);

// Show only for admin



        btnAddPaper.setVisibility(isAdmin ? View.VISIBLE : View.GONE);

        btnAddPaper.setOnClickListener(v -> {

            EditText editText = new EditText(this);

            new AlertDialog.Builder(this)
                    .setTitle("Add Paper Name")
                    .setMessage("Enter paper name:")
                    .setView(editText)
                    .setPositiveButton("OK", (dialog, which) -> {
                        name = editText.getText().toString();
                        openPdfPicker(-1, name);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();


        });


    }

    public void openPdfPicker(int paperId, String name) {
        // Track which paper to replace, ya -1 for new
        replacePaperId = paperId;

        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("application/pdf");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_PDF_REQUEST);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_PDF_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri pdfUri = data.getData();*/
           /* if (pdfUri != null && replacePaperId != -1) {
                // Save URI as string in DB
                dbHelper.updatePaperFile(replacePaperId, pdfUri.toString());

                // Refresh the list
                paperList.clear();
                paperList.addAll(dbHelper.getPapers(subject, year));
                adapter.notifyDataSetChanged();

                replacePaperId = -1;
            }*/
           /* if (pdfUri != null) {
                if (replacePaperId == -1) {
                    // Add new paper
                    dbHelper.insertPaper(subject, year, name, pdfUri.toString(), false);
                } else {
                    // Replace existing paper
                    dbHelper.updatePaperFile(replacePaperId, pdfUri.toString());
                }

                // Refresh list
                paperList.clear();
                paperList.addAll(dbHelper.getPapers(subject, year));
                adapter.notifyDataSetChanged();

                replacePaperId = -1;
            }

        }
    }

}*/
package com.example.madproject;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class PapersActivity extends AppCompatActivity {

    RecyclerView rvPapers;
    PaperAdapter adapter;
    ArrayList<Paper> paperList;

    DBHelper dbHelper;
    String subject, year;
    String name;
    boolean isAdmin ; // toggle admin/student
    public static final int PICK_PDF_REQUEST = 101;

    public int replacePaperId = -1; // Track which paper to replace

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_papers);

        isAdmin = getIntent().getBooleanExtra("isAdmin", false);
        subject = getIntent().getStringExtra("subject");
        year = getIntent().getStringExtra("year");

        Log.d("DEBUG_ROLE", "isAdmin = " + isAdmin);

        dbHelper = new DBHelper(this);

        rvPapers = findViewById(R.id.rvPapers);
        rvPapers.setLayoutManager(new LinearLayoutManager(this));

        loadPapers();

        adapter = new PaperAdapter(this, paperList, isAdmin);
        rvPapers.setAdapter(adapter);

        FloatingActionButton btnAddPaper = findViewById(R.id.btnAddPaper);
        btnAddPaper.setVisibility(isAdmin ? View.VISIBLE : View.GONE);

        btnAddPaper.setOnClickListener(v -> {
            EditText editText = new EditText(this);
            new AlertDialog.Builder(this)
                    .setTitle("Add Paper Name")
                    .setMessage("Enter paper name:")
                    .setView(editText)
                    .setPositiveButton("OK", (dialog, which) -> {
                        name = editText.getText().toString().trim();
                        if (!name.isEmpty()) openPdfPicker(-1, name);
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    private void loadPapers() {
        paperList = dbHelper.getPapers(subject, year);
        if (paperList.isEmpty()) {
            paperList.add(new Paper(-1, "", "", "No Paper Available", "", false));
        }
    }

    public void openPdfPicker(int paperId, String name) {
        replacePaperId = paperId;
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("application/pdf");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, PICK_PDF_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_PDF_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri pdfUri = data.getData();
            if (pdfUri == null) return;

            if (replacePaperId == -1) {
                // New paper
                dbHelper.insertPaper(subject, year, name, pdfUri.toString(), false);
            } else {
                // Replace existing
                dbHelper.updatePaperFile(replacePaperId, pdfUri.toString());
            }

            // Refresh list
            loadPapers();
            adapter.updateList(paperList);
            replacePaperId = -1;
        }
    }
}
