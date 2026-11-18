package com.example.vecinapp.controller;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.example.vecinapp.R;
import com.example.vecinapp.model.ChatMessage;
import com.example.vecinapp.model.PublicacionRepository;

public class ChatActivity extends AppCompatActivity {
    private LinearLayout messagesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationOnClickListener(view -> finish());
        messagesContainer = findViewById(R.id.llMessages);
        EditText messageInput = findViewById(R.id.etChatMessage);
        PublicacionRepository repository = new PublicacionRepository(this);
        repository.observeMessages().observe(this, messages -> {
            messagesContainer.removeAllViews();
            for (ChatMessage message : messages) {
                TextView row = new TextView(this);
                row.setText(getString(R.string.chat_message_format, message.sender, message.content));
                row.setTextSize(15);
                row.setTextColor(getColor(R.color.vecin_ink));
                row.setBackgroundResource(R.drawable.bg_chat_message);
                row.setPadding(20, 14, 20, 14);
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
                params.setMargins(0, 0, 0, 12);
                params.gravity = getString(R.string.default_neighbor_name).equals(message.sender) ? Gravity.END : Gravity.START;
                messagesContainer.addView(row, params);
            }
        });
        findViewById(R.id.btnSendMessage).setOnClickListener(view -> {
            String content = messageInput.getText().toString().trim();
            if (content.isEmpty()) {
                messageInput.setError(getString(R.string.error_required));
                return;
            }
            repository.addMessage(new ChatMessage(getString(R.string.default_neighbor_name), content, System.currentTimeMillis()));
            messageInput.setText("");
        });
    }
}
