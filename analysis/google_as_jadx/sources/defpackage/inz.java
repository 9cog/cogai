package defpackage;
/* compiled from: PG */
/* renamed from: inz  reason: default package */
/* loaded from: classes.dex */
public final class inz extends iog {
    public final inc a;
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final String f;
    public final int g;
    private final ily h;
    private volatile transient String i;

    public inz(ily ilyVar, inc incVar, long j, int i, int i2, long j2, String str, int i3) {
        this.h = ilyVar;
        this.a = incVar;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = str;
        this.g = i3;
    }

    @Override // defpackage.iog
    public final int a() {
        return this.c;
    }

    @Override // defpackage.iog
    public final int b() {
        return this.d;
    }

    @Override // defpackage.iog
    public final int c() {
        return this.g;
    }

    @Override // defpackage.iog
    public final long d() {
        return this.e;
    }

    @Override // defpackage.iog
    public final long e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        inc incVar;
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof iog) {
            iog iogVar = (iog) obj;
            if (this.h.equals(iogVar.f()) && ((incVar = this.a) != null ? incVar.equals(iogVar.g()) : iogVar.g() == null) && this.b == iogVar.e() && this.c == iogVar.a() && this.d == iogVar.b() && this.e == iogVar.d() && ((str = this.f) != null ? str.equals(iogVar.h()) : iogVar.h() == null) && this.g == iogVar.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.iog
    public final ily f() {
        return this.h;
    }

    @Override // defpackage.iog
    public final inc g() {
        return this.a;
    }

    @Override // defpackage.iog
    public final String h() {
        return this.f;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.h.hashCode() ^ 1000003;
        inc incVar = this.a;
        int i = 0;
        if (incVar == null) {
            hashCode = 0;
        } else {
            hashCode = incVar.hashCode();
        }
        long j = this.b;
        long j2 = this.e;
        int i2 = ((((((((((hashCode2 * 1000003) ^ hashCode) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str = this.f;
        if (str != null) {
            i = str.hashCode();
        }
        return this.g ^ ((i2 ^ i) * 1000003);
    }

    @Override // defpackage.iog
    public final String toString() {
        if (this.i == null) {
            synchronized (this) {
                if (this.i == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.d();
                    kzhVar.b("name", this.h);
                    kzhVar.b("state", ina.l(this.d));
                    kzhVar.f("size", this.b);
                    kzhVar.e("priority", this.c);
                    kzhVar.b("last access", ina.e(this.e));
                    kzhVar.b("source", this.f);
                    kzhVar.e("validation failure", this.g);
                    this.i = kzhVar.toString();
                    if (this.i == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.i;
    }
}
