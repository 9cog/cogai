package r3;

import java.io.UnsupportedEncodingException;
/* loaded from: classes.dex */
public final class xb implements ob {

    /* renamed from: a  reason: collision with root package name */
    private final f8 f14963a;

    /* renamed from: b  reason: collision with root package name */
    private ja f14964b = new ja();

    private xb(f8 f8Var, int i10) {
        this.f14963a = f8Var;
        jc.a();
    }

    public static ob e(f8 f8Var) {
        return new xb(f8Var, 0);
    }

    @Override // r3.ob
    public final String a() {
        ma c10 = this.f14963a.f().c();
        return (c10 == null || g5.b(c10.k())) ? "NA" : (String) b3.r.k(c10.k());
    }

    @Override // r3.ob
    public final ob b(e8 e8Var) {
        this.f14963a.c(e8Var);
        return this;
    }

    @Override // r3.ob
    public final ob c(ja jaVar) {
        this.f14964b = jaVar;
        return this;
    }

    @Override // r3.ob
    public final byte[] d(int i10, boolean z9) {
        this.f14964b.f(Boolean.valueOf(1 == (i10 ^ 1)));
        this.f14964b.e(Boolean.FALSE);
        this.f14963a.e(this.f14964b.m());
        try {
            jc.a();
            if (i10 == 0) {
                return new g5.d().j(m6.f14562a).k(true).i().b(this.f14963a.f()).getBytes("utf-8");
            }
            h8 f10 = this.f14963a.f();
            n nVar = new n();
            m6.f14562a.a(nVar);
            return nVar.b().a(f10);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }
}
