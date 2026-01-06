package com.example.madproject;

import static android.widget.Toast.makeText;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public  class RecyclerSubjectAdapter extends RecyclerView.Adapter<RecyclerSubjectAdapter.ViewHolder> {

    Context context;

    ArrayList<String> arrSubjects;
    RecyclerSubjectAdapter( Context context,ArrayList<String> arrSubjects){
        this.context=context;
        this.arrSubjects=arrSubjects;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

       View view= LayoutInflater.from(context).inflate(R.layout.item_layout,parent,false);
        ViewHolder viewholder;
        viewholder = new ViewHolder(view);
        return viewholder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, @SuppressLint("RecyclerView") int position) {

        holder.txtView.setText(arrSubjects.get(position));

        holder.llRow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog dialog=new Dialog(context);
                dialog.setContentView(R.layout.add_update_lay);

                EditText edtName=dialog.findViewById(R.id.edtName);
                Button btnAction=dialog.findViewById(R.id.btnAction);

                TextView txtTitle=dialog.findViewById(R.id.txtTitle);

                txtTitle.setText("Update subject");
                btnAction.setText("Update");

                edtName.setText(arrSubjects.get(position));

                int pos=holder.getAdapterPosition();
                if(pos!=RecyclerView.NO_POSITION) {
                    edtName.setText(arrSubjects.get(pos));
                    btnAction.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {

                            String name = "";
                            if (!edtName.getText().toString().equals("")) {
                                name = edtName.getText().toString();
                            } else {
                                makeText(context, "Please enter Subject name", Toast.LENGTH_SHORT).show();
                            }
                            arrSubjects.set(position, name);
                            notifyItemChanged(position);
                            dialog.dismiss();
                        }
                    });

                }
                dialog.show();
            }
        });

        holder.llRow.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                AlertDialog.Builder Builder=new AlertDialog.Builder(context)
                        .setTitle("Delete Subject")
                        .setMessage("Are you sure want to delete")
                        .setPositiveButton("yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                arrSubjects.remove(position);
                                notifyItemRemoved(position);
                            }
                        })
                        .setNegativeButton("no", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {

                            }
                        });
                Builder.show();


                return true;
            }
        });

    }

    @Override
    public int getItemCount() {
        return arrSubjects.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
         TextView txtView;
         LinearLayout llRow;



        public ViewHolder(View itemview) {
            super(itemview);

            txtView=itemview.findViewById(R.id.txtView);
          //  llRow=itemview.findViewById(R.id.llRow);

        }
    }

}
