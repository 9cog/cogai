package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: aom  reason: default package */
/* loaded from: classes.dex */
public final class aom {
    private final ama a;
    private final float b;

    public aom(Rect rect, float f) {
        ogo.e(rect, "bounds");
        this.a = new ama(rect);
        this.b = f;
    }

    public final Rect a() {
        return this.a.c();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ogo.i(cls2, cls)) {
            return false;
        }
        ogo.c(obj, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        aom aomVar = (aom) obj;
        if (ogo.i(this.a, aomVar.a) && this.b == aomVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }
}
