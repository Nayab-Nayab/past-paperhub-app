package com.example.madproject;

import static android.widget.Toast.makeText;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerViewActivity extends AppCompatActivity {
    Toolbar toolbar;
    RecyclerSubjectAdapter adapter;
    ArrayList<String> arrSubjects = new ArrayList<>();
    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler_view);

        toolbar = findViewById(R.id.toolbar);

        //step1
        setSupportActionBar(toolbar);

        //step2
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            getSupportActionBar().setTitle("Subjects");
        }

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");
        arrSubjects.add("DSA");

        adapter = new RecyclerSubjectAdapter(this, arrSubjects);
        recyclerView.setAdapter(adapter);

        registerForContextMenu(recyclerView);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        new MenuInflater(this).inflate(R.menu.opt_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        if (itemId == R.id.opt_new) {

            Dialog dialog = new Dialog(RecyclerViewActivity.this);
            dialog.setContentView(R.layout.add_update_lay);
            EditText edtName = dialog.findViewById(R.id.edtName);
            Button btnAction = dialog.findViewById(R.id.btnAction);

            btnAction.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    String name = "";
                    if (!edtName.getText().toString().equals("")) {
                        name = edtName.getText().toString();
                    } else {
                        makeText(RecyclerViewActivity.this, "Please enter Subject name", Toast.LENGTH_SHORT).show();
                    }
                    arrSubjects.add(name);
                    adapter.notifyItemInserted(arrSubjects.size() - 1);
                    recyclerView.scrollToPosition(arrSubjects.size() - 1);

                    dialog.dismiss();
                }
            });
            dialog.show();
        } else if (itemId == R.id.opt_search) {
            makeText(this, "Search here", Toast.LENGTH_SHORT).show();
        } else if (itemId == android.R.id.home) {
            super.onBackPressed();
            return true;
        } else {
            makeText(this, " Sorting ", Toast.LENGTH_SHORT).show();
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }
}

