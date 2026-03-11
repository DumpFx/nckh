package com.example.nckh;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AiChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // 1. TẠO GIAO DIỆN BẰNG JAVA (Không dùng XML)
        android.widget.LinearLayout root = new android.widget.LinearLayout(this);
        root.setOrientation(android.widget.LinearLayout.VERTICAL);
        root.setBackgroundColor(android.graphics.Color.parseColor("#F5F7FA"));

        // --- Header ---
        CardView header = new CardView(this);
        header.setCardElevation(dpToPx(4));
        android.widget.RelativeLayout headerLayout = new android.widget.RelativeLayout(this);
        headerLayout.setPadding(dpToPx(16), 0, dpToPx(16), 0);
        headerLayout.setLayoutParams(new android.view.ViewGroup.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, dpToPx(60)));

        ImageView btnBack = new ImageView(this);
        btnBack.setImageResource(android.R.drawable.ic_menu_revert);
        btnBack.setColorFilter(android.graphics.Color.parseColor("#333333"));
        android.widget.RelativeLayout.LayoutParams backParams = new android.widget.RelativeLayout.LayoutParams(dpToPx(32), dpToPx(32));
        backParams.addRule(android.widget.RelativeLayout.CENTER_VERTICAL);
        headerLayout.addView(btnBack, backParams);
        btnBack.setOnClickListener(v -> finish());

        TextView tvTitle = new TextView(this);
        tvTitle.setText("Cố vấn tài chính AI 🤖");
        tvTitle.setTextSize(18);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.parseColor("#333333"));
        android.widget.RelativeLayout.LayoutParams titleParams = new android.widget.RelativeLayout.LayoutParams(
                android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT, android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT);
        titleParams.addRule(android.widget.RelativeLayout.CENTER_IN_PARENT);
        headerLayout.addView(tvTitle, titleParams);
        header.addView(headerLayout);
        root.addView(header);

        // --- Vùng Chat ---
        android.widget.ScrollView scrollView = new android.widget.ScrollView(this);
        android.widget.LinearLayout.LayoutParams scrollParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 0, 1.0f);
        scrollView.setLayoutParams(scrollParams);
        scrollView.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));
        scrollView.setId(android.view.View.generateViewId());

        android.widget.LinearLayout chatContainer = new android.widget.LinearLayout(this);
        chatContainer.setOrientation(android.widget.LinearLayout.VERTICAL);

        // Bong bóng chat mẫu
        android.widget.LinearLayout bubble = new android.widget.LinearLayout(this);
        bubble.setBackgroundColor(android.graphics.Color.WHITE);
        bubble.setPadding(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));
        android.widget.LinearLayout.LayoutParams bubbleParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        bubbleParams.setMargins(0, 0, dpToPx(60), dpToPx(16));
        bubble.setLayoutParams(bubbleParams);
        TextView tvMsg = new TextView(this);
        tvMsg.setText("Chào Dũng! Mình là trợ lý AI. Mình nhận thấy dạo này bạn chi tiêu hơi nhiều cho việc Ăn uống đấy. Mình có thể giúp gì cho bạn hôm nay?");
        tvMsg.setTextColor(android.graphics.Color.parseColor("#333333"));
        bubble.addView(tvMsg);
        chatContainer.addView(bubble);
        scrollView.addView(chatContainer);
        root.addView(scrollView);

        // --- Vùng Nhập tin nhắn ---
        CardView inputCard = new CardView(this);
        inputCard.setCardElevation(dpToPx(8));
        android.widget.LinearLayout inputLayout = new android.widget.LinearLayout(this);
        inputLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        inputLayout.setPadding(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));
        inputLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);

        EditText edtChat = new EditText(this);
        edtChat.setHint("Hỏi AI về tình hình thu chi...");
        edtChat.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        edtChat.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
        inputLayout.addView(edtChat);

        ImageView btnSend = new ImageView(this);
        btnSend.setImageResource(android.R.drawable.ic_menu_send);
        btnSend.setColorFilter(android.graphics.Color.parseColor("#673AB7"));
        btnSend.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));
        inputLayout.addView(btnSend);

        inputCard.addView(inputLayout);
        root.addView(inputCard);

        // Hiển thị giao diện Java ra màn hình
        setContentView(root);

        ViewCompat.setOnApplyWindowInsetsListener(scrollView, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}