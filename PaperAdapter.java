
/*
package com.example.madproject;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;

public class PaperAdapter extends RecyclerView.Adapter<PaperAdapter.ViewHolder> {

    Context context;
    ArrayList<Paper> list;
    boolean isAdmin;

    public PaperAdapter(Context context, ArrayList<Paper> list, boolean isAdmin) {
        this.context = context;
        this.list = list;
        this.isAdmin = isAdmin;
    }

    @NonNull
    @Override
    public PaperAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_paper, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PaperAdapter.ViewHolder holder, int position) {

     Paper paper = list.get(position);
        if (paper.getId() == -1) {
            holder.ivMenu.setVisibility(View.GONE);
            holder.ivPdf.setImageResource(R.drawable.icon_no_pdf);
            holder.txtPaperName.setText(paper.getPaperName()); // also show name
            return;
        }





        holder.txtPaperName.setText(paper.getPaperName());

        // Show PDF icon if file exists
        if (paper.getFilePath() != null && !paper.getFilePath().isEmpty()) {
            holder.ivPdf.setImageResource(R.drawable.icon_pdf);
        } else {
            holder.ivPdf.setImageResource(R.drawable.icon_no_pdf); // your placeholder drawable
        }

        // Three dots menu
        holder.ivMenu.setOnClickListener(v -> {
            PopupMenu menu = new PopupMenu(context, holder.ivMenu);
            if (isAdmin) {
                menu.getMenu().add("Replace");
                menu.getMenu().add("Delete");
            } else {
                menu.getMenu().add("Download");
            }

            menu.setOnMenuItemClickListener(item -> {
                String title = item.getTitle().toString();

               /* if (title.equals("Replace")) {
                    Toast.makeText(context, "Replace clicked", Toast.LENGTH_SHORT).show();
                    // implement file picker & update DB
                } */

             /*/   if (title.equals("Replace")) {
                    if (context instanceof PapersActivity) {
                        PapersActivity activity = (PapersActivity) context;
                        activity.replacePaperId = paper.getId();  // track which paper
                        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                        intent.setType("application/pdf");
                        intent.addCategory(Intent.CATEGORY_OPENABLE);
                        activity.startActivityForResult(intent, PapersActivity.PICK_PDF_REQUEST);
                    }
                }



                else if (title.equals("Delete")) {
                    new AlertDialog.Builder(context)
                            .setTitle("Delete Paper")
                            .setMessage("Are you sure?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                DBHelper db = new DBHelper(context);
                                db.deletePaper(paper.getId());
                                list.remove(position);
                                notifyItemRemoved(position);


                                if (list.isEmpty()) {
                                    list.add(new Paper(-1, "", "", "No Paper Available", "", false));
                                    notifyItemInserted(0);
                                }
                            })
                            .setNegativeButton("No", null)
                            .show();
                } else if (title.equals("Download")) {
                    if (paper.getFilePath() != null) {
                       /* Intent intent = new Intent(Intent.ACTION_VIEW);
                        intent.setDataAndType(Uri.fromFile(new File(paper.filePath)), "application/pdf");
                        context.startActivity(intent);*/

                   /*    Intent intent = new Intent(Intent.ACTION_VIEW);
                        Uri uri;

                        if (paper.getFilePath().startsWith("content://")) {
                            // SAF file
                            uri = Uri.parse(paper.getFilePath());
                            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        } else {
                            // Normal file
                            File file = new File(paper.getFilePath());
                            uri = Uri.fromFile(file);
                        }

                        intent.setDataAndType(uri, "application/pdf");
                        context.startActivity(intent);


                    } else {
                        Toast.makeText(context, "No file available", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            });
            menu.show();

            holder.itemView.setOnClickListener(view -> {

                if (!isAdmin && paper.getFilePath() != null) {

                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    Uri uri;

                    if (paper.getFilePath().startsWith("content://")) {
                        uri = Uri.parse(paper.getFilePath());
                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } else {
                        uri = Uri.fromFile(new File(paper.getFilePath()));
                    }

                    intent.setDataAndType(uri, "application/pdf");
                    context.startActivity(intent);
                }
            });

        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPdf, ivMenu;
        TextView txtPaperName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPdf = itemView.findViewById(R.id.ivPdf);
            ivMenu = itemView.findViewById(R.id.ivMenu);
            txtPaperName = itemView.findViewById(R.id.txtPaperName);
        }
    }
}*/

package com.example.madproject;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.util.ArrayList;

public class PaperAdapter extends RecyclerView.Adapter<PaperAdapter.ViewHolder> {

    Context context;
    ArrayList<Paper> list;
    boolean isAdmin;

    public PaperAdapter(Context context, ArrayList<Paper> list, boolean isAdmin) {
        this.context = context;
        this.list = list;
        this.isAdmin = isAdmin;
    }

    @NonNull
    @Override
    public PaperAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_paper, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PaperAdapter.ViewHolder holder, int position) {

        Paper paper = list.get(position);

        if (paper.getId() == -1) {
            holder.ivMenu.setVisibility(View.GONE);
            holder.ivPdf.setImageResource(R.drawable.icon_no_pdf);
            holder.txtPaperName.setText(paper.getPaperName());
            return;
        }

        holder.txtPaperName.setText(paper.getPaperName());

        if (paper.getFilePath() != null && !paper.getFilePath().isEmpty()) {
            holder.ivPdf.setImageResource(R.drawable.icon_pdf);
        } else {
            holder.ivPdf.setImageResource(R.drawable.icon_no_pdf);
        }

        // Three dots menu
        holder.ivMenu.setOnClickListener(v -> {
            PopupMenu menu = new PopupMenu(context, holder.ivMenu);
            if (isAdmin) {
                menu.getMenu().add("Replace");
                menu.getMenu().add("Delete");
            } else {
                menu.getMenu().add("Download");
            }

            menu.setOnMenuItemClickListener(item -> {
                String title = item.getTitle().toString();

                if (title.equals("Replace")) {
                    if (context instanceof PapersActivity) {
                        PapersActivity activity = (PapersActivity) context;
                        activity.replacePaperId = paper.getId();
                        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                        intent.setType("application/pdf");
                        intent.addCategory(Intent.CATEGORY_OPENABLE);
                        activity.startActivityForResult(intent, PapersActivity.PICK_PDF_REQUEST);
                    }
                } else if (title.equals("Delete")) {
                    new AlertDialog.Builder(context)
                            .setTitle("Delete Paper")
                            .setMessage("Are you sure?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                DBHelper db = new DBHelper(context);
                                db.deletePaper(paper.getId());
                                list.remove(position);
                                notifyItemRemoved(position);

                                if (list.isEmpty()) {
                                    list.add(new Paper(-1, "", "", "No Paper Available", "", false));
                                    notifyItemInserted(0);
                                }
                            })
                            .setNegativeButton("No", null)
                            .show();
                } else if (title.equals("Download")) {
                    if (paper.getFilePath() != null) {
                        Intent intent = new Intent(Intent.ACTION_VIEW);
                        Uri uri;
                        if (paper.getFilePath().startsWith("content://")) {
                            uri = Uri.parse(paper.getFilePath());
                            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        } else {
                            File file = new File(paper.getFilePath());
                            uri = Uri.fromFile(file);
                        }
                        intent.setDataAndType(uri, "application/pdf");
                        context.startActivity(intent);
                    } else {
                        Toast.makeText(context, "No file available", Toast.LENGTH_SHORT).show();
                    }
                }
                return true;
            });
            menu.show();

            holder.itemView.setOnClickListener(view -> {
                if ( paper.getFilePath() != null) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    Uri uri;
                    if (paper.getFilePath().startsWith("content://")) {
                        uri = Uri.parse(paper.getFilePath());
                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } else {
                        File file = new File(paper.getFilePath());
                        uri = Uri.fromFile(file);
                    }
                    intent.setDataAndType(uri, "application/pdf");
                    context.startActivity(intent);
                }
            });

            holder.ivPdf.setOnClickListener(view -> {
                if ( paper.getFilePath() != null) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    Uri uri;
                    if (paper.getFilePath().startsWith("content://")) {
                        uri = Uri.parse(paper.getFilePath());
                        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    } else {
                        File file = new File(paper.getFilePath());
                        uri = Uri.fromFile(file);
                    }
                    intent.setDataAndType(uri, "application/pdf");
                    context.startActivity(intent);
                }
            });





        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPdf, ivMenu;
        TextView txtPaperName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPdf = itemView.findViewById(R.id.ivPdf);
            ivMenu = itemView.findViewById(R.id.ivMenu);
            txtPaperName = itemView.findViewById(R.id.txtPaperName);
        }
    }


    public void updateList(ArrayList<Paper> newList) {
        list.clear();
        list.addAll(newList);
        notifyDataSetChanged();
    }
}