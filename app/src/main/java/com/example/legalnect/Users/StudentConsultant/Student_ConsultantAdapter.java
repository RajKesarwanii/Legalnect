package com.example.legalnect.Users.StudentConsultant;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.List;

public class Student_ConsultantAdapter extends RecyclerView.Adapter<Student_ConsultantAdapter.ViewHolder> {

    private Context context;
    private List<Student_ConsultantModel> contactList;

    public Student_ConsultantAdapter(Context context, List<Student_ConsultantModel> contactList) {
        this.context = context;
        this.contactList = contactList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView icon, callButton;
        TextView name;
        CardView cardView;

        public ViewHolder(View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.icon);
            name = itemView.findViewById(R.id.name);
            callButton = itemView.findViewById(R.id.callButton);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }

    @Override
    public Student_ConsultantAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(Student_ConsultantAdapter.ViewHolder holder, int position) {
        Student_ConsultantModel contact = contactList.get(position);
        holder.icon.setImageResource(contact.getIconRes());
        holder.name.setText(contact.getName());

        holder.callButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + contact.getPhone()));
            context.startActivity(intent);
        });

        // Animation on card
        holder.cardView.setAnimation(AnimationUtils.loadAnimation(context, R.anim.slide_in));
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }
}
