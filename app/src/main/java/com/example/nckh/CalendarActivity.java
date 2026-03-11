package com.example.nckh;

import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalendarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        android.widget.LinearLayout root = new android.widget.LinearLayout(this);
        root.setOrientation(android.widget.LinearLayout.VERTICAL);
        root.setBackgroundColor(android.graphics.Color.parseColor("#F5F7FA"));

        // Header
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
        tvTitle.setText("Lịch chi tiêu 📅");
        tvTitle.setTextSize(18);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.parseColor("#333333"));
        android.widget.RelativeLayout.LayoutParams titleParams = new android.widget.RelativeLayout.LayoutParams(android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT, android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT);
        titleParams.addRule(android.widget.RelativeLayout.CENTER_IN_PARENT);
        headerLayout.addView(tvTitle, titleParams);
        header.addView(headerLayout);
        root.addView(header);

        // Body
        android.widget.ScrollView scrollView = new android.widget.ScrollView(this);
        scrollView.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));
        android.widget.LinearLayout body = new android.widget.LinearLayout(this);
        body.setOrientation(android.widget.LinearLayout.VERTICAL);

        CardView calCard = new CardView(this);
        calCard.setRadius(dpToPx(16));
        android.widget.LinearLayout.LayoutParams calParams = new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        calParams.bottomMargin = dpToPx(16);
        calCard.setLayoutParams(calParams);
        CalendarView calendarView = new CalendarView(this);
        calCard.addView(calendarView);
        body.addView(calCard);

        TextView tvNgayChon = new TextView(this);
        tvNgayChon.setText("Chi tiết: Hôm nay");
        tvNgayChon.setTextSize(16);
        tvNgayChon.setTypeface(null, android.graphics.Typeface.BOLD);
        tvNgayChon.setTextColor(android.graphics.Color.parseColor("#333333"));
        body.addView(tvNgayChon);

        CardView detailCard = new CardView(this);
        detailCard.setRadius(dpToPx(16));
        detailCard.setLayoutParams(new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT));
        android.widget.LinearLayout detailLayout = new android.widget.LinearLayout(this);
        detailLayout.setOrientation(android.widget.LinearLayout.VERTICAL);
        detailLayout.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));

        TextView tvTongChi = new TextView(this);
        tvTongChi.setText("Tổng chi: - 120.000đ");
        tvTongChi.setTextColor(android.graphics.Color.parseColor("#FF4B4B"));
        tvTongChi.setTextSize(16);
        tvTongChi.setTypeface(null, android.graphics.Typeface.BOLD);
        detailLayout.addView(tvTongChi);

        detailCard.addView(detailLayout);
        body.addView(detailCard);

        scrollView.addView(body);
        root.addView(scrollView);

        setContentView(root);

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            tvNgayChon.setText("Chi tiết ngày: " + dayOfMonth + "/" + (month + 1) + "/" + year);
            if(dayOfMonth % 2 == 0) tvTongChi.setText("Tổng chi: - 120.000đ");
            else tvTongChi.setText("Tổng chi: 0đ (Không có giao dịch)");
        });
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}