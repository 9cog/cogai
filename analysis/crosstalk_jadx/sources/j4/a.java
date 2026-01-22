package j4;

import android.content.Context;
import android.graphics.Color;
import o4.b;
/* loaded from: classes.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f10928f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f10929a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10930b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10931c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10932d;

    /* renamed from: e  reason: collision with root package name */
    private final float f10933e;

    public a(Context context) {
        this(b.b(context, x3.b.elevationOverlayEnabled, false), g4.a.b(context, x3.b.elevationOverlayColor, 0), g4.a.b(context, x3.b.elevationOverlayAccentColor, 0), g4.a.b(context, x3.b.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    public a(boolean z9, int i10, int i11, int i12, float f10) {
        this.f10929a = z9;
        this.f10930b = i10;
        this.f10931c = i11;
        this.f10932d = i12;
        this.f10933e = f10;
    }

    private boolean e(int i10) {
        return androidx.core.graphics.a.k(i10, 255) == this.f10932d;
    }

    public float a(float f10) {
        float f11 = this.f10933e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float a10 = a(f10);
        int alpha = Color.alpha(i10);
        int k10 = g4.a.k(androidx.core.graphics.a.k(i10, 255), this.f10930b, a10);
        if (a10 > 0.0f && (i11 = this.f10931c) != 0) {
            k10 = g4.a.j(k10, androidx.core.graphics.a.k(i11, f10928f));
        }
        return androidx.core.graphics.a.k(k10, alpha);
    }

    public int c(int i10, float f10) {
        return (this.f10929a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f10929a;
    }
}
