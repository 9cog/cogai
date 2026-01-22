package defpackage;

import android.net.Uri;
/* compiled from: PG */
/* renamed from: aov  reason: default package */
/* loaded from: classes.dex */
public final class aov {
    public final Uri a;
    public final boolean b;

    public aov(Uri uri, boolean z) {
        ogo.e(uri, "uri");
        this.a = uri;
        this.b = z;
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
        ogo.c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        aov aovVar = (aov) obj;
        if (ogo.i(this.a, aovVar.a) && this.b == aovVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + a.g(this.b);
    }
}
