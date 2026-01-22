package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: ama  reason: default package */
/* loaded from: classes.dex */
public final class ama {
    public static final ama a = new ama(0, 0, 0, 0);
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public ama(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        if (i > i3) {
            throw new IllegalArgumentException("Left must be less than or equal to right, left: " + i + ", right: " + i3);
        } else if (i2 <= i4) {
        } else {
            throw new IllegalArgumentException("top must be less than or equal to bottom, top: " + i2 + ", bottom: " + i4);
        }
    }

    public final int a() {
        return this.e - this.c;
    }

    public final int b() {
        return this.d - this.b;
    }

    public final Rect c() {
        return new Rect(this.b, this.c, this.d, this.e);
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
        ogo.c(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        ama amaVar = (ama) obj;
        if (this.b == amaVar.b && this.c == amaVar.c && this.d == amaVar.d && this.e == amaVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    public final String toString() {
        return "ama { [" + this.b + ',' + this.c + ',' + this.d + ',' + this.e + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ama(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        ogo.e(rect, "rect");
    }
}
