package com.example.legalnect.Users.LegalDocs;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.List;

public class DocumentAdapter extends RecyclerView.Adapter<DocumentAdapter.ViewHolder> {

    private List<DocumentModel> docList;
    private Context context;

    public DocumentAdapter(Context context, List<DocumentModel> docList) {
        this.context = context;
        this.docList = docList;
    }

    @Override
    public DocumentAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_legal_docs, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(DocumentAdapter.ViewHolder holder, int position) {
        DocumentModel document = docList.get(position);

        // 🔹 Set title and icon
        holder.docTitle.setText(document.getTitle());
        holder.docIcon.setImageResource(document.getIcon());

        // 🔹 Set document charge (NEW)
        holder.docCharge.setText("Charges: " + document.getCharge());

        // 🔹 Animation (optional)
        Animation animation = AnimationUtils.loadAnimation(context, R.anim.fade_in_slide_up);
        holder.itemView.startAnimation(animation);

        // 🔹 Redirect button listener
        holder.bookBtn.setOnClickListener(v -> {
            // Create intent for MainActivity2
//            Intent intent = new Intent(context, MainActivity2.class);
//
//            // Send document details to next page
//            intent.putExtra("document_title", document.getTitle());
//            intent.putExtra("document_charge", document.getCharge());
//
//            // Important: if adapter context is not an activity
//            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//
//            context.startActivity(intent);
            Toast.makeText(context, "Available Soon", Toast.LENGTH_SHORT).show();

        });
    }

    @Override
    public int getItemCount() {
        return docList.size();
    }

    // ✅ ViewHolder class
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView docIcon;
        TextView docTitle, docCharge; // NEW: docCharge added
        Button bookBtn;

        public ViewHolder(View itemView) {
            super(itemView);
            docIcon = itemView.findViewById(R.id.docIcon);
            docTitle = itemView.findViewById(R.id.docTitle);
            docCharge = itemView.findViewById(R.id.docCharge); // ✅ initialize new TextView
            bookBtn = itemView.findViewById(R.id.bookBtn);
        }
    }
}