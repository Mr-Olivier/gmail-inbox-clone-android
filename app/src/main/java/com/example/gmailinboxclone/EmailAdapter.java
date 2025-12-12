package com.example.gmailinboxclone;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class EmailAdapter extends RecyclerView.Adapter<EmailAdapter.EmailViewHolder> {

    private List<Email> emailList;
    private OnEmailClickListener listener;

    // Interface for click events
    public interface OnEmailClickListener {
        void onEmailClick(Email email, int position);
        void onStarClick(Email email, int position);
    }

    public EmailAdapter(List<Email> emailList, OnEmailClickListener listener) {
        this.emailList = emailList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EmailViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_email, parent, false);
        return new EmailViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull EmailViewHolder holder, int position) {
        Email email = emailList.get(position);

        holder.senderName.setText(email.getSenderName());
        holder.emailSubject.setText(email.getSubject());
        holder.emailPreview.setText(email.getPreview());
        holder.emailTime.setText(email.getTime());

        // Set profile initial (first letter of sender name)
        String initial = email.getSenderName().substring(0, 1).toUpperCase();
        holder.profileImage.setText(initial);

        // Set profile background color
        holder.profileImage.setBackgroundResource(email.getProfileColor());

        // Show/hide unread dot
        if (email.isUnread()) {
            holder.unreadDot.setVisibility(View.VISIBLE);
        } else {
            holder.unreadDot.setVisibility(View.GONE);
        }

        // Set star icon based on starred status
        if (email.isStarred()) {
            holder.starIcon.setImageResource(android.R.drawable.star_big_on);
        } else {
            holder.starIcon.setImageResource(android.R.drawable.star_big_off);
        }

        // Make sender name bold if unread
        if (email.isUnread()) {
            holder.senderName.setTypeface(null, android.graphics.Typeface.BOLD);
        } else {
            holder.senderName.setTypeface(null, android.graphics.Typeface.NORMAL);
        }

        // Click listeners
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEmailClick(email, position);
            }
        });

        holder.starIcon.setOnClickListener(v -> {
            email.setStarred(!email.isStarred());
            notifyItemChanged(position);
            if (listener != null) {
                listener.onStarClick(email, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return emailList.size();
    }

    static class EmailViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkboxSelect;
        TextView profileImage;  // Changed from ImageView to TextView
        TextView senderName;
        TextView emailSubject;
        TextView emailPreview;
        TextView emailTime;
        ImageView starIcon;
        View unreadDot;  // Added for blue dot indicator

        public EmailViewHolder(@NonNull View itemView) {
            super(itemView);
            checkboxSelect = itemView.findViewById(R.id.checkboxSelect);
            profileImage = itemView.findViewById(R.id.profileImage);  // Now a TextView
            senderName = itemView.findViewById(R.id.senderName);
            emailSubject = itemView.findViewById(R.id.emailSubject);
            emailPreview = itemView.findViewById(R.id.emailPreview);
            emailTime = itemView.findViewById(R.id.emailTime);
            starIcon = itemView.findViewById(R.id.starIcon);
            unreadDot = itemView.findViewById(R.id.unreadDot);  // Added
        }
    }
}