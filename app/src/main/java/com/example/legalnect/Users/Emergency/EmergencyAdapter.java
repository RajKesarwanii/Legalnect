package com.example.legalnect.Users.Emergency;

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

public class EmergencyAdapter extends RecyclerView.Adapter<EmergencyAdapter.ViewHolder> {

    private Context context;
    private List<EmergencyContact> contactList;

    public EmergencyAdapter(Context context, List<EmergencyContact> contactList) {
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
    public EmergencyAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_emergency, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(EmergencyAdapter.ViewHolder holder, int position) {
        EmergencyContact contact = contactList.get(position);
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
