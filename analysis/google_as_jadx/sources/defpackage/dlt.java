package defpackage;

import android.content.Context;
import android.view.animation.PathInterpolator;
/* compiled from: PG */
/* renamed from: dlt  reason: default package */
/* loaded from: classes.dex */
public final class dlt {
    public static final lph a = flc.a;
    public final float b;
    public PathInterpolator d;
    public final ndp g = new ndp();
    public float e = -1.0f;
    public float f = -1.0f;
    public final float c = a(0.35f, 0.68f, 0.0f);

    public dlt(Context context) {
        this.b = context.getResources().getDisplayMetrics().density * 250.0f;
    }

    public static float a(float f, float f2, float f3) {
        return (f * (1.0f - f3)) + (f2 * f3);
    }
}
