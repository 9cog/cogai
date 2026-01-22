package defpackage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: cga  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cga implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cga(cgb cgbVar, List list, int i) {
        this.c = i;
        this.a = cgbVar;
        this.b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map$Entry, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            lph lphVar = cgc.a;
            ((cey) this.b.getKey()).a((lgq) this.a);
            return;
        }
        cgc cgcVar = ((cgb) this.a).a;
        cgcVar.e(cgcVar.f, this.b);
        if (!cgcVar.g.isEmpty() && !cgcVar.e) {
            cgcVar.e = true;
            cgcVar.c.d(new cfz(cgcVar, 0), 100L, TimeUnit.MILLISECONDS);
        }
    }

    public /* synthetic */ cga(Map.Entry entry, lgq lgqVar, int i) {
        this.c = i;
        this.b = entry;
        this.a = lgqVar;
    }
}
