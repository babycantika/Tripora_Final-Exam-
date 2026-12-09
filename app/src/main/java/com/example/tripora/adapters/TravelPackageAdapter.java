package com.example.tripora.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.tripora.R;
import com.example.tripora.models.TravelPackage;

import java.util.List;
import java.util.Locale;

public class TravelPackageAdapter extends RecyclerView.Adapter<TravelPackageAdapter.ViewHolder> {

    private final Context context;
    private final List<TravelPackage> packageList;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(TravelPackage travelPackage);
        void onWishlistClick(TravelPackage travelPackage);
    }

    public TravelPackageAdapter(Context context, List<TravelPackage> packageList, OnItemClickListener listener) {
        this.context = context;
        this.packageList = packageList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_travel_package, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TravelPackage pkg = packageList.get(position);
        holder.tvPackageName.setText(pkg.getPackageName());
        holder.tvCountry.setText(String.format("%s, %s", pkg.getDestination(), pkg.getCountry()));
        holder.tvCategory.setText(pkg.getCategory());
        holder.tvDuration.setText(pkg.getDuration());
        holder.tvRating.setText(String.format(Locale.getDefault(), "%.1f", pkg.getRating()));
        holder.tvPrice.setText(String.format(Locale.getDefault(), "$%.0f", pkg.getPrice()));

        Glide.with(context)
                .load(pkg.getImageUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .centerCrop()
                .into(holder.ivPackageImage);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(pkg);
        });

        holder.btnWishlist.setOnClickListener(v -> {
            if (listener != null) listener.onWishlistClick(pkg);
        });
    }

    @Override
    public int getItemCount() {
        return packageList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPackageImage;
        TextView tvCategory, tvPackageName, tvCountry, tvRating, tvDuration, tvPrice;
        ImageButton btnWishlist;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPackageImage = itemView.findViewById(R.id.ivPackageImage);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvPackageName = itemView.findViewById(R.id.tvPackageName);
            tvCountry = itemView.findViewById(R.id.tvCountry);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnWishlist = itemView.findViewById(R.id.btnWishlist);
        }
    }
}
