package defpackage;
/* compiled from: PG */
/* renamed from: apw  reason: default package */
/* loaded from: classes.dex */
public final class apw extends yf {
    private final Throwable a;

    public apw(Throwable th) {
        this.a = th;
    }

    public final String toString() {
        return "FAILURE (" + this.a.getMessage() + ")";
    }
}
