package defpackage;
/* compiled from: PG */
/* renamed from: ioa  reason: default package */
/* loaded from: classes.dex */
public final class ioa extends ioo {
    public final String a;
    public final inc b;
    public final int c;
    public final lgq d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final String k;
    public final long l;
    public volatile transient ily m;
    private volatile transient String n;
    private volatile transient String o;

    public ioa(String str, inc incVar, int i, lgq lgqVar, long j, boolean z, boolean z2, boolean z3, boolean z4, int i2, String str2, long j2) {
        if (str != null) {
            this.a = str;
            this.b = incVar;
            this.c = i;
            if (lgqVar != null) {
                this.d = lgqVar;
                this.e = j;
                this.f = z;
                this.g = z2;
                this.h = z3;
                this.i = z4;
                this.j = i2;
                if (str2 != null) {
                    this.k = str2;
                    this.l = j2;
                    return;
                }
                throw new NullPointerException("Null filePath");
            }
            throw new NullPointerException("Null urls");
        }
        throw new NullPointerException("Null id");
    }

    @Override // defpackage.ioo
    public final int a() {
        return this.c;
    }

    @Override // defpackage.ioo
    public final int b() {
        return this.j;
    }

    @Override // defpackage.ioo
    public final long c() {
        return this.e;
    }

    @Override // defpackage.ioo
    public final long d() {
        return this.l;
    }

    @Override // defpackage.ioo
    public final inc e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        inc incVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ioo) {
            ioo iooVar = (ioo) obj;
            if (this.a.equals(iooVar.h()) && ((incVar = this.b) != null ? incVar.equals(iooVar.e()) : iooVar.e() == null) && this.c == iooVar.a() && hie.T(this.d, iooVar.f()) && this.e == iooVar.c() && this.f == iooVar.l() && this.g == iooVar.j() && this.h == iooVar.k() && this.i == iooVar.i() && this.j == iooVar.b() && this.k.equals(iooVar.g()) && this.l == iooVar.d()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ioo
    public final lgq f() {
        return this.d;
    }

    @Override // defpackage.ioo
    public final String g() {
        return this.k;
    }

    @Override // defpackage.ioo
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        int hashCode;
        int i;
        int i2;
        int i3;
        int hashCode2 = this.a.hashCode() ^ 1000003;
        inc incVar = this.b;
        if (incVar == null) {
            hashCode = 0;
        } else {
            hashCode = incVar.hashCode();
        }
        long j = this.e;
        int hashCode3 = ((((((((hashCode2 * 1000003) ^ hashCode) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        int i4 = 1237;
        if (true != this.f) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i5 = (hashCode3 ^ i) * 1000003;
        if (true != this.g) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i6 = (i5 ^ i2) * 1000003;
        if (true != this.h) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i7 = (i6 ^ i3) * 1000003;
        if (true == this.i) {
            i4 = 1231;
        }
        long j2 = this.l;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((((((i7 ^ i4) * 1000003) ^ this.j) * 1000003) ^ this.k.hashCode()) * 1000003);
    }

    @Override // defpackage.ioo
    public final boolean i() {
        return this.i;
    }

    @Override // defpackage.ioo
    public final boolean j() {
        return this.g;
    }

    @Override // defpackage.ioo
    public final boolean k() {
        return this.h;
    }

    @Override // defpackage.ioo
    public final boolean l() {
        return this.f;
    }

    @Override // defpackage.ioo
    public final String m() {
        if (this.n == null) {
            synchronized (this) {
                if (this.n == null) {
                    String c = ina.c(this.f, this.g, this.h, this.i);
                    String m = ina.m(this.j);
                    this.n = "{" + c + ", " + m + "}";
                    if (this.n == null) {
                        throw new NullPointerException("paramsString() cannot return null");
                    }
                }
            }
        }
        return this.n;
    }

    @Override // defpackage.ioo
    public final String toString() {
        String e;
        if (this.o == null) {
            synchronized (this) {
                if (this.o == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.d();
                    kzhVar.b("id", this.a);
                    kzhVar.b("params", m());
                    kzhVar.b("urls", this.d);
                    kzhVar.e("prio", this.c);
                    long j = this.l;
                    if (j == 0) {
                        e = "never";
                    } else {
                        e = ina.e(this.e + j);
                    }
                    kzhVar.b("ttl", e);
                    this.o = kzhVar.toString();
                    if (this.o == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.o;
    }
}
