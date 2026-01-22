package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: occ  reason: default package */
/* loaded from: classes.dex */
public final class occ implements Serializable {
    public final Throwable a;

    public occ(Throwable th) {
        ogo.e(th, "exception");
        this.a = th;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof occ) && ogo.i(this.a, ((occ) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.a + ")";
    }
}
