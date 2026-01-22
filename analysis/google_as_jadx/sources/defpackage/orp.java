package defpackage;
/* compiled from: PG */
/* renamed from: orp  reason: default package */
/* loaded from: classes.dex */
public final class orp {
    public static final boolean a(Object obj) {
        if (obj == oqr.a) {
            return true;
        }
        return false;
    }

    public static final oqs b(Object obj) {
        if (obj != oqr.a) {
            ogo.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (oqs) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public final boolean equals(Object obj) {
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
