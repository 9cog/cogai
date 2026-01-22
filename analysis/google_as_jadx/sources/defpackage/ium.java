package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: ium  reason: default package */
/* loaded from: classes.dex */
public abstract class ium extends itw {
    private iuf a;

    protected mar d() {
        throw null;
    }

    protected List e() {
        throw null;
    }

    protected ivr f() {
        throw null;
    }

    @Override // defpackage.itw
    protected final void i() {
        m().b(iun.a, true, null);
    }

    @Override // defpackage.itw
    protected final void l() {
        m().c(iun.a);
    }

    final iuf m() {
        if (this.a == null) {
            Context applicationContext = getApplicationContext();
            ArrayList arrayList = new ArrayList();
            mar d = d();
            hgz.o(e(), arrayList);
            iri n = hgz.n(d, arrayList);
            n.d.a(new iuu(ivl.a));
            oto otoVar = new oto((byte[]) null);
            otoVar.a = new idq(ipi.b(applicationContext));
            otoVar.f(d());
            otoVar.c = null;
            otoVar.g(f());
            otoVar.d = n;
            this.a = new iuf(otoVar.e(), new iul(this));
        }
        return this.a;
    }
}
