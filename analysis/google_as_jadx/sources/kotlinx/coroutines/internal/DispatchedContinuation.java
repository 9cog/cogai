package kotlinx.coroutines.internal;

import kotlinx.coroutines.DispatchedTask;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class DispatchedContinuation extends DispatchedTask implements oey, oei {
    public final okd a;
    public final oei b;
    public Object c;
    public final Object d;
    public final ojc f;

    public DispatchedContinuation(okd okdVar, oei oeiVar) {
        super(-1);
        this.a = okdVar;
        this.b = oeiVar;
        this.c = oqx.a;
        this.d = oru.a(e());
        this.f = new ojc(null, ojd.a);
    }

    public final void a(oeo oeoVar, Object obj) {
        this.c = obj;
        this.e = 1;
        this.a.f(oeoVar, this);
    }

    @Override // defpackage.oei
    public final void bN(Object obj) {
        Object aa = ogy.aa(obj);
        if (this.a.b(e())) {
            this.c = aa;
            this.e = 0;
            this.a.a(e(), this);
            return;
        }
        boolean z = okk.a;
        ThreadLocal threadLocal = omh.a;
        oky a = omh.a();
        if (a.o()) {
            this.c = aa;
            this.e = 0;
            a.m(this);
            return;
        }
        a.n(true);
        try {
            oeo e = e();
            Object b = oru.b(e, this.d);
            this.b.bN(obj);
            oru.c(e, b);
            do {
            } while (a.q());
        } catch (Throwable th) {
            try {
                F(th);
            } finally {
                a.l(true);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [oei, oey] */
    @Override // defpackage.oey
    public final oey d() {
        return this.b;
    }

    @Override // defpackage.oei
    public final oeo e() {
        return this.b.e();
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final Object g() {
        Object obj = this.c;
        boolean z = okk.a;
        this.c = oqx.a;
        return obj;
    }

    public final String toString() {
        String c = okl.c(this.b);
        return "DispatchedContinuation[" + this.a + ", " + c + "]";
    }

    @Override // defpackage.oey
    public final void bI() {
    }

    @Override // kotlinx.coroutines.DispatchedTask
    public final oei l() {
        return this;
    }
}
