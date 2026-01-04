package com.example.legalnect.Users.TopLawyers;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.List;

public class TopLawyerAdapter extends RecyclerView.Adapter<TopLawyerAdapter.ViewHolder> {

    private Context context;
    private List<TopLawyersModel> lawyers;

    public TopLawyerAdapter(Context context, List<TopLawyersModel> lawyers) {
        this.context = context;
        this.lawyers = lawyers;
    }

    @NonNull
    @Override
    public TopLawyerAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_top_lawyers, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TopLawyerAdapter.ViewHolder holder, int position) {
        TopLawyersModel l = lawyers.get(position);
        holder.tvName.setText(l.getName());
        holder.tvAddress.setText(l.getAddress());
        holder.tvFee.setText("Fee: " + l.getFee());

        // Animations: fade + scale
        Animation fade = AnimationUtils.loadAnimation(context, R.anim.item_fade_in);
        Animation scale = AnimationUtils.loadAnimation(context, R.anim.item_scale);
        holder.itemView.startAnimation(fade);
        holder.itemView.startAnimation(scale);

        holder.imgCall.setOnClickListener(v -> {
            // Open phone dialer with number
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + l.getPhone()));
            context.startActivity(intent);
        });

        // Optional: item click
        holder.itemView.setOnClickListener(v -> {
            // Could open details page or show bottom sheet
        });
    }

    @Override
    public int getItemCount() {
        return lawyers.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvAddress, tvFee;
        ImageView imgCall;
        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_name);
            tvAddress = itemView.findViewById(R.id.tv_address);
            tvFee = itemView.findViewById(R.id.tv_fee);
            imgCall = itemView.findViewById(R.id.img_call);
        }
    }

    // Prevent animation re-bind issues
    @Override
    public void onViewDetachedFromWindow(@NonNull ViewHolder holder) {
        holder.itemView.clearAnimation();
    }
}