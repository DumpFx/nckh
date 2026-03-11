package com.example.nckh;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

public class MainActivity extends AppCompatActivity {

    // ==========================================
    // 1. KHAI BÁO BIẾN GIAO DIỆN
    // ==========================================
    private FloatingActionButton fabThemGiaoDich;
    private TextView tvTongSoDu;
    private CardView cvThayDoiRong, cvNhungCotMoc, cvPhanTichThem; // Thêm cvPhanTichThem

    private CardView cvLoaiThoiGian, cvChonNgayThang;
    private TextView tvLoaiThoiGian, tvChonNgayThang;

    private String cheDoThoiGian = "Tháng";

    // ==========================================
    // 2. VÒNG ĐỜI ACTIVITY (KHỞI TẠO)
    // ==========================================
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fabThemGiaoDich = findViewById(R.id.fabThemGiaoDich);
        tvTongSoDu = findViewById(R.id.tvTongSoDu);
        cvThayDoiRong = findViewById(R.id.cvThayDoiRong);

        cvNhungCotMoc = findViewById(R.id.cvNhungCotMoc);
        cvPhanTichThem = findViewById(R.id.cvPhanTichThem); // Ánh xạ nút Phân tích

        cvLoaiThoiGian = findViewById(R.id.cvLoaiThoiGian);
        tvLoaiThoiGian = findViewById(R.id.tvLoaiThoiGian);
        cvChonNgayThang = findViewById(R.id.cvChonNgayThang);
        tvChonNgayThang = findViewById(R.id.tvChonNgayThang);

        fabThemGiaoDich.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ThemGiaoDichActivity.class)));
        cvThayDoiRong.setOnClickListener(v -> hienThiChiTietThayDoiRong());
        cvLoaiThoiGian.setOnClickListener(v -> hienThiMenuLoaiThoiGian());
        cvChonNgayThang.setOnClickListener(v -> xuLyChonThoiGianChiTiet());

        if(cvNhungCotMoc != null) cvNhungCotMoc.setOnClickListener(v -> hienThiNhungCotMoc());

        // Bắt sự kiện cho nút Phân tích thêm
        if(cvPhanTichThem != null) cvPhanTichThem.setOnClickListener(v -> hienThiMenuPhanTich());
    }

    // ==========================================
    // 3. TÍNH NĂNG MỚI: MENU PHÂN TÍCH & AI
    // ==========================================
    private void hienThiMenuPhanTich() {
        com.google.android.material.bottomsheet.BottomSheetDialog dialog = taoBottomSheetDialogChung("Phân tích & Cố vấn");

        android.widget.LinearLayout listContainer = new android.widget.LinearLayout(this);
        listContainer.setOrientation(android.widget.LinearLayout.VERTICAL);

        // Nút 1: Chuyển sang màn hình Chat AI
        View.OnClickListener clickAI = v -> {
            dialog.dismiss();
            startActivity(new Intent(MainActivity.this, AiChatActivity.class));
        };
        listContainer.addView(taoOPhanTich("Cố vấn tài chính AI", "Phân tích thông minh & đưa ra lời khuyên", android.R.drawable.ic_menu_help, "#673AB7", "#EDE7F6", clickAI));

        // Nút 2: Chuyển sang màn hình Biểu đồ
        View.OnClickListener clickChart = v -> {
            dialog.dismiss();
            startActivity(new Intent(MainActivity.this, ChartActivity.class));
        };
        listContainer.addView(taoOPhanTich("Biểu đồ xu hướng", "Theo dõi mức chi tiêu qua từng giai đoạn", android.R.drawable.ic_menu_sort_by_size, "#00BCD4", "#E0F7FA", clickChart));

        // Nút 3: Chuyển sang màn hình Lịch chi tiêu
        View.OnClickListener clickCalendar = v -> {
            dialog.dismiss();
            startActivity(new Intent(MainActivity.this, CalendarActivity.class));
        };
        listContainer.addView(taoOPhanTich("Lịch chi tiêu", "Xem chi tiết giao dịch theo chế độ Lịch", android.R.drawable.ic_menu_month, "#FF9800", "#FFF3E0", clickCalendar));

        hoanThienBottomSheet(dialog, listContainer);
    }   

    // Cỗ máy đúc khối Phân tích (Ngang, chữ to rõ ràng)
    private CardView taoOPhanTich(String tieuDe, String moTa, int iconRes, String mauIcon, String mauNenIcon, View.OnClickListener listener) {
        CardView card = new CardView(this);
        android.widget.LinearLayout.LayoutParams cardParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 0, 0, dpToPx(12));
        card.setLayoutParams(cardParams);
        card.setRadius(dpToPx(16));
        card.setCardElevation(0);
        card.setCardBackgroundColor(android.graphics.Color.parseColor("#F8F9FA")); // Nền xám nhạt

        android.util.TypedValue outValue = new android.util.TypedValue();
        getTheme().resolveAttribute(android.R.attr.selectableItemBackground, outValue, true);
        card.setForeground(getDrawable(outValue.resourceId));
        card.setClickable(true);
        card.setOnClickListener(listener);

        android.widget.LinearLayout inner = new android.widget.LinearLayout(this);
        inner.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        inner.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));
        inner.setGravity(android.view.Gravity.CENTER_VERTICAL);

        // Vòng tròn chứa Icon
        CardView iconWrapper = new CardView(this);
        iconWrapper.setRadius(dpToPx(24));
        iconWrapper.setCardElevation(0);
        iconWrapper.setCardBackgroundColor(android.graphics.Color.parseColor(mauNenIcon));
        android.widget.LinearLayout.LayoutParams iconParams = new android.widget.LinearLayout.LayoutParams(dpToPx(48), dpToPx(48));
        iconParams.setMarginEnd(dpToPx(16));
        iconWrapper.setLayoutParams(iconParams);

        android.widget.ImageView icon = new android.widget.ImageView(this);
        icon.setImageResource(iconRes);
        icon.setColorFilter(android.graphics.Color.parseColor(mauIcon));
        icon.setPadding(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));
        iconWrapper.addView(icon);
        inner.addView(iconWrapper);

        // Cột chữ
        android.widget.LinearLayout textCol = new android.widget.LinearLayout(this);
        textCol.setOrientation(android.widget.LinearLayout.VERTICAL);
        textCol.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        TextView tvTitle = new TextView(this);
        tvTitle.setText(tieuDe);
        tvTitle.setTextSize(16);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.parseColor("#333333"));
        textCol.addView(tvTitle);

        TextView tvDesc = new TextView(this);
        tvDesc.setText(moTa);
        tvDesc.setTextSize(13);
        tvDesc.setTextColor(android.graphics.Color.parseColor("#888888"));
        tvDesc.setPadding(0, dpToPx(4), 0, 0);
        textCol.addView(tvDesc);

        inner.addView(textCol);

        // Mũi tên điều hướng bên phải
        TextView tvArrow = new TextView(this);
        tvArrow.setText("›");
        tvArrow.setTextSize(28);
        tvArrow.setTextColor(android.graphics.Color.parseColor("#CCCCCC"));
        inner.addView(tvArrow);

        card.addView(inner);
        return card;
    }

    // ==========================================
    // 4. NHỮNG CỘT MỐC (GAMIFICATION)
    // ==========================================
    private void hienThiNhungCotMoc() {
        com.google.android.material.bottomsheet.BottomSheetDialog dialog = taoBottomSheetDialogChung("Thành tựu & Cột mốc");

        android.widget.LinearLayout rootLayout = new android.widget.LinearLayout(this);
        rootLayout.setOrientation(android.widget.LinearLayout.VERTICAL);

        CardView cvStreak = new CardView(this);
        cvStreak.setRadius(dpToPx(16));
        cvStreak.setCardElevation(0);
        cvStreak.setCardBackgroundColor(android.graphics.Color.parseColor("#FFF3E0"));
        android.widget.LinearLayout.LayoutParams streakParams = new android.widget.LinearLayout.LayoutParams(
                android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        streakParams.bottomMargin = dpToPx(16);
        cvStreak.setLayoutParams(streakParams);

        android.widget.LinearLayout streakLayout = new android.widget.LinearLayout(this);
        streakLayout.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        streakLayout.setPadding(dpToPx(20), dpToPx(20), dpToPx(20), dpToPx(20));
        streakLayout.setGravity(android.view.Gravity.CENTER_VERTICAL);

        TextView tvFlame = new TextView(this);
        tvFlame.setText("🔥");
        tvFlame.setTextSize(40);
        streakLayout.addView(tvFlame);

        android.widget.LinearLayout streakTextLayout = new android.widget.LinearLayout(this);
        streakTextLayout.setOrientation(android.widget.LinearLayout.VERTICAL);
        streakTextLayout.setPadding(dpToPx(16), 0, 0, 0);

        TextView tvStreakNum = new TextView(this);
        tvStreakNum.setText("3 Ngày Liên Tiếp");
        tvStreakNum.setTextSize(18);
        tvStreakNum.setTypeface(null, android.graphics.Typeface.BOLD);
        tvStreakNum.setTextColor(android.graphics.Color.parseColor("#E65100"));
        streakTextLayout.addView(tvStreakNum);

        TextView tvStreakDesc = new TextView(this);
        tvStreakDesc.setText("Tuyệt vời! Bạn đang duy trì thói quen rất tốt.");
        tvStreakDesc.setTextSize(13);
        tvStreakDesc.setTextColor(android.graphics.Color.parseColor("#F57C00"));
        streakTextLayout.addView(tvStreakDesc);

        streakLayout.addView(streakTextLayout);
        cvStreak.addView(streakLayout);
        rootLayout.addView(cvStreak);

        TextView tvCalTitle = new TextView(this);
        tvCalTitle.setText("Hoạt động tháng này");
        tvCalTitle.setTextSize(16);
        tvCalTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvCalTitle.setTextColor(android.graphics.Color.BLACK);
        tvCalTitle.setPadding(0, dpToPx(8), 0, dpToPx(12));
        rootLayout.addView(tvCalTitle);

        rootLayout.addView(taoLichHoatDongMock());

        TextView tvAchTitle = new TextView(this);
        tvAchTitle.setText("Huy hiệu của bạn");
        tvAchTitle.setTextSize(16);
        tvAchTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvAchTitle.setTextColor(android.graphics.Color.BLACK);
        tvAchTitle.setPadding(0, dpToPx(20), 0, dpToPx(12));
        rootLayout.addView(tvAchTitle);

        android.widget.LinearLayout row1 = new android.widget.LinearLayout(this);
        row1.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        row1.addView(taoOThanhTuu("👑 Chuỗi dài nhất", "Kỷ lục: 12 ngày", true, "#E8F5E9", "#2E7D32"));
        row1.addView(taoOThanhTuu("⭐ Tuần hoàn hảo", "Full 7 ngày", true, "#FFF8E1", "#F57F17"));
        rootLayout.addView(row1);

        android.widget.LinearLayout row2 = new android.widget.LinearLayout(this);
        row2.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        row2.addView(taoOThanhTuu("🦉 Cú đêm", "Nhập sau 22h", true, "#EDE7F6", "#4527A0"));
        row2.addView(taoOThanhTuu("🏆 Tháng hoàng kim", "Full 30 ngày", false, "#F5F5F5", "#9E9E9E"));
        rootLayout.addView(row2);

        hoanThienBottomSheet(dialog, rootLayout);
    }

    private CardView taoLichHoatDongMock() {
        CardView cardCal = new CardView(this);
        cardCal.setRadius(dpToPx(12));
        cardCal.setCardElevation(0);
        cardCal.setCardBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"));

        android.widget.LinearLayout calContainer = new android.widget.LinearLayout(this);
        calContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
        calContainer.setPadding(dpToPx(12), dpToPx(12), dpToPx(12), dpToPx(12));

        android.widget.LinearLayout headerRow = new android.widget.LinearLayout(this);
        headerRow.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        headerRow.setWeightSum(7);
        String[] daysOfWeek = {"T2", "T3", "T4", "T5", "T6", "T7", "CN"};
        for (String d : daysOfWeek) {
            TextView tv = new TextView(this);
            tv.setText(d);
            tv.setTextSize(12);
            tv.setTextColor(android.graphics.Color.parseColor("#888888"));
            tv.setGravity(android.view.Gravity.CENTER);
            tv.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));
            headerRow.addView(tv);
        }
        calContainer.addView(headerRow);

        Calendar cal = Calendar.getInstance();
        int today = cal.get(Calendar.DAY_OF_MONTH);
        int maxDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

        cal.set(Calendar.DAY_OF_MONTH, 1);
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        int emptySlots = (firstDayOfWeek == Calendar.SUNDAY) ? 6 : firstDayOfWeek - 2;

        int currentDay = 1;
        for (int row = 0; row < 6; row++) {
            android.widget.LinearLayout dayRow = new android.widget.LinearLayout(this);
            dayRow.setOrientation(android.widget.LinearLayout.HORIZONTAL);
            dayRow.setWeightSum(7);
            dayRow.setPadding(0, dpToPx(8), 0, 0);

            for (int col = 0; col < 7; col++) {
                TextView tvDay = new TextView(this);
                tvDay.setGravity(android.view.Gravity.CENTER);
                tvDay.setTextSize(14);
                android.widget.LinearLayout.LayoutParams params = new android.widget.LinearLayout.LayoutParams(0, dpToPx(32), 1.0f);
                params.setMargins(dpToPx(2), 0, dpToPx(2), 0);
                tvDay.setLayoutParams(params);

                if (row == 0 && col < emptySlots) {
                    tvDay.setText("");
                } else if (currentDay <= maxDays) {
                    tvDay.setText(String.valueOf(currentDay));

                    if (currentDay == today || currentDay == today - 1 || currentDay == today - 2) {
                        tvDay.setBackgroundResource(android.R.drawable.btn_default_small);
                        tvDay.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#FF9800")));
                        tvDay.setTextColor(android.graphics.Color.WHITE);
                        tvDay.setTypeface(null, android.graphics.Typeface.BOLD);
                    } else if (currentDay > today) {
                        tvDay.setTextColor(android.graphics.Color.parseColor("#CCCCCC"));
                    } else {
                        tvDay.setTextColor(android.graphics.Color.parseColor("#333333"));
                    }
                    currentDay++;
                }
                dayRow.addView(tvDay);
            }
            calContainer.addView(dayRow);
            if (currentDay > maxDays) break;
        }

        cardCal.addView(calContainer);
        return cardCal;
    }

    private CardView taoOThanhTuu(String tieuDe, String moTa, boolean daDatDuoc, String mauNen, String mauChu) {
        CardView card = new CardView(this);
        android.widget.LinearLayout.LayoutParams cardParams = new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        cardParams.setMargins(dpToPx(4), dpToPx(4), dpToPx(4), dpToPx(4));
        card.setLayoutParams(cardParams);
        card.setRadius(dpToPx(12));
        card.setCardElevation(0);
        card.setCardBackgroundColor(android.graphics.Color.parseColor(daDatDuoc ? mauNen : "#F5F5F5"));

        android.widget.LinearLayout inner = new android.widget.LinearLayout(this);
        inner.setOrientation(android.widget.LinearLayout.VERTICAL);
        inner.setPadding(dpToPx(12), dpToPx(16), dpToPx(12), dpToPx(16));
        inner.setGravity(android.view.Gravity.CENTER);

        TextView tvTitle = new TextView(this);
        tvTitle.setText(tieuDe);
        tvTitle.setTextSize(13);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.parseColor(daDatDuoc ? mauChu : "#9E9E9E"));
        inner.addView(tvTitle);

        TextView tvDesc = new TextView(this);
        tvDesc.setText(moTa);
        tvDesc.setTextSize(11);
        tvDesc.setTextColor(android.graphics.Color.parseColor(daDatDuoc ? mauChu : "#BDBDBD"));
        tvDesc.setPadding(0, dpToPx(4), 0, 0);
        inner.addView(tvDesc);

        card.addView(inner);
        return card;
    }

    // ==========================================
    // 5. CÁC HÀM CŨ (MENU THỜI GIAN) GIỮ NGUYÊN
    // ==========================================

    private void hienThiMenuLoaiThoiGian() {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = taoBottomSheetDialogChung("Chọn thời gian");
        android.widget.LinearLayout root = new android.widget.LinearLayout(this);
        root.setOrientation(android.widget.LinearLayout.VERTICAL);

        android.widget.LinearLayout row1 = new android.widget.LinearLayout(this);
        row1.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        row1.setWeightSum(3);
        row1.addView(taoOChonThoiGian("Ngày", android.R.drawable.ic_menu_agenda, "#00BCD4", taoSuKienChon("Ngày", bottomSheetDialog)));
        row1.addView(taoOChonThoiGian("Tuần", android.R.drawable.ic_menu_recent_history, "#4CAF50", taoSuKienChon("Tuần", bottomSheetDialog)));
        row1.addView(taoOChonThoiGian("Tháng", android.R.drawable.ic_menu_myplaces, "#FF9800", taoSuKienChon("Tháng", bottomSheetDialog)));
        root.addView(row1);

        android.widget.LinearLayout row2 = new android.widget.LinearLayout(this);
        row2.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        row2.setWeightSum(3);
        row2.addView(taoOChonThoiGian("Năm", android.R.drawable.ic_menu_sort_by_size, "#9C27B0", taoSuKienChon("Năm", bottomSheetDialog)));
        row2.addView(taoOChonThoiGian("Tất cả", android.R.drawable.ic_menu_gallery, "#607D8B", taoSuKienChon("Mọi thời gian", bottomSheetDialog)));
        row2.addView(taoOChonThoiGian("Tùy chỉnh", android.R.drawable.ic_menu_edit, "#FF4B4B", taoSuKienChon("Tùy chỉnh", bottomSheetDialog)));
        root.addView(row2);

        hoanThienBottomSheet(bottomSheetDialog, root);
    }

    private View.OnClickListener taoSuKienChon(String option, com.google.android.material.bottomsheet.BottomSheetDialog dialog) {
        return v -> {
            cheDoThoiGian = option;
            tvLoaiThoiGian.setText(cheDoThoiGian + " ▼");
            if (cheDoThoiGian.equals("Mọi thời gian")) {
                cvChonNgayThang.setVisibility(View.GONE);
            } else {
                cvChonNgayThang.setVisibility(View.VISIBLE);
                capNhatTextThoiGianMacDinh();
                if(cheDoThoiGian.equals("Tùy chỉnh")) chonTuyChinh();
            }
            dialog.dismiss();
        };
    }

    private void capNhatTextThoiGianMacDinh() {
        Calendar c = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        switch (cheDoThoiGian) {
            case "Ngày":
                tvChonNgayThang.setText("Hôm nay, " + sdf.format(c.getTime()) + " ▼");
                break;
            case "Tuần":
                SimpleDateFormat sdfDay = new SimpleDateFormat("dd/MM", Locale.getDefault());
                Calendar calWeek = Calendar.getInstance();
                calWeek.setFirstDayOfWeek(Calendar.MONDAY);
                calWeek.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
                String startWeek = sdfDay.format(calWeek.getTime());
                calWeek.add(Calendar.DAY_OF_WEEK, 6);
                String endWeek = sdfDay.format(calWeek.getTime());
                tvChonNgayThang.setText(startWeek + " - " + endWeek + " ▼");
                break;
            case "Tháng":
                tvChonNgayThang.setText("tháng " + (c.get(Calendar.MONTH) + 1) + " năm " + c.get(Calendar.YEAR) + " ▼");
                break;
            case "Năm":
                tvChonNgayThang.setText("Năm " + c.get(Calendar.YEAR) + " ▼");
                break;
            case "Tùy chỉnh":
                tvChonNgayThang.setText("Chưa chọn phạm vi ▼");
                break;
        }
    }

    private void xuLyChonThoiGianChiTiet() {
        switch (cheDoThoiGian) {
            case "Ngày": chonNgayTrenLich(); break;
            case "Tuần": chonTuan(); break;
            case "Tháng": chonThang(); break;
            case "Năm": chonNam(); break;
            case "Tùy chỉnh": chonTuyChinh(); break;
        }
    }

    private void chonNgayTrenLich() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            tvChonNgayThang.setText("Ngày " + dayOfMonth + "/" + (month + 1) + "/" + year + " ▼");
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void chonTuan() {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = taoBottomSheetDialogChung("Chọn tuần");
        android.widget.LinearLayout listContainer = new android.widget.LinearLayout(this);
        listContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
        String textHienTai = tvChonNgayThang.getText().toString().replace(" ▼", "");
        SimpleDateFormat sdfDay = new SimpleDateFormat("dd/MM", Locale.getDefault());
        SimpleDateFormat sdfYear = new SimpleDateFormat("yyyy", Locale.getDefault());
        Calendar cal = Calendar.getInstance();
        cal.setFirstDayOfWeek(Calendar.MONDAY);
        cal.add(Calendar.WEEK_OF_YEAR, -3);
        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);

        for (int i = 0; i < 5; i++) {
            String ngayBatDau = sdfDay.format(cal.getTime());
            String nam = sdfYear.format(cal.getTime());
            cal.add(Calendar.DAY_OF_WEEK, 6);
            String chuoiHienThi = ngayBatDau + " - " + sdfDay.format(cal.getTime());
            boolean isSelected = textHienTai.equals(chuoiHienThi);
            View.OnClickListener listener = v -> {
                tvChonNgayThang.setText(chuoiHienThi + " ▼");
                bottomSheetDialog.dismiss();
            };
            listContainer.addView(taoOThoiGianChiTiet(chuoiHienThi, "Năm " + nam, android.R.drawable.ic_menu_recent_history, isSelected, listener));
            cal.add(Calendar.DAY_OF_WEEK, 1);
        }
        hoanThienBottomSheet(bottomSheetDialog, listContainer);
    }

    private void chonThang() {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = taoBottomSheetDialogChung("Chọn tháng");
        android.widget.LinearLayout listContainer = new android.widget.LinearLayout(this);
        listContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
        String textHienTai = tvChonNgayThang.getText().toString().replace(" ▼", "");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, -2);

        for (int i = 0; i < 5; i++) {
            int thang = cal.get(Calendar.MONTH) + 1;
            int nam = cal.get(Calendar.YEAR);
            String chuoiHienThi = "tháng " + thang + " năm " + nam;
            boolean isSelected = textHienTai.equals(chuoiHienThi);
            View.OnClickListener listener = v -> {
                tvChonNgayThang.setText(chuoiHienThi + " ▼");
                bottomSheetDialog.dismiss();
            };
            listContainer.addView(taoOThoiGianChiTiet("Tháng " + thang, "Năm " + nam, android.R.drawable.ic_menu_myplaces, isSelected, listener));
            cal.add(Calendar.MONTH, 1);
        }
        hoanThienBottomSheet(bottomSheetDialog, listContainer);
    }

    private void chonNam() {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = taoBottomSheetDialogChung("Chọn năm");
        android.widget.LinearLayout listContainer = new android.widget.LinearLayout(this);
        listContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
        String textHienTai = tvChonNgayThang.getText().toString().replace(" ▼", "");
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.YEAR, -2);

        for (int i = 0; i < 5; i++) {
            String chuoiHienThi = "Năm " + cal.get(Calendar.YEAR);
            boolean isSelected = textHienTai.equals(chuoiHienThi);
            View.OnClickListener listener = v -> {
                tvChonNgayThang.setText(chuoiHienThi + " ▼");
                bottomSheetDialog.dismiss();
            };
            listContainer.addView(taoOThoiGianChiTiet(chuoiHienThi, "", android.R.drawable.ic_menu_sort_by_size, isSelected, listener));
            cal.add(Calendar.YEAR, 1);
        }
        hoanThienBottomSheet(bottomSheetDialog, listContainer);
    }

    private void chonTuyChinh() {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = taoBottomSheetDialogChung("Tùy chỉnh thời gian");
        android.widget.LinearLayout listContainer = new android.widget.LinearLayout(this);
        listContainer.setOrientation(android.widget.LinearLayout.VERTICAL);

        String textHienTai = tvChonNgayThang.getText().toString().replace(" ▼", "");
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        Calendar cal = Calendar.getInstance();
        String today = sdf.format(cal.getTime());

        cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
        String tuanNayStart = sdf.format(cal.getTime());
        cal.add(Calendar.DAY_OF_WEEK, 6);
        String subTuanNay = tuanNayStart + " - " + sdf.format(cal.getTime());

        cal = Calendar.getInstance();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        String thangNayStart = sdf.format(cal.getTime());
        cal.add(Calendar.MONTH, 1);
        cal.add(Calendar.DAY_OF_MONTH, -1);
        String subThangNay = thangNayStart + " - " + sdf.format(cal.getTime());

        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -30);
        String sub30Ngay = sdf.format(cal.getTime()) + " - " + today;

        cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_YEAR, -90);
        String sub90Ngay = sdf.format(cal.getTime()) + " - " + today;

        String[] titles = {"Tuần này", "Tháng này", "30 ngày trước", "90 ngày trước", "Chọn khoảng ngày..."};
        String[] subtitles = {subTuanNay, subThangNay, sub30Ngay, sub90Ngay, "Mở lịch tự do"};
        int[] icons = { android.R.drawable.ic_menu_agenda, android.R.drawable.ic_menu_myplaces, android.R.drawable.ic_menu_recent_history, android.R.drawable.ic_menu_recent_history, android.R.drawable.ic_menu_edit };

        for (int i = 0; i < titles.length; i++) {
            String title = titles[i];
            String subtitle = subtitles[i];
            boolean isSelected = textHienTai.equals(title);
            if (i == 4 && textHienTai.contains("→")) {
                isSelected = true; subtitle = textHienTai;
            }
            View.OnClickListener listener = v -> {
                bottomSheetDialog.dismiss();
                if (title.equals("Chọn khoảng ngày...")) moTrinhChonKhoangNgay();
                else tvChonNgayThang.setText(title + " ▼");
            };
            listContainer.addView(taoOThoiGianChiTiet(title, subtitle, icons[i], isSelected, listener));
        }
        hoanThienBottomSheet(bottomSheetDialog, listContainer);
    }

    private void moTrinhChonKhoangNgay() {
        MaterialDatePicker.Builder<Pair<Long, Long>> builder = MaterialDatePicker.Builder.dateRangePicker();
        builder.setTitleText("CHỌN PHẠM VI THỜI GIAN");
        MaterialDatePicker<Pair<Long, Long>> datePicker = builder.build();
        datePicker.addOnPositiveButtonClickListener(selection -> {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
            tvChonNgayThang.setText(sdf.format(selection.first) + " → " + sdf.format(selection.second) + " ▼");
        });
        datePicker.show(getSupportFragmentManager(), "DATE_PICKER");
    }

    private void hienThiChiTietThayDoiRong() {
        new AlertDialog.Builder(this)
                .setTitle("Chi tiết Thay đổi ròng")
                .setMessage("🔹 Thu nhập: 0 đ\n🔸 Chi phí: 0 đ\n-----------------------\n💰 Tổng cộng: 0 đ")
                .setPositiveButton("Đóng", (dialog, which) -> dialog.dismiss())
                .show();
    }

    // ==========================================
    // 6. CÁC HÀM HỖ TRỢ ĐÚC GIAO DIỆN BẰNG JAVA
    // ==========================================
    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    private com.google.android.material.bottomsheet.BottomSheetDialog taoBottomSheetDialogChung(String titleText) {
        com.google.android.material.bottomsheet.BottomSheetDialog dialog = new com.google.android.material.bottomsheet.BottomSheetDialog(this);
        android.widget.LinearLayout container = new android.widget.LinearLayout(this);
        container.setOrientation(android.widget.LinearLayout.VERTICAL);
        container.setBackgroundColor(android.graphics.Color.WHITE);
        container.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(24));
        container.setId(View.generateViewId());

        View handle = new View(this);
        handle.setBackgroundColor(android.graphics.Color.parseColor("#E0E0E0"));
        android.widget.LinearLayout.LayoutParams handleParams = new android.widget.LinearLayout.LayoutParams(dpToPx(40), dpToPx(5));
        handleParams.gravity = android.view.Gravity.CENTER_HORIZONTAL;
        handleParams.bottomMargin = dpToPx(16);
        container.addView(handle, handleParams);

        TextView tvTitle = new TextView(this);
        tvTitle.setText(titleText);
        tvTitle.setTextSize(18);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(android.graphics.Color.BLACK);
        tvTitle.setGravity(android.view.Gravity.CENTER);
        android.widget.LinearLayout.LayoutParams titleParams = new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        titleParams.bottomMargin = dpToPx(16);
        container.addView(tvTitle, titleParams);

        dialog.setContentView(container);
        return dialog;
    }

    private void hoanThienBottomSheet(com.google.android.material.bottomsheet.BottomSheetDialog dialog, android.view.View content) {
        android.widget.ScrollView scrollView = new android.widget.ScrollView(this);
        scrollView.addView(content);
        dialog.setContentView(scrollView);
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.show();
    }

    private CardView taoOChonThoiGian(String tieuDe, int iconRes, String maMauHex, View.OnClickListener listener) {
        CardView card = new CardView(this);
        android.widget.LinearLayout.LayoutParams cardParams = new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f);
        cardParams.setMargins(dpToPx(6), dpToPx(6), dpToPx(6), dpToPx(6));
        card.setLayoutParams(cardParams);
        card.setRadius(dpToPx(16));
        card.setCardElevation(0);
        card.setCardBackgroundColor(android.graphics.Color.parseColor("#F8F9FA"));

        android.util.TypedValue outValue = new android.util.TypedValue();
        getTheme().resolveAttribute(android.R.attr.selectableItemBackground, outValue, true);
        card.setForeground(getDrawable(outValue.resourceId));
        card.setClickable(true);
        card.setOnClickListener(listener);

        android.widget.LinearLayout innerLayout = new android.widget.LinearLayout(this);
        innerLayout.setOrientation(android.widget.LinearLayout.VERTICAL);
        innerLayout.setGravity(android.view.Gravity.CENTER);
        innerLayout.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));

        android.widget.ImageView icon = new android.widget.ImageView(this);
        icon.setImageResource(iconRes);
        icon.setColorFilter(android.graphics.Color.parseColor(maMauHex));
        innerLayout.addView(icon, new android.widget.LinearLayout.LayoutParams(dpToPx(28), dpToPx(28)));

        TextView text = new TextView(this);
        text.setText(tieuDe);
        text.setTextSize(14);
        text.setTypeface(null, android.graphics.Typeface.BOLD);
        text.setTextColor(android.graphics.Color.parseColor("#333333"));
        android.widget.LinearLayout.LayoutParams textParams = new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        textParams.topMargin = dpToPx(8);
        innerLayout.addView(text, textParams);

        card.addView(innerLayout);
        return card;
    }

    private CardView taoOThoiGianChiTiet(String tieuDeChinh, String tieuDePhu, int iconRes, boolean isSelected, View.OnClickListener listener) {
        CardView card = new CardView(this);
        android.widget.LinearLayout.LayoutParams cardParams = new android.widget.LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT);
        cardParams.setMargins(0, 0, 0, dpToPx(8));
        card.setLayoutParams(cardParams);
        card.setRadius(dpToPx(12));
        card.setCardElevation(0);

        card.setCardBackgroundColor(android.graphics.Color.parseColor(isSelected ? "#E0F7FA" : "#F8F9FA"));

        android.util.TypedValue outValue = new android.util.TypedValue();
        getTheme().resolveAttribute(android.R.attr.selectableItemBackground, outValue, true);
        card.setForeground(getDrawable(outValue.resourceId));
        card.setClickable(true);
        card.setOnClickListener(listener);

        android.widget.LinearLayout inner = new android.widget.LinearLayout(this);
        inner.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        inner.setPadding(dpToPx(16), dpToPx(12), dpToPx(16), dpToPx(12));
        inner.setGravity(android.view.Gravity.CENTER_VERTICAL);

        android.widget.LinearLayout leftCol = new android.widget.LinearLayout(this);
        leftCol.setOrientation(android.widget.LinearLayout.VERTICAL);
        leftCol.setLayoutParams(new android.widget.LinearLayout.LayoutParams(0, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT, 1.0f));

        android.widget.LinearLayout titleRow = new android.widget.LinearLayout(this);
        titleRow.setOrientation(android.widget.LinearLayout.HORIZONTAL);
        titleRow.setGravity(android.view.Gravity.CENTER_VERTICAL);

        android.widget.ImageView icon = new android.widget.ImageView(this);
        icon.setImageResource(iconRes);
        icon.setColorFilter(android.graphics.Color.parseColor(isSelected ? "#00BCD4" : "#888888"));
        titleRow.addView(icon, new android.widget.LinearLayout.LayoutParams(dpToPx(18), dpToPx(18)));

        TextView tvChinh = new TextView(this);
        tvChinh.setText("  " + tieuDeChinh);
        tvChinh.setTextSize(16);
        tvChinh.setTypeface(null, android.graphics.Typeface.BOLD);
        tvChinh.setTextColor(android.graphics.Color.parseColor(isSelected ? "#00BCD4" : "#333333"));
        titleRow.addView(tvChinh);
        leftCol.addView(titleRow);

        if (tieuDePhu != null && !tieuDePhu.isEmpty()) {
            TextView tvPhu = new TextView(this);
            tvPhu.setText(tieuDePhu);
            tvPhu.setTextSize(13);
            tvPhu.setTextColor(android.graphics.Color.parseColor("#888888"));
            tvPhu.setPadding(dpToPx(24), dpToPx(2), 0, 0);
            leftCol.addView(tvPhu);
        }
        inner.addView(leftCol);

        if (isSelected) {
            TextView tvCheck = new TextView(this);
            tvCheck.setText("✔");
            tvCheck.setTextSize(20);
            tvCheck.setTypeface(null, android.graphics.Typeface.BOLD);
            tvCheck.setTextColor(android.graphics.Color.parseColor("#00BCD4"));
            inner.addView(tvCheck);
        }
        card.addView(inner);
        return card;
    }
}