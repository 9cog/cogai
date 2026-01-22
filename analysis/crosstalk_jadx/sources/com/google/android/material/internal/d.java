package com.google.android.material.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import androidx.core.view.c3;
import com.google.android.libraries.barhopper.RecognitionOptions;
/* loaded from: classes.dex */
public class d {
    public static void a(Window window, boolean z9, Integer num, Integer num2) {
        boolean z10 = false;
        boolean z11 = num == null || num.intValue() == 0;
        z10 = (num2 == null || num2.intValue() == 0) ? true : true;
        if (z11 || z10) {
            int b10 = g4.a.b(window.getContext(), 16842801, -16777216);
            if (z11) {
                num = Integer.valueOf(b10);
            }
            if (z10) {
                num2 = Integer.valueOf(b10);
            }
        }
        c3.b(window, !z9);
        int c10 = c(window.getContext(), z9);
        int b11 = b(window.getContext(), z9);
        window.setStatusBarColor(c10);
        window.setNavigationBarColor(b11);
        f(window, d(c10, g4.a.i(num.intValue())));
        e(window, d(b11, g4.a.i(num2.intValue())));
    }

    @TargetApi(21)
    private static int b(Context context, boolean z9) {
        if (!z9 || Build.VERSION.SDK_INT >= 27) {
            if (z9) {
                return 0;
            }
            return g4.a.b(context, 16843858, -16777216);
        }
        return androidx.core.graphics.a.k(g4.a.b(context, 16843858, -16777216), RecognitionOptions.ITF);
    }

    @TargetApi(21)
    private static int c(Context context, boolean z9) {
        if (!z9 || Build.VERSION.SDK_INT >= 23) {
            if (z9) {
                return 0;
            }
            return g4.a.b(context, 16843857, -16777216);
        }
        return androidx.core.graphics.a.k(g4.a.b(context, 16843857, -16777216), RecognitionOptions.ITF);
    }

    private static boolean d(int i10, boolean z9) {
        return g4.a.i(i10) || (i10 == 0 && z9);
    }

    public static void e(Window window, boolean z9) {
        c3.a(window, window.getDecorView()).a(z9);
    }

    public static void f(Window window, boolean z9) {
        c3.a(window, window.getDecorView()).b(z9);
    }
}
