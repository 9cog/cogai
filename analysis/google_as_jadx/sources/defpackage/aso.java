package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: aso  reason: default package */
/* loaded from: classes.dex */
final class aso extends ogp implements ofi {
    final /* synthetic */ ask a;
    final /* synthetic */ String b;
    final /* synthetic */ nzn c;
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aso(ask askVar, String str, nzn nznVar, int i) {
        super(0);
        this.d = i;
        this.a = askVar;
        this.b = str;
        this.c = nznVar;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.Set, java.lang.Object] */
    @Override // defpackage.ofi
    public final /* synthetic */ Object a() {
        if (this.d != 0) {
            axr.a(new arv(this.a, this.b, apg.KEEP, obr.N(this.c)));
            return ocn.a;
        }
        String str = this.b;
        ask askVar = this.a;
        aso asoVar = new aso(this.c, askVar, str, 1);
        awq E = askVar.d.E();
        List e = E.e(this.b);
        if (e.size() <= 1) {
            awn awnVar = (awn) obr.ai(e);
            if (awnVar == null) {
                asoVar.a();
            } else {
                awp b = E.b(awnVar.a);
                if (b != null) {
                    if (b.e()) {
                        if (awnVar.b == aqg.CANCELLED) {
                            E.f(awnVar.a);
                            asoVar.a();
                        } else {
                            nzn nznVar = this.c;
                            final awp f = awp.f((awp) nznVar.a, awnVar.a, null, null, null, 0, 0L, 0, 0, 0L, 0, 16777214);
                            arh arhVar = this.a.f;
                            ogo.d(arhVar, "processor");
                            final WorkDatabase workDatabase = this.a.d;
                            ogo.d(workDatabase, "workDatabase");
                            aot aotVar = this.a.c;
                            ogo.d(aotVar, "configuration");
                            final List<arj> list = this.a.e;
                            ogo.d(list, "schedulers");
                            nzn nznVar2 = this.c;
                            final String str2 = f.a;
                            final awp b2 = workDatabase.E().b(str2);
                            if (b2 != null) {
                                if (!b2.b.a()) {
                                    if (!(b2.e() ^ f.e())) {
                                        final boolean c = arhVar.c(str2);
                                        if (!c) {
                                            for (arj arjVar : list) {
                                                arjVar.b(str2);
                                            }
                                        }
                                        final ?? r0 = nznVar2.c;
                                        workDatabase.r(new Runnable() { // from class: asn
                                            /* JADX WARN: Finally extract failed */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                awp awpVar = b2;
                                                int i = awpVar.t;
                                                WorkDatabase workDatabase2 = WorkDatabase.this;
                                                awq E2 = workDatabase2.E();
                                                axk F = workDatabase2.F();
                                                long j = awpVar.u;
                                                int i2 = awpVar.v;
                                                awp awpVar2 = f;
                                                awp f2 = awp.f(awpVar2, null, awpVar.b, null, null, awpVar.k, awpVar.n, awpVar.s, i + 1, j, i2, 12835837);
                                                if (awpVar2.v == 1) {
                                                    f2.u = awpVar2.u;
                                                    f2.v++;
                                                }
                                                awp u = wo.u(list, f2);
                                                axj axjVar = (axj) E2;
                                                axjVar.a.o();
                                                axjVar.a.p();
                                                try {
                                                    afq afqVar = ((axj) E2).c;
                                                    akg d = afqVar.d();
                                                    d.g(1, u.a);
                                                    d.e(2, wn.F(u.b));
                                                    d.g(3, u.c);
                                                    d.g(4, u.d);
                                                    apa apaVar = u.e;
                                                    apa apaVar2 = apa.a;
                                                    d.c(5, yf.h(apaVar));
                                                    d.c(6, yf.h(u.f));
                                                    d.e(7, u.g);
                                                    d.e(8, u.h);
                                                    d.e(9, u.i);
                                                    d.e(10, u.k);
                                                    d.e(11, wn.C(u.l));
                                                    d.e(12, u.m);
                                                    d.e(13, u.n);
                                                    d.e(14, u.o);
                                                    d.e(15, u.p);
                                                    d.e(16, u.q ? 1L : 0L);
                                                    d.e(17, wn.E(u.r));
                                                    d.e(18, u.s);
                                                    d.e(19, u.t);
                                                    d.e(20, u.u);
                                                    d.e(21, u.v);
                                                    d.e(22, u.w);
                                                    String str3 = u.x;
                                                    if (str3 == null) {
                                                        d.f(23);
                                                    } else {
                                                        d.g(23, str3);
                                                    }
                                                    aow aowVar = u.j;
                                                    d.e(24, wn.D(aowVar.b));
                                                    d.c(25, wn.M(aowVar.c));
                                                    d.e(26, aowVar.d ? 1L : 0L);
                                                    d.e(27, aowVar.e ? 1L : 0L);
                                                    d.e(28, aowVar.f ? 1L : 0L);
                                                    d.e(29, aowVar.g ? 1L : 0L);
                                                    d.e(30, aowVar.h);
                                                    d.e(31, aowVar.i);
                                                    d.c(32, wn.N(aowVar.j));
                                                    d.g(33, u.a);
                                                    d.a();
                                                    afqVar.f(d);
                                                    ((axj) E2).a.s();
                                                    String str4 = str2;
                                                    axjVar.a.q();
                                                    axn axnVar = (axn) F;
                                                    axnVar.a.o();
                                                    akg d2 = axnVar.c.d();
                                                    d2.g(1, str4);
                                                    try {
                                                        ((axn) F).a.p();
                                                        d2.a();
                                                        ((axn) F).a.s();
                                                        ((axn) F).a.q();
                                                        boolean z = c;
                                                        Set set = r0;
                                                        axnVar.c.f(d2);
                                                        wn.O(F, str4, set);
                                                        if (!z) {
                                                            E2.l(str4, -1L);
                                                            workDatabase2.D().a(str4);
                                                        }
                                                    } catch (Throwable th) {
                                                        axnVar.c.f(d2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    axjVar.a.q();
                                                    throw th2;
                                                }
                                            }
                                        });
                                        if (!c) {
                                            arm.a(aotVar, workDatabase, list);
                                        }
                                    } else {
                                        asp aspVar = asp.a;
                                        throw new UnsupportedOperationException("Can't update " + ((String) aspVar.a(b2)) + " Worker to " + ((String) aspVar.a(f)) + " Worker. Update operation must preserve worker's type.");
                                    }
                                }
                            } else {
                                throw new IllegalArgumentException(a.am(str2, "Worker with ", " doesn't exist"));
                            }
                        }
                    } else {
                        throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                    }
                } else {
                    throw new IllegalStateException("WorkSpec with " + awnVar.a + ", that matches a name \"" + this.b + "\", wasn't found");
                }
            }
            return ocn.a;
        }
        throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aso(nzn nznVar, ask askVar, String str, int i) {
        super(0);
        this.d = i;
        this.c = nznVar;
        this.a = askVar;
        this.b = str;
    }
}
