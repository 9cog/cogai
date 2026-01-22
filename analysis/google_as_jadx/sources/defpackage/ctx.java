package defpackage;

import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ctx  reason: default package */
/* loaded from: classes.dex */
public final class ctx implements cto {
    public static final lph a = flc.a;
    public final cpd b;
    public final cnt c;
    public final maq d;
    public final crf e;
    public final cji f;
    public final Optional g;
    public final Optional h;
    final Set i = hie.u();
    private final cly j;

    public ctx(cpd cpdVar, cnt cntVar, crf crfVar, cji cjiVar, cly clyVar, Optional optional, Optional optional2, maq maqVar) {
        this.b = cpdVar;
        this.c = cntVar;
        this.e = crfVar;
        this.f = cjiVar;
        this.j = clyVar;
        this.g = optional;
        this.h = optional2;
        this.d = maqVar;
    }

    @Override // defpackage.cto
    public final void a(ctn ctnVar) {
        this.i.add(ctnVar);
    }

    @Override // defpackage.cto
    public final void b(cre creVar, boolean z, boolean z2, boolean z3) {
        mgb.Q(lys.h(maf.q(this.j.a()), new ctq(this, 1), this.d), new ctv(this, z2, creVar, z3, z), this.d);
    }

    public final void c(Throwable th, long j) {
        oto otoVar = new oto(null, null);
        otoVar.n(Optional.of(Long.valueOf(j)));
        cnw.d(th, otoVar);
        this.c.k(otoVar.l());
    }

    public final void d(int i, boolean z, cre creVar, boolean z2) {
        for (ctn ctnVar : this.i) {
            ctnVar.a(i, z, creVar, z2);
        }
    }
}
