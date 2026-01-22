package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, long j10, boolean z9, boolean z10, boolean z11) {
        String d10 = d(j10);
        if (z9) {
            d10 = String.format(context.getString(x3.i.mtrl_picker_today_description), d10);
        }
        return z10 ? String.format(context.getString(x3.i.mtrl_picker_start_date_description), d10) : z11 ? String.format(context.getString(x3.i.mtrl_picker_end_date_description), d10) : d10;
    }

    static String b(long j10) {
        return c(j10, Locale.getDefault());
    }

    static String c(long j10, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? u.f(locale).format(new Date(j10)) : u.e(locale).format(new Date(j10));
    }

    static String d(long j10) {
        return i(j10) ? b(j10) : g(j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(Context context, int i10) {
        return u.i().get(1) == i10 ? String.format(context.getString(x3.i.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i10)) : String.format(context.getString(x3.i.mtrl_picker_navigate_to_year_description), Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(long j10) {
        return Build.VERSION.SDK_INT >= 24 ? u.m(Locale.getDefault()).format(new Date(j10)) : DateUtils.formatDateTime(null, j10, 8228);
    }

    static String g(long j10) {
        return h(j10, Locale.getDefault());
    }

    static String h(long j10, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? u.n(locale).format(new Date(j10)) : u.e(locale).format(new Date(j10));
    }

    private static boolean i(long j10) {
        Calendar i10 = u.i();
        Calendar k10 = u.k();
        k10.setTimeInMillis(j10);
        return i10.get(1) == k10.get(1);
    }
}
