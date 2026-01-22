package defpackage;
/* compiled from: PG */
/* renamed from: elw  reason: default package */
/* loaded from: classes.dex */
public abstract class elw {
    public final int a;
    public final String b;

    public elw(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public abstract Object b();

    public abstract void c(eln elnVar);

    public abstract elw d(ftc ftcVar);

    public abstract void e(ftc ftcVar);

    public final String toString() {
        String simpleName = getClass().getSimpleName();
        Object b = b();
        return simpleName + "{repoId=" + this.a + ", key=" + this.b + ", value=" + b + "}";
    }
}
