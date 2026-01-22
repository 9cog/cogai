package defpackage;
/* compiled from: PG */
/* renamed from: bmi  reason: default package */
/* loaded from: classes.dex */
public final class bmi {
    public String a;
    public long b;
    public long c;
    public long d;
    public long e;
    public byte f;

    public final void a(long j) {
        this.b = j;
        this.f = (byte) (this.f | 1);
    }

    public final void b(long j) {
        this.c = j;
        this.f = (byte) (this.f | 2);
    }

    public final void c(long j) {
        this.d = j;
        this.f = (byte) (this.f | 4);
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    public final void e(long j) {
        this.e = j;
        this.f = (byte) (this.f | 8);
    }
}
