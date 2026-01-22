package defpackage;
/* compiled from: PG */
/* renamed from: chx  reason: default package */
/* loaded from: classes.dex */
public final class chx {
    public int a;
    private final int b;

    public chx(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "LimitedCounter: maxValue should not be negative.");
        hgz.ab(true, "LimitedCounter: initialValue should not be negative.");
        hgz.ab(z, "LimitedCounter: initialValue should not be bigger than maxValue.");
        this.b = i;
        this.a = 0;
    }

    public final void a() {
        this.a = Math.max(this.a - 1, 0);
    }

    public final void b() {
        this.a = Math.min(this.a + 1, this.b);
    }

    public final void c() {
        this.a = this.b;
    }

    public final void d() {
        this.a = 0;
    }

    public final boolean e() {
        if (this.a == this.b) {
            return true;
        }
        return false;
    }
}
