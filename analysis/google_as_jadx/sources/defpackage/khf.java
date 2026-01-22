package defpackage;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
/* compiled from: PG */
/* renamed from: khf  reason: default package */
/* loaded from: classes.dex */
public final class khf {
    public static final TimeInterpolator a = new LinearInterpolator();
    public static final TimeInterpolator b = new aaj();
    public static final TimeInterpolator c = new aai();
    public static final TimeInterpolator d = new aak();
    public static final TimeInterpolator e = new DecelerateInterpolator();

    public static float a(float f, float f2, float f3, float f4, float f5) {
        if (f5 <= f3) {
            return f;
        }
        if (f5 >= f4) {
            return f2;
        }
        return f + (((f5 - f3) / (f4 - f3)) * (f2 - f));
    }
}
