package com.example.legalnect.Users;

import com.example.legalnect.R;
import com.example.legalnect.Users.chatbot.ChatAdapter;
import com.example.legalnect.Users.chatbot.ChatMessage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ChatbotFragment extends Fragment {

    private RecyclerView recyclerView;
    private EditText editTextMessage;
    private ImageButton buttonSend;
    private ChatAdapter chatAdapter;
    private final List<ChatMessage> chatList = new ArrayList<>();

    // 🔑 Replace with your real Perplexity API key
    private final String apiKey = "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";
    private final String apiUrl = "https://api.perplexity.ai/chat/completions";
    private final String modelName = "sonar";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chatbot, container, false);

        // Ensure window resizes for keyboard
        requireActivity().getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN
                        | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        );

        recyclerView = view.findViewById(R.id.recyclerViewChat);
        editTextMessage = view.findViewById(R.id.editTextMessage);
        buttonSend = view.findViewById(R.id.buttonSend);

        // prevent RecyclerView from stealing focus
        recyclerView.setFocusable(false);
        recyclerView.setFocusableInTouchMode(false);

        chatAdapter = new ChatAdapter(chatList);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(chatAdapter);

        // explicit click to show keyboard (helps on some devices)
        editTextMessage.setOnClickListener(v -> {
            editTextMessage.requestFocus();
            InputMethodManager imm = (InputMethodManager) requireActivity()
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) imm.showSoftInput(editTextMessage, InputMethodManager.SHOW_IMPLICIT);
        });

        // disclaimer and send button
        showDisclaimer();
        buttonSend.setOnClickListener(v -> sendMessage());

        return view;
    }


    // Show legal disclaimer
    private void showDisclaimer() {
        new androidx.appcompat.app.AlertDialog.Builder(requireContext(), R.style.WhiteDialogTheme)
                .setTitle("Disclaimer")
                .setMessage("Do NOT share any personal or sensitive information with the AI.")
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }


    private void sendMessage() {
        String question = editTextMessage.getText().toString().trim();
        if (question.isEmpty()) return;

        // Add user message
        ChatMessage userMsg = new ChatMessage("user", question);
        chatList.add(userMsg);
        chatAdapter.notifyItemInserted(chatList.size() - 1);
        recyclerView.scrollToPosition(chatList.size() - 1);

        editTextMessage.setText("");

        // Show typing indicator
        ChatMessage typingMsg = new ChatMessage("typing", "Legalnect AI is typing...");
        chatList.add(typingMsg);
        requireActivity().runOnUiThread(() -> {
            chatAdapter.notifyItemInserted(chatList.size() - 1);
            recyclerView.scrollToPosition(chatList.size() - 1);
        });

        // Fetch AI reply
        new Thread(() -> {
            try {
                String responseJson = postChatToApi();
                String reply = extractFirstContent(responseJson);

                if (reply == null || reply.isEmpty()) {
                    reply = "Could you clarify your question?";
                }

                ChatMessage botMsg = new ChatMessage("bot", reply);

                requireActivity().runOnUiThread(() -> {
                    // Remove typing indicator
                    int typingIndex = chatList.size() - 1;
                    if (typingIndex >= 0 && "typing".equals(chatList.get(typingIndex).getSender())) {
                        chatList.remove(typingIndex);
                        chatAdapter.notifyItemRemoved(typingIndex);
                    }

                    // Add real bot message
                    chatList.add(botMsg);
                    chatAdapter.notifyItemInserted(chatList.size() - 1);
                    recyclerView.scrollToPosition(chatList.size() - 1);
                });
            } catch (Exception e) {
                e.printStackTrace();
                requireActivity().runOnUiThread(() -> {
                    // Remove typing indicator
                    int typingIndex = chatList.size() - 1;
                    if (typingIndex >= 0 && "typing".equals(chatList.get(typingIndex).getSender())) {
                        chatList.remove(typingIndex);
                        chatAdapter.notifyItemRemoved(typingIndex);
                    }

                    ChatMessage botMsg = new ChatMessage("bot", "⚠️ Connection error. Try again.");
                    chatList.add(botMsg);
                    chatAdapter.notifyItemInserted(chatList.size() - 1);
                    recyclerView.scrollToPosition(chatList.size() - 1);
                });
            }
        }).start();
    }

    // Sends the full conversation (system + all user/bot messages)
    private String postChatToApi() throws Exception {
        JSONObject json = new JSONObject();
        json.put("model", modelName);

        JSONArray messages = new JSONArray();

        // System message
        JSONObject sysMsg = new JSONObject();
        sysMsg.put("role", "system");
        sysMsg.put("content",
                "You are Legalnect AI, a professional legal assistant specializing in Indian law. " +
                        "When the user asks legal questions, provide short, precise, and clear general legal information based on Indian laws. " +
                        "Do not give personal legal advice. " +
                        "For non-legal or casual questions, respond briefly and politely in a friendly manner. " +
                        "Always keep answers concise, easy to understand, and professional. " +
                        "End all legal responses with 'Thank you from Legalnect' and optionally ask if the user needs further guidance."
        );

        messages.put(sysMsg);

        // Add conversation history
        for (ChatMessage msg : chatList) {
            if ("typing".equals(msg.getSender())) continue;

            JSONObject jsonMsg = new JSONObject();
            if ("user".equals(msg.getSender())) {
                jsonMsg.put("role", "user");
            } else if ("bot".equals(msg.getSender())) {
                jsonMsg.put("role", "assistant");
            } else {
                continue;
            }
            jsonMsg.put("content", msg.getMessage());
            messages.put(jsonMsg);
        }

        json.put("messages", messages);

        byte[] postData = json.toString().getBytes(StandardCharsets.UTF_8);

        URL url = new URL(apiUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Authorization", "Bearer " + apiKey);
        conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

        try (OutputStream os = conn.getOutputStream()) {
            os.write(postData);
        }

        InputStream is;
        if (conn.getResponseCode() >= 400) {
            is = conn.getErrorStream();
        } else {
            is = conn.getInputStream();
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }

        Log.d("ChatbotAPI", "HTTP " + conn.getResponseCode() + " → " + response);

        return response.toString();
    }

    private String extractFirstContent(String json) {
        try {
            JSONObject obj = new JSONObject(json);
            JSONArray choices = obj.optJSONArray("choices");
            if (choices != null && choices.length() > 0) {
                JSONObject firstChoice = choices.getJSONObject(0);
                JSONObject message = firstChoice.optJSONObject("message");
                if (message != null) {
                    return message.optString("content", null);
                }
            }
        } catch (Exception e) {
            Log.e("ChatbotAPI", "Parsing error", e);
        }
        return null;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        chatList.clear();
    }
}
