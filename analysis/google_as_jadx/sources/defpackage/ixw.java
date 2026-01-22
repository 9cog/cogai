package defpackage;
/* compiled from: PG */
/* renamed from: ixw  reason: default package */
/* loaded from: classes.dex */
public final class ixw {
    public final int a;
    public final String b;
    public final Throwable c;
    public final int d;

    public ixw(int i, int i2, String str, Throwable th) {
        this.d = i;
        this.a = i2;
        this.b = str;
        this.c = th;
    }

    public static ixw a(int i, Throwable th) {
        return new ixw(i, -1, th.getMessage(), th);
    }
}
