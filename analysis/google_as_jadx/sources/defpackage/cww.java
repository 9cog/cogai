package defpackage;

import j$.util.Optional;
import java.io.InputStream;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: cww  reason: default package */
/* loaded from: classes.dex */
final class cww implements cud {
    final /* synthetic */ cuf a;
    final /* synthetic */ cxb b;

    public cww(cxb cxbVar, cuf cufVar) {
        this.a = cufVar;
        this.b = cxbVar;
    }

    @Override // defpackage.cud
    public final void a() {
        this.b.G(true);
    }

    /* JADX WARN: Type inference failed for: r9v24, types: [java.lang.Object, clx] */
    @Override // defpackage.cud
    public final void b(Locale locale) {
        man I;
        cxb cxbVar = this.b;
        Object obj = cxbVar.h;
        cuf cufVar = this.a;
        synchronized (obj) {
            if (cxbVar.m == null && !cxbVar.B()) {
                try {
                    cxbVar.o = Optional.empty();
                    cxbVar.c.al();
                    if (cxbVar.c.aj()) {
                        cxbVar.e.isPresent();
                    }
                    dzd dzdVar = cxbVar.d;
                    InputStream a = cxbVar.l.a();
                    crk crkVar = cxbVar.f;
                    dzb dzbVar = new dzb(null);
                    dzbVar.d(locale);
                    if (cxbVar.j.isPresent()) {
                        I = lys.g(maf.q(cxbVar.j.get().a()), new kza() { // from class: cwp
                            @Override // defpackage.kza
                            public final Object a(Object obj2) {
                                return clu.a((lgy) obj2);
                            }
                        }, cxbVar.i);
                    } else {
                        I = mgb.I(lmi.a);
                    }
                    dzbVar.a = I;
                    dzbVar.b(lhz.G(cxbVar.c.v()));
                    dzbVar.c(cxbVar.o);
                    dzbVar.g(cxbVar.b.z());
                    dzbVar.f(cxbVar.K());
                    dzbVar.e(cxbVar.c.Y());
                    dzbVar.h(cxbVar.c.Z());
                    dzbVar.i(false);
                    cxbVar.m = dzdVar.a(a, cufVar, crkVar, dzbVar.a());
                    mgb.Q(cxbVar.m.a(), new cwx(cxbVar, cufVar), cxbVar.i);
                } catch (dzl e) {
                    cxbVar.g.b(new cug("Failed to enable asr", e, cug.b(e.a)));
                }
            }
        }
    }
}
