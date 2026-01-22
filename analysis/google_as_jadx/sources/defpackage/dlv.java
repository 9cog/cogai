package defpackage;

import android.text.TextPaint;
import android.widget.TextView;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: dlv  reason: default package */
/* loaded from: classes.dex */
public final class dlv {
    private static final double[] a = {8.12d, 1.49d, 2.71d, 4.32d, 12.02d, 2.3d, 2.03d, 5.92d, 7.31d, 0.1d, 0.69d, 3.98d, 2.61d, 6.95d, 7.68d, 1.82d, 0.11d, 6.02d, 6.28d, 9.1d, 2.88d, 1.11d, 2.09d, 0.17d, 2.11d, 0.07d};

    public static int a(TextView textView, int i) {
        TextPaint paint = textView.getPaint();
        Objects.requireNonNull(paint);
        int i2 = 0;
        double d = 0.0d;
        while (i2 < 26) {
            int i3 = i2 + 1;
            d += paint.measureText("abcdefghijklmnopqrstuvwxyz", i2, i3) * a[i2];
            i2 = i3;
        }
        return (int) Math.ceil((d / 100.0d) * i);
    }
}
