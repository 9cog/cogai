package defpackage;
/* compiled from: PG */
/* renamed from: ojv  reason: default package */
/* loaded from: classes.dex */
public class ojv {
    public final Throwable b;
    public final oiz c;

    public ojv(Throwable th, boolean z) {
        this.b = th;
        this.c = new oiz(z, ojd.a);
    }

    public final boolean a() {
        return this.c.a(false, true);
    }

    public final String toString() {
        String a = okl.a(this);
        return a + "[" + this.b + "]";
    }

    public /* synthetic */ ojv(Throwable th) {
        this(th, false);
    }
}
