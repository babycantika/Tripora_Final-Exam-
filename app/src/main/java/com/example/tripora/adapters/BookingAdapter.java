package com.example.tripora.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.tripora.R;
import com.example.tripora.models.Booking;

import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private final Context context;
    private final List<Booking> bookingList;

    public BookingAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.tvBookingPackageName.setText(booking.getPackageName());
        holder.tvBookingStatus.setText(booking.getBookingStatus());
        holder.tvTravelerName.setText(String.format("Traveler: %s", booking.getTravelerName()));
        holder.tvTravelDate.setText(String.format("Date: %s", booking.getTravelDate()));
        holder.tvTravelersCount.setText(String.format(Locale.getDefault(), "%d Travelers", booking.getNumberOfTravelers()));
        holder.tvPaymentPreference.setText(booking.getPaymentPreference());
        holder.tvTotalPrice.setText(String.format(Locale.getDefault(), "$%.2f", booking.getTotalPrice()));
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvBookingPackageName, tvBookingStatus, tvTravelerName, tvTravelDate, tvTravelersCount, tvPaymentPreference, tvTotalPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBookingPackageName = itemView.findViewById(R.id.tvBookingPackageName);
            tvBookingStatus = itemView.findViewById(R.id.tvBookingStatus);
            tvTravelerName = itemView.findViewById(R.id.tvTravelerName);
            tvTravelDate = itemView.findViewById(R.id.tvTravelDate);
            tvTravelersCount = itemView.findViewById(R.id.tvTravelersCount);
            tvPaymentPreference = itemView.findViewById(R.id.tvPaymentPreference);
            tvTotalPrice = itemView.findViewById(R.id.tvTotalPrice);
        }
    }
}
