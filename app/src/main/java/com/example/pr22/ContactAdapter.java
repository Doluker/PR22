package com.example.pr22;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {
    private ArrayList<HashMap<String, String>> contacts;
    private OnContactClickListener listener;
    public interface OnContactClickListener {
        void onContactClick(String phoneNumber);
    }
    public ContactAdapter(ArrayList<HashMap<String, String>> contacts, OnContactClickListener listener) {
        this.contacts = contacts;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact, parent, false);
        return new ContactViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        HashMap<String, String> contact = contacts.get(position);
        String name = contact.get("name");
        final String phone = contact.get("phone");
        holder.tvName.setText(name);
        holder.tvPhone.setText(phone);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onContactClick(phone);
                }
            }
        });
    }
    @Override
    public int getItemCount() {
        return contacts.size();
    }
    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvContactName);
            tvPhone = itemView.findViewById(R.id.tvContactPhone);
        }
    }
}