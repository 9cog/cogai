package defpackage;

import android.content.Context;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: iti  reason: default package */
/* loaded from: classes.dex */
final class iti implements itk {
    private final mpe a;
    private final nzn b;

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Object] */
    public iti(Context context, Executor executor, ilm ilmVar) {
        hgz.at(context);
        this.a = new mpe(context);
        nzn nznVar = new nzn(executor);
        this.b = nznVar;
        nznVar.a.add(new pac(ilmVar));
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // defpackage.itk
    public final void a(mer merVar) {
        mem memVar;
        nzn nznVar = this.b;
        if (nzn.e(merVar)) {
            nznVar.c.execute(merVar);
            return;
        }
        synchronized (nznVar.b) {
            boolean d = nznVar.d();
            Object obj = merVar.d().d;
            if (((IdentityHashMap) nznVar.b).containsKey(obj)) {
                memVar = (mem) ((IdentityHashMap) nznVar.b).get(obj);
            } else {
                mem memVar2 = new mem(nznVar, (mpe) obj);
                ((IdentityHashMap) nznVar.b).put(obj, memVar2);
                memVar = memVar2;
            }
            synchronized (memVar.c.b) {
                memVar.a.add(merVar);
            }
            if (!d) {
                for (pac pacVar : nznVar.a) {
                    pacVar.l();
                }
            }
        }
    }

    @Override // defpackage.itk
    public final void b(meq meqVar, boolean z) {
        mdi mdiVar = new mdi();
        mdiVar.d = this.a;
        mdiVar.a(13);
        if (z) {
            mdiVar.a(11);
        }
        meqVar.j = new mpe(mdiVar);
    }

    @Override // defpackage.itk
    public final boolean c() {
        return this.b.d();
    }
}
