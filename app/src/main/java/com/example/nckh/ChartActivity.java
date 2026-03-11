package com.example.nckh;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ChartActivity extends AppCompatActivity {

    private TextView tabTuan, tabThang, tabNam, tvChartTitle, tvChartTotal;
    private CustomLineChart lineChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        android.widget.LinearLayout root = new android.widget.LinearLayout(this);
        root.setOrientation(android.widget.LinearLayout.VERTICAL);
        root.setBackgroundColor(android.graphics.Color.parseColor("#F5F7FA"));

        // --- HEADER ---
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
        tvTitle.setText("Biểu đồ xu hướng 📊");
        tvTitle.setTextSize(18);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.parseColor("#333333"));
        android.widget.RelativeLayout.LayoutParams titleParams = new android.widget.RelativeLayout.LayoutParams(android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT, android.widget.RelativeLayout.LayoutParams.WRAP_CONTENT);
        titleParams.addRule(android.widget.RelativeLayout.CENTER_IN_PARENT);
        headerLayout.addView(tvTitle, titleParams);
        header.addView(headerLayout);
        root.addView(header);

        // --- BODY ---
        android.widget.LinearLayout body = new android.widget.LinearLayout(this);
        body.setOrientation(android.widget.LinearLayout.VERTICAL);
        body.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));

        // Thanh chọn Tabs
        CardView tabCard = new CardView(this);
        tabCard.setRadius(dpToPx(20));
        tabCard.setCardBackgroundColor(android.graphics.Color.parseColor("#E0E0E0"));
        android.widget.LinearLayout.LayoutParams tabParams = new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, dpToPx(40));
        tabParams.bottomMargin = dpToPx(16);
        tabCard.setLayoutParams(tabParams);

        android.widget.LinearLayout tabLayout = new android.widget.LinearLayout(this);
        tabLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        tabLayout.setWeightSum(3);
        tabLayout.setPadding(dpToPx(2), dpToPx(2), dpToPx(2), dpToPx(2));

        tabTuan = new TextView(this);
        tabTuan.setText("Tuần");
        tabTuan.setGravity(android.view.Gravity.CENTER);
        tabTuan.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 1.0f));

        tabThang = new TextView(this);
        tabThang.setText("Tháng");
        tabThang.setGravity(android.view.Gravity.CENTER);
        tabThang.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 1.0f));

        tabNam = new TextView(this);
        tabNam.setText("Năm");
        tabNam.setGravity(android.view.Gravity.CENTER);
        tabNam.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.MATCH_PARENT, 1.0f));

        tabLayout.addView(tabTuan);
        tabLayout.addView(tabThang);
        tabLayout.addView(tabNam);
        tabCard.addView(tabLayout);
        body.addView(tabCard);

        // --- KHU VỰC BIỂU ĐỒ ---
        CardView chartCard = new CardView(this);
        chartCard.setRadius(dpToPx(16));
        chartCard.setLayoutParams(new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, dpToPx(300)));

        android.widget.LinearLayout chartLayout = new android.widget.LinearLayout(this);
        chartLayout.setOrientation(android.widget.LinearLayout.VERTICAL);
        chartLayout.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));

        tvChartTitle = new TextView(this);
        tvChartTitle.setTextColor(android.graphics.Color.parseColor("#888888"));

        tvChartTotal = new TextView(this);
        tvChartTotal.setTextSize(24);
        tvChartTotal.setTypeface(null, android.graphics.Typeface.BOLD);
        tvChartTotal.setTextColor(android.graphics.Color.parseColor("#333333"));

        chartLayout.addView(tvChartTitle);
        chartLayout.addView(tvChartTotal);

        // --- THÊM CÂU THẦN CHÚ VÀO THANH CUỘN NGANG ---
        android.widget.HorizontalScrollView hScroll = new android.widget.HorizontalScrollView(this);
        android.widget.LinearLayout.LayoutParams hScrollParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.MATCH_PARENT);
        hScrollParams.topMargin = dpToPx(16);
        hScroll.setLayoutParams(hScrollParams);
        hScroll.setHorizontalScrollBarEnabled(false);
        hScroll.setFillViewport(true); // QUAN TRỌNG NHẤT: ÉP BIỂU ĐỒ HIỂN THỊ ĐỦ CHIỀU CAO

        lineChart = new CustomLineChart(this);
        hScroll.addView(lineChart, new android.widget.FrameLayout.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT, android.view.ViewGroup.LayoutParams.MATCH_PARENT));

        chartLayout.addView(hScroll);
        chartCard.addView(chartLayout);
        body.addView(chartCard);

        root.addView(body);
        setContentView(root);

        // Logic tương tác tab
        kichHoatTab(tabTuan, "Tổng chi tiêu tuần này", "1.250.000đ");

        tabTuan.setOnClickListener(v -> kichHoatTab(tabTuan, "Tổng chi tiêu tuần này", "1.250.000đ"));
        tabThang.setOnClickListener(v -> kichHoatTab(tabThang, "Tổng chi tiêu tháng này", "5.400.000đ"));
        tabNam.setOnClickListener(v -> kichHoatTab(tabNam, "Tổng chi tiêu năm nay", "42.000.000đ"));
    }

    private void kichHoatTab(TextView tab, String title, String total) {
        tabTuan.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        tabTuan.setTextColor(android.graphics.Color.parseColor("#555555"));
        tabThang.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        tabThang.setTextColor(android.graphics.Color.parseColor("#555555"));
        tabNam.setBackgroundColor(android.graphics.Color.TRANSPARENT);
        tabNam.setTextColor(android.graphics.Color.parseColor("#555555"));

        android.graphics.drawable.GradientDrawable bgXanh = new android.graphics.drawable.GradientDrawable();
        bgXanh.setColor(android.graphics.Color.parseColor("#00BCD4"));
        bgXanh.setCornerRadius(dpToPx(18));

        tab.setBackground(bgXanh);
        tab.setTextColor(android.graphics.Color.WHITE);

        tvChartTitle.setText(title);
        tvChartTotal.setText(total);

        // Đổ dữ liệu
        if (tab == tabTuan) {
            float[] data = {120, 200, 50, 300, 150, 400, 30};
            String[] labels = {"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
            lineChart.setData(data, labels);
        } else if (tab == tabThang) {
            float[] data = {1200, 800, 1500, 1900};
            String[] labels = {"Tuần 1", "Tuần 2", "Tuần 3", "Tuần 4"};
            lineChart.setData(data, labels);
        } else if (tab == tabNam) {
            float[] data = {3.5f, 4.2f, 2.8f, 5.0f, 6.1f, 4.5f, 3.8f, 5.5f, 4.0f, 6.8f, 5.2f, 7.5f};
            String[] labels = {"T1", "T2", "T3", "T4", "T5", "T6", "T7", "T8", "T9", "T10", "T11", "T12"};
            lineChart.setData(data, labels);
        }
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    // =========================================================================
    // CỖ MÁY VẼ BIỂU ĐỒ ĐƯỜNG
    // =========================================================================
    // =========================================================================
    // CỖ MÁY VẼ BIỂU ĐỒ ĐƯỜNG - BẢN NÂNG CẤP "PRO MAX" (THOÁNG ĐÃNG, CÓ LƯỚI DỌC)
    // =========================================================================
    class CustomLineChart extends View {
        private float[] dataPoints = new float[0];
        private String[] xLabels = new String[0];

        private Paint linePaint, pointPaint, innerPointPaint, textPaint, gridPaint;

        public CustomLineChart(Context context) {
            super(context);
            // 1. Bút vẽ Đường kẻ chính
            linePaint = new Paint();
            linePaint.setColor(android.graphics.Color.parseColor("#00BCD4"));
            linePaint.setStrokeWidth(dpToPx(3));
            linePaint.setStyle(Paint.Style.STROKE);
            linePaint.setAntiAlias(true);

            // 2. Bút vẽ Điểm tròn (Viền màu xanh)
            pointPaint = new Paint();
            pointPaint.setColor(android.graphics.Color.parseColor("#00BCD4"));
            pointPaint.setStyle(Paint.Style.FILL);
            pointPaint.setAntiAlias(true);

            // 3. Bút vẽ Điểm tròn (Lõi màu trắng) tạo hiệu ứng Donut
            innerPointPaint = new Paint();
            innerPointPaint.setColor(android.graphics.Color.WHITE);
            innerPointPaint.setStyle(Paint.Style.FILL);
            innerPointPaint.setAntiAlias(true);

            // 4. Bút vẽ Chữ
            textPaint = new Paint();
            textPaint.setColor(android.graphics.Color.parseColor("#888888"));
            textPaint.setTextSize(dpToPx(12));
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setAntiAlias(true);

            // 5. Bút vẽ Đường gióng dọc (Lưới mờ)
            gridPaint = new Paint();
            gridPaint.setColor(android.graphics.Color.parseColor("#EEEEEE"));
            gridPaint.setStrokeWidth(dpToPx(1));
            gridPaint.setStyle(Paint.Style.STROKE);
            gridPaint.setAntiAlias(true);
        }

        public void setData(float[] data, String[] labels) {
            this.dataPoints = data;
            this.xLabels = labels;

            // TĂNG MẠNH KHOẢNG CÁCH GIỮA CÁC ĐIỂM (TỪ 45 LÊN 65) ĐỂ KHÔNG BỊ DÍNH CHỮ
            int minWidthPerPoint = dpToPx(65);
            int paddingHorizontal = dpToPx(30);

            // Tính toán chiều dài mới của cuộn dây biểu đồ
            int requiredWidth = ((data.length - 1) * minWidthPerPoint) + (2 * paddingHorizontal);
            int screenWidth = getResources().getDisplayMetrics().widthPixels - dpToPx(64);
            int finalWidth = Math.max(requiredWidth, screenWidth);

            setLayoutParams(new android.widget.FrameLayout.LayoutParams(finalWidth, android.view.ViewGroup.LayoutParams.MATCH_PARENT));

            requestLayout();
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            if (dataPoints == null || dataPoints.length < 2) return;

            int width = getWidth();
            int height = getHeight();
            if (height <= 0) return;

            // Đẩy biểu đồ lên cao hơn và dìm đỉnh xuống một chút cho "dễ thở"
            int paddingBottom = dpToPx(40);
            int paddingTop = dpToPx(30);
            int paddingHorizontal = dpToPx(30);

            int chartHeight = height - paddingBottom - paddingTop;
            int chartWidth = width - (2 * paddingHorizontal);

            float maxData = 0;
            for (float val : dataPoints) {
                if (val > maxData) maxData = val;
            }
            if (maxData == 0) maxData = 1;

            // Tăng trần đồ thị lên 15% để điểm cao nhất không bao giờ chạm nóc
            maxData = maxData * 1.15f;

            float xStep = (float) chartWidth / (dataPoints.length - 1);

            Path path = new Path();

            // BƯỚC 1: VẼ LƯỚI DỌC MỜ VÀ CHỮ (Để chúng nằm chìm dưới biểu đồ)
            for (int i = 0; i < dataPoints.length; i++) {
                float x = paddingHorizontal + (i * xStep);

                // Vẽ vạch gióng dọc
                canvas.drawLine(x, paddingTop, x, height - paddingBottom + dpToPx(5), gridPaint);

                // Vẽ chữ tháng ở chân vạch gióng
                if (i < xLabels.length) {
                    canvas.drawText(xLabels[i], x, height - dpToPx(12), textPaint);
                }
            }

            // BƯỚC 2: VẼ ĐƯỜNG KẺ GẤP KHÚC
            for (int i = 0; i < dataPoints.length; i++) {
                float x = paddingHorizontal + (i * xStep);
                float y = paddingTop + chartHeight - (dataPoints[i] / maxData * chartHeight);

                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
            }
            canvas.drawPath(path, linePaint);

            // BƯỚC 3: VẼ CÁC NỐT TRÒN LÊN ĐỈNH
            for (int i = 0; i < dataPoints.length; i++) {
                float x = paddingHorizontal + (i * xStep);
                float y = paddingTop + chartHeight - (dataPoints[i] / maxData * chartHeight);

                canvas.drawCircle(x, y, dpToPx(6), pointPaint);      // Hình tròn viền ngoài
                canvas.drawCircle(x, y, dpToPx(3), innerPointPaint); // Lõi trắng tinh tế
            }
        }
    }
}