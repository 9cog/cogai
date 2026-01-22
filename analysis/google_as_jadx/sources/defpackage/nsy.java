package defpackage;

import java.util.LinkedHashSet;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nsy  reason: default package */
/* loaded from: classes.dex */
public final class nsy implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public nsy(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj2;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.b.run();
                    Object obj = this.a;
                    ((ntc) obj).f.c.m.execute(new nsn(obj, 6));
                    return;
                } else if (((ntd) this.b).a.get() == ntg.e) {
                    ntg ntgVar = ((ntd) this.b).c;
                    if (ntgVar.v == null) {
                        ntgVar.v = new LinkedHashSet();
                        ntg ntgVar2 = ((ntd) this.b).c;
                        ntgVar2.O.c(ntgVar2.w, true);
                    }
                    Object obj2 = this.b;
                    ((ntd) obj2).c.v.add(this.a);
                    return;
                } else {
                    ((ntc) this.a).j();
                    return;
                }
            }
            ((nsz) this.b).d((nkf) this.a);
            return;
        }
        Object obj3 = this.b;
        njh njhVar = (njh) this.a;
        nkf a = ((njg) obj3).a(njhVar);
        pac pacVar = (pac) njhVar.b.a(nwd.b);
        if (a.h()) {
            ((nwd) pacVar.a).c.a();
            return;
        }
        nwd nwdVar = (nwd) pacVar.a;
        nwdVar.c.b(new nwb(nwdVar, 1));
    }

    public nsy(ntc ntcVar, Runnable runnable, int i) {
        this.c = i;
        this.b = runnable;
        this.a = ntcVar;
    }
}
