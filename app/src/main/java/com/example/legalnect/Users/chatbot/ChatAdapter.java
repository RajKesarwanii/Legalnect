package com.example.legalnect.Users.chatbot;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.legalnect.R;

import java.util.List;

public class ChatAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private final List<ChatMessage> chatList;
    private static final int VIEW_TYPE_USER = 1;
    private static final int VIEW_TYPE_BOT = 2;
    private static final int VIEW_TYPE_TYPING = 3;

    public ChatAdapter(List<ChatMessage> chatList) {
        this.chatList = chatList;
    }

    @Override
    public int getItemViewType(int position) {
        String sender = chatList.get(position).getSender();
        if (sender.equalsIgnoreCase("user")) return VIEW_TYPE_USER;
        if (sender.equalsIgnoreCase("typing")) return VIEW_TYPE_TYPING;
        return VIEW_TYPE_BOT;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == VIEW_TYPE_USER) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_user_message, parent, false);
            return new UserViewHolder(view);
        } else if (viewType == VIEW_TYPE_TYPING) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_bot_typing, parent, false);
            return new TypingViewHolder(view);
        } else {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_bot_message, parent, false);
            return new BotViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        ChatMessage msg = chatList.get(position);
        if (holder instanceof UserViewHolder) {
            ((UserViewHolder) holder).message.setText(msg.getMessage());
        } else if (holder instanceof BotViewHolder) {
            ((BotViewHolder) holder).message.setText(msg.getMessage());
        }
        // TypingViewHolder me kuch nahi karna, wo animation/text khud se chalega
    }

    @Override
    public int getItemCount() {
        return chatList.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView message;
        UserViewHolder(View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.userMessageText);
        }
    }

    static class BotViewHolder extends RecyclerView.ViewHolder {
        TextView message;
        BotViewHolder(View itemView) {
            super(itemView);
            message = itemView.findViewById(R.id.botMessageText);
        }
    }

    static class TypingViewHolder extends RecyclerView.ViewHolder {
        TypingViewHolder(View itemView) {
            super(itemView);
        }
    }
}