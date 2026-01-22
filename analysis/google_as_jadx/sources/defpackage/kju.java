package defpackage;

import android.content.Context;
import android.graphics.Color;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kju  reason: default package */
/* loaded from: classes.dex */
public final class kju {
    private static final int c = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    private final int d;
    private final int e;
    private final float f;

    public kju(Context context) {
        boolean q = knj.q(context, R.attr.elevationOverlayEnabled, false);
        int h = kjt.h(context, R.attr.elevationOverlayColor, 0);
        int h2 = kjt.h(context, R.attr.elevationOverlayAccentColor, 0);
        int h3 = kjt.h(context, R.attr.colorSurface, 0);
        float f = context.getResources().getDisplayMetrics().density;
        this.a = q;
        this.d = h;
        this.e = h2;
        this.b = h3;
        this.f = f;
    }

    public final int a(int i, float f) {
        float f2;
        float f3;
        int i2;
        if (this.a && ul.c(i, 255) == this.b) {
            if (this.f > 0.0f && f > 0.0f) {
                f3 = Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
            } else {
                f3 = 0.0f;
            }
            int alpha = Color.alpha(i);
            int i3 = kjt.i(ul.c(i, 255), this.d, f3);
            if (f3 > 0.0f && (i2 = this.e) != 0) {
                i3 = ul.b(ul.c(i2, c), i3);
            }
            return ul.c(i3, alpha);
        }
        return i;
    }
}
