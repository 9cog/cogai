package defpackage;
/* compiled from: PG */
/* renamed from: iks  reason: default package */
/* loaded from: classes.dex */
public final class iks extends imd {
    private final String a;
    private final String b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;
    private final lgq h;
    private final ilx i;
    private volatile transient String j;

    public iks(String str, String str2, int i, int i2, int i3, int i4, int i5, lgq lgqVar, ilx ilxVar) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        if (lgqVar != null) {
            this.h = lgqVar;
            if (ilxVar != null) {
                this.i = ilxVar;
                return;
            }
            throw new NullPointerException("Null extras");
        }
        throw new NullPointerException("Null validationSchemes");
    }

    @Override // defpackage.imd
    public final int a() {
        return this.f;
    }

    @Override // defpackage.imd
    public final int b() {
        return this.d;
    }

    @Override // defpackage.imd
    public final int c() {
        return this.c;
    }

    @Override // defpackage.imd
    public final int d() {
        return this.e;
    }

    @Override // defpackage.imd
    public final int e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof imd) {
            imd imdVar = (imd) obj;
            String str = this.a;
            if (str != null ? str.equals(imdVar.i()) : imdVar.i() == null) {
                String str2 = this.b;
                if (str2 != null ? str2.equals(imdVar.h()) : imdVar.h() == null) {
                    if (this.c == imdVar.c() && this.d == imdVar.b() && this.e == imdVar.d() && this.f == imdVar.a() && this.g == imdVar.e() && hie.T(this.h, imdVar.g()) && this.i.equals(imdVar.f())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.imd
    public final ilx f() {
        return this.i;
    }

    @Override // defpackage.imd
    public final lgq g() {
        return this.h;
    }

    @Override // defpackage.imd
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.a;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        String str2 = this.b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return this.i.hashCode() ^ ((((((((((((((((hashCode ^ 1000003) * 1000003) ^ i) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e) * 1000003) ^ this.f) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003);
    }

    @Override // defpackage.imd
    public final String i() {
        return this.a;
    }

    @Override // defpackage.imd
    public final String toString() {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.d();
                    kzhVar.b("url", this.a);
                    kzhVar.b("const", ina.b(this.c, this.d, this.e, this.f));
                    kzhVar.b("flags", ina.m(this.g));
                    kzhVar.b("scheme", this.b);
                    kzhVar.b("val", this.h);
                    kzhVar.e("extras", this.i.c().size());
                    this.j = kzhVar.toString();
                    if (this.j == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.j;
    }
}
