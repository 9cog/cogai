package defpackage;
/* compiled from: PG */
/* renamed from: ing  reason: default package */
/* loaded from: classes.dex */
public final class ing {
    public final long a;
    public final String b;

    private ing(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public static ing a(long j, String str) {
        iln.f(str);
        ina.s("compressedSize", j);
        return new ing(j, str);
    }

    public static ing b(ino inoVar) {
        return a(inoVar.c(), inoVar.k());
    }

    public static ing c() {
        return a(0L, null);
    }
}
