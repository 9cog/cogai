package defpackage;
/* compiled from: PG */
/* renamed from: ind  reason: default package */
/* loaded from: classes.dex */
public final class ind extends inh {
    public final ikz a;
    public final int b;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private volatile transient String h;

    public ind(ikz ikzVar, int i, int i2, int i3, int i4, int i5) {
        this.a = ikzVar;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.b = i5;
    }

    @Override // defpackage.inh
    public final int a() {
        return this.g;
    }

    @Override // defpackage.inh
    public final int b() {
        return this.e;
    }

    @Override // defpackage.inh
    public final int c() {
        return this.d;
    }

    @Override // defpackage.inh
    public final int d() {
        return this.f;
    }

    @Override // defpackage.inh
    public final int e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof inh) {
            inh inhVar = (inh) obj;
            if (this.a.equals(inhVar.f()) && this.d == inhVar.c() && this.e == inhVar.b() && this.f == inhVar.d() && this.g == inhVar.a() && this.b == inhVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.inh
    public final ikz f() {
        return this.a;
    }

    public final int hashCode() {
        return this.b ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ this.f) * 1000003) ^ this.g) * 1000003);
    }

    @Override // defpackage.inh
    public final String toString() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    String b = ina.b(this.d, this.e, this.f, this.g);
                    String m = ina.m(this.b);
                    String obj = this.a.toString();
                    this.h = "{" + b + ", " + m + ", p " + obj + "}";
                    if (this.h == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.h;
    }
}
