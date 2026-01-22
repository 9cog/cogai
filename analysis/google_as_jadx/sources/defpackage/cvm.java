package defpackage;

import j$.util.Optional;
import java.io.InputStream;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cvm  reason: default package */
/* loaded from: classes.dex */
final class cvm implements cud {
    final /* synthetic */ cuf a;
    final /* synthetic */ cvs b;

    public cvm(cvs cvsVar, cuf cufVar) {
        this.a = cufVar;
        this.b = cvsVar;
    }

    @Override // defpackage.cud
    public final void a() {
        this.b.H(true);
        this.b.I(true);
    }

    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Object, clx] */
    @Override // defpackage.cud
    public final void b(Locale locale) {
        man I;
        cvs cvsVar = this.b;
        cvsVar.s = locale;
        Object obj = cvsVar.h;
        cuf cufVar = this.a;
        synchronized (obj) {
            if (cvsVar.p == null && !cvsVar.B()) {
                try {
                    cvsVar.t = Optional.empty();
                    cvsVar.c.al();
                    if (cvsVar.c.aj()) {
                        cvsVar.e.isPresent();
                    }
                    dzd dzdVar = cvsVar.d;
                    InputStream b = cvsVar.o.b();
                    crk crkVar = cvsVar.f;
                    dzb dzbVar = new dzb(null);
                    dzbVar.d(locale);
                    if (cvsVar.j.isPresent()) {
                        I = lys.g(maf.q(cvsVar.j.get().a()), new kza() { // from class: cvg
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return clu.a((lgy) obj2);
                            }
                        }, cvsVar.i);
                    } else {
                        I = mgb.I(lmi.a);
                    }
                    dzbVar.a = I;
                    dzbVar.b(lhz.G(cvsVar.c.v()));
                    dzbVar.c(cvsVar.t);
                    dzbVar.g(cvsVar.b.z());
                    dzbVar.f(cvsVar.P());
                    dzbVar.e(cvsVar.c.Y());
                    dzbVar.h(cvsVar.c.Z());
                    dzbVar.i(cvsVar.c.O());
                    cvsVar.p = dzdVar.a(b, cufVar, crkVar, dzbVar.a());
                    mgb.Q(cvsVar.p.a(), new cvn(cvsVar, cufVar), cvsVar.i);
                } catch (dzl e) {
                    cvsVar.g.b(new cug("Failed to enable asr", e, cug.b(e.a)));
                }
            }
        }
        this.b.L(this.a, locale);
    }
}
