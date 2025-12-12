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

public class UniversalAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_BANNER = 0;
    private static final int TYPE_HEADER = 1;
    private static final int TYPE_EMAIL = 2;

    private List<Object> items;
    private OnEmailClickListener listener;

    public interface OnEmailClickListener {
        void onEmailClick(Email email, int position);
        void onStarClick(Email email, int position);
    }

    public UniversalAdapter(List<Object> items, OnEmailClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    @Override
    public int getItemViewType(int position) {
        Object item = items.get(position);
        if (item instanceof String) {
            if (item.equals("BANNER")) {
                return TYPE_BANNER;
            } else {
                return TYPE_HEADER;
            }
        } else {
            return TYPE_EMAIL;
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_BANNER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_banner, parent, false);
            return new BannerViewHolder(view);
        } else if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_section_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_email, parent, false);
            return new EmailViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        int viewType = getItemViewType(position);

        if (viewType == TYPE_BANNER) {
            // Banner doesn't need binding
        } else if (viewType == TYPE_HEADER) {
            String header = (String) items.get(position);
            HeaderViewHolder headerHolder = (HeaderViewHolder) holder;
            headerHolder.sectionTitle.setText(header);

            // Show "Edit" only for TODAY
            if (header.equals("TODAY")) {
                headerHolder.sectionEdit.setVisibility(View.VISIBLE);
            } else {
                headerHolder.sectionEdit.setVisibility(View.GONE);
            }
        } else {
            Email email = (Email) items.get(position);
            EmailViewHolder emailHolder = (EmailViewHolder) holder;

            emailHolder.senderName.setText(email.getSenderName());
            emailHolder.emailSubject.setText(email.getSubject());
            emailHolder.emailPreview.setText(email.getPreview());
            emailHolder.emailTime.setText(email.getTime());

            // Set profile initial
            String initial = email.getSenderName().substring(0, 1).toUpperCase();
            emailHolder.profileImage.setText(initial);

            // Set profile background color
            emailHolder.profileImage.setBackgroundResource(email.getProfileColor());

            // Show/hide unread dot
            if (email.isUnread()) {
                emailHolder.unreadDot.setVisibility(View.VISIBLE);
            } else {
                emailHolder.unreadDot.setVisibility(View.GONE);
            }

            // Set star icon
            if (email.isStarred()) {
                emailHolder.starIcon.setImageResource(android.R.drawable.star_big_on);
            } else {
                emailHolder.starIcon.setImageResource(android.R.drawable.star_big_off);
            }

            // Make sender name bold if unread
            if (email.isUnread()) {
                emailHolder.senderName.setTypeface(null, android.graphics.Typeface.BOLD);
            } else {
                emailHolder.senderName.setTypeface(null, android.graphics.Typeface.NORMAL);
            }

            // Click listeners
            emailHolder.itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEmailClick(email, position);
                }
            });

            emailHolder.starIcon.setOnClickListener(v -> {
                email.setStarred(!email.isStarred());
                notifyItemChanged(position);
                if (listener != null) {
                    listener.onStarClick(email, position);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // Banner ViewHolder
    static class BannerViewHolder extends RecyclerView.ViewHolder {
        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    // Header ViewHolder
    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        TextView sectionTitle;
        TextView sectionEdit;

        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            sectionTitle = itemView.findViewById(R.id.sectionTitle);
            sectionEdit = itemView.findViewById(R.id.sectionEdit);
        }
    }

    // Email ViewHolder
    static class EmailViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkboxSelect;
        TextView profileImage;
        TextView senderName;
        TextView emailSubject;
        TextView emailPreview;
        TextView emailTime;
        ImageView starIcon;
        View unreadDot;

        public EmailViewHolder(@NonNull View itemView) {
            super(itemView);
            checkboxSelect = itemView.findViewById(R.id.checkboxSelect);
            profileImage = itemView.findViewById(R.id.profileImage);
            senderName = itemView.findViewById(R.id.senderName);
            emailSubject = itemView.findViewById(R.id.emailSubject);
            emailPreview = itemView.findViewById(R.id.emailPreview);
            emailTime = itemView.findViewById(R.id.emailTime);
            starIcon = itemView.findViewById(R.id.starIcon);
            unreadDot = itemView.findViewById(R.id.unreadDot);
        }
    }
}