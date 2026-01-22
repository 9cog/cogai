package q3;

import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public final class vh implements gh {

    /* renamed from: a  reason: collision with root package name */
    private final fd f13789a;

    /* renamed from: b  reason: collision with root package name */
    private cg f13790b = new cg();

    /* renamed from: c  reason: collision with root package name */
    private final int f13791c;

    private vh(fd fdVar, int i10) {
        this.f13789a = fdVar;
        ei.a();
        this.f13791c = i10;
    }

    public static gh e(fd fdVar) {
        return new vh(fdVar, 0);
    }

    public static gh f(fd fdVar, int i10) {
        return new vh(fdVar, 1);
    }

    @Override // q3.gh
    public final gh a(ed edVar) {
        this.f13789a.f(edVar);
        return this;
    }

    @Override // q3.gh
    public final gh b(cg cgVar) {
        this.f13790b = cgVar;
        return this;
    }

    @Override // q3.gh
    public final String c() {
        eg g10 = this.f13789a.j().g();
        return (g10 == null || x.b(g10.k())) ? "NA" : (String) b3.r.k(g10.k());
    }

    @Override // q3.gh
    public final byte[] d(int i10, boolean z9) {
        this.f13790b.f(Boolean.valueOf(1 == (i10 ^ 1)));
        this.f13790b.e(Boolean.FALSE);
        this.f13789a.i(this.f13790b.m());
        try {
            ei.a();
            if (i10 == 0) {
                return new g5.d().j(bb.f12872a).k(true).i().b(this.f13789a.j()).getBytes("utf-8");
            }
            hd j10 = this.f13789a.j();
            v2 v2Var = new v2();
            bb.f12872a.a(v2Var);
            return v2Var.b().a(j10);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // q3.gh
    public final int zza() {
        return this.f13791c;
    }
}
