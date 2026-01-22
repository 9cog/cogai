package defpackage;

import java.util.HashMap;
import java.util.Map;
/* compiled from: PG */
/* renamed from: ipz  reason: default package */
/* loaded from: classes.dex */
public final class ipz implements ioh {
    public static final iog a;
    public final Map b = new HashMap();

    static {
        iof i = iog.i();
        int i2 = ily.c;
        i.d(new ikq("default", "default"));
        a = i.a();
    }

    @Override // defpackage.ioh
    public final iog a(ily ilyVar) {
        iog iogVar;
        synchronized (this.b) {
            iqa iqaVar = (iqa) this.b.get(ilyVar);
            if (iqaVar == null) {
                iof i = iog.i();
                i.d(ilyVar);
                iogVar = i.a();
            } else {
                if (iqaVar.i == null) {
                    iof i2 = iog.i();
                    i2.c(iqaVar.e);
                    i2.e(iqaVar.d);
                    i2.d(iqaVar.a);
                    i2.b(iqaVar.c);
                    i2.f(iqaVar.b);
                    i2.b = iqaVar.f;
                    i2.g(iqaVar.h);
                    i2.a = iqaVar.g;
                    iqaVar.i = i2.a();
                }
                iogVar = iqaVar.i;
            }
        }
        return iogVar;
    }

    @Override // defpackage.ioh
    public final void b(ily ilyVar) {
        throw null;
    }

    @Override // defpackage.ioh
    public final void c(ily ilyVar, int i) {
        throw null;
    }
}
