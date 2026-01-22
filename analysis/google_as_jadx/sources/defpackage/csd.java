package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import java.util.Locale;
import java.util.Set;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: csd  reason: default package */
/* loaded from: classes.dex */
final class csd implements cjh {
    final /* synthetic */ csh a;

    public csd(csh cshVar) {
        this.a = cshVar;
    }

    @Override // defpackage.cjh
    public final void g() {
        csh cshVar = this.a;
        bdy bdyVar = cshVar.k;
        if (bdyVar != null) {
            cji cjiVar = cshVar.d;
            final ctl ctlVar = cshVar.c;
            Set w = cjiVar.w();
            mbc mbcVar = new mbc();
            Collection.EL.stream(w).forEach(new Consumer() { // from class: ctk
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ctl.this.i(ctc.a((Locale) obj), 1610612736L);
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            bdyVar.g(maf.q(mbcVar), csh.a);
        }
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void b() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void c() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void d() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void e() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.cjh
    public final /* synthetic */ void h() {
    }
}
