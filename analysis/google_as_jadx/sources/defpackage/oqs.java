package defpackage;
/* compiled from: PG */
/* renamed from: oqs  reason: default package */
/* loaded from: classes.dex */
public final class oqs implements oma {
    public final ojc a = new ojc(null, ojd.a);
    public final long b;
    private final ojc c;
    private final oja d;
    private final omz e;
    private final ftc f;

    public oqs(long j, oqs oqsVar, omz omzVar, int i) {
        ojd ojdVar = ojd.a;
        this.c = new ojc(oqsVar, ojdVar);
        this.b = j;
        this.d = new oja(i << 16, ojdVar);
        this.e = omzVar;
        int i2 = onb.a;
        this.f = new ftc(i2 + i2);
    }

    public final Object a() {
        return this.a.a;
    }

    public final oqs b() {
        Object a = a();
        if (a == oqr.a) {
            return null;
        }
        return (oqs) a;
    }

    public final oqs c() {
        return (oqs) this.c.a;
    }

    public final void d() {
        this.c.b(null);
    }

    public final void e() {
        Object obj;
        oqs oqsVar;
        oqs b;
        boolean z = okk.a;
        if (f()) {
            return;
        }
        while (true) {
            oqs c = c();
            while (c != null && c.i()) {
                c = (oqs) c.c.a;
            }
            oqs b2 = b();
            ogo.b(b2);
            while (b2.i() && (b = b2.b()) != null) {
                b2 = b;
            }
            ojc ojcVar = b2.c;
            do {
                obj = ojcVar.a;
                if (((oqs) obj) == null) {
                    oqsVar = null;
                } else {
                    oqsVar = c;
                }
            } while (!ojcVar.d(obj, oqsVar));
            if (c != null) {
                c.a.c(b2);
            }
            if (!b2.i() || b2.f()) {
                if (c == null || !c.i()) {
                    return;
                }
            }
        }
    }

    public final boolean f() {
        if (b() == null) {
            return true;
        }
        return false;
    }

    public final void g() {
        if (this.d.b() == onb.a) {
            e();
        }
    }

    public final boolean h() {
        if (oja.a.addAndGet(this.d, -65536) == onb.a && !f()) {
            return true;
        }
        return false;
    }

    public final boolean i() {
        if (this.d.b == onb.a && !f()) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        oja ojaVar;
        int i;
        do {
            ojaVar = this.d;
            i = ojaVar.b;
            if (i == onb.a && !f()) {
                return false;
            }
        } while (!ojaVar.c(i, 65536 + i));
        return true;
    }

    public final Object k(int i, Object obj) {
        return this.f.ac(i + i + 1).a(obj);
    }

    public final Object l(int i) {
        return this.f.ac(i + i).a;
    }

    public final Object m(int i) {
        return this.f.ac(i + i + 1).a;
    }

    public final Object n(int i) {
        Object l = l(i);
        p(i);
        return l;
    }

    public final omz o() {
        omz omzVar = this.e;
        ogo.b(omzVar);
        return omzVar;
    }

    public final void p(int i) {
        r(i, null);
    }

    public final void q(int i, boolean z) {
        if (z) {
            o().n((this.b * onb.a) + i);
        }
        g();
    }

    public final void r(int i, Object obj) {
        this.f.ac(i + i).b(obj);
    }

    public final void s(int i, Object obj) {
        this.f.ac(i + i + 1).c(obj);
    }

    public final boolean t(int i, Object obj, Object obj2) {
        return this.f.ac(i + i + 1).d(obj, obj2);
    }
}
