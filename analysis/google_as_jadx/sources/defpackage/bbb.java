package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: bbb  reason: default package */
/* loaded from: classes.dex */
public final class bbb implements bak, bbc {
    public final boolean a;
    public final bbh b;
    public final bbh c;
    public final bbh d;
    public final int e;
    private final List f = new ArrayList();

    public bbb(bdl bdlVar, bdj bdjVar) {
        this.a = bdjVar.d;
        this.e = bdjVar.e;
        bbh a = bdjVar.a.a();
        this.b = a;
        bbh a2 = bdjVar.b.a();
        this.c = a2;
        bbh a3 = bdjVar.c.a();
        this.d = a3;
        bdlVar.i(a);
        bdlVar.i(a2);
        bdlVar.i(a3);
        a.h(this);
        a2.h(this);
        a3.h(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(bbc bbcVar) {
        this.f.add(bbcVar);
    }

    @Override // defpackage.bbc
    public final void d() {
        for (int i = 0; i < this.f.size(); i++) {
            ((bbc) this.f.get(i)).d();
        }
    }

    @Override // defpackage.bak
    public final String g() {
        throw null;
    }

    @Override // defpackage.bak
    public final void f(List list, List list2) {
    }
}
