package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
/* loaded from: classes.dex */
class h extends BaseAdapter {

    /* renamed from: h  reason: collision with root package name */
    private static final int f7458h;

    /* renamed from: e  reason: collision with root package name */
    private final Calendar f7459e;

    /* renamed from: f  reason: collision with root package name */
    private final int f7460f;

    /* renamed from: g  reason: collision with root package name */
    private final int f7461g;

    static {
        f7458h = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public h() {
        Calendar k10 = u.k();
        this.f7459e = k10;
        this.f7460f = k10.getMaximum(7);
        this.f7461g = k10.getFirstDayOfWeek();
    }

    public h(int i10) {
        Calendar k10 = u.k();
        this.f7459e = k10;
        this.f7460f = k10.getMaximum(7);
        this.f7461g = i10;
    }

    private int b(int i10) {
        int i11 = i10 + this.f7461g;
        int i12 = this.f7460f;
        return i11 > i12 ? i11 - i12 : i11;
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public Integer getItem(int i10) {
        if (i10 >= this.f7460f) {
            return null;
        }
        return Integer.valueOf(b(i10));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f7460f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i10, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(x3.h.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.f7459e.set(7, b(i10));
        textView.setText(this.f7459e.getDisplayName(7, f7458h, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(x3.i.mtrl_picker_day_of_week_column_header), this.f7459e.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
