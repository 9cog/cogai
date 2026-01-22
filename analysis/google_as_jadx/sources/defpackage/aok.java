package defpackage;

import android.graphics.Rect;
/* compiled from: PG */
/* renamed from: aok  reason: default package */
/* loaded from: classes.dex */
public final class aok {
    private final ama a;
    private final aoj b;
    private final aoi c;

    public aok(ama amaVar, aoj aojVar, aoi aoiVar) {
        this.a = amaVar;
        this.b = aojVar;
        this.c = aoiVar;
        if (amaVar.b() == 0 && amaVar.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (amaVar.b != 0 && amaVar.c != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final Rect a() {
        return this.a.c();
    }

    public final aoh b() {
        ama amaVar = this.a;
        if (amaVar.b() > amaVar.a()) {
            return aoh.b;
        }
        return aoh.a;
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
        ogo.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        aok aokVar = (aok) obj;
        if (ogo.i(this.a, aokVar.a) && ogo.i(this.b, aokVar.b) && ogo.i(this.c, aokVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return "aok { " + this.a + ", type=" + this.b + ", state=" + this.c + " }";
    }
}
