package defpackage;

import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: ijz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ijz implements Callable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ ijz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.Collection, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        long currentTimeMillis;
        long currentTimeMillis2;
        int t;
        long currentTimeMillis3;
        if (this.b != 0) {
            ikx.a(this.a, "Failed to release all superpacks.", new Object[0]);
            return null;
        }
        ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "collectGarbage", 1279, "Superpacks.java")).s("Starting garbage collection");
        ilh.a();
        ikf ikfVar = (ikf) this.a;
        ikfVar.g();
        ips ipsVar = ikfVar.e;
        imm immVar = ipsVar.f;
        long currentTimeMillis4 = System.currentTimeMillis();
        synchronized (ipsVar.b) {
            imm immVar2 = ipsVar.f;
            ipsVar.m = System.currentTimeMillis();
            imm immVar3 = ipsVar.f;
            currentTimeMillis = System.currentTimeMillis();
            LinkedList linkedList = new LinkedList();
            ilg ilgVar = ipsVar.g;
            for (File file : ilg.e(ipsVar.h)) {
                linkedList.addAll(ipsVar.k(file.getName(), ipsVar.l, false));
            }
            imm immVar4 = ipsVar.f;
            currentTimeMillis2 = System.currentTimeMillis();
            t = ipsVar.t(linkedList, its.EXPLICIT_GC);
            imm immVar5 = ipsVar.f;
            currentTimeMillis3 = System.currentTimeMillis();
        }
        hgz.s(null, ipsVar.l, its.EXPLICIT_GC, currentTimeMillis3 - currentTimeMillis4, currentTimeMillis - currentTimeMillis4, currentTimeMillis2 - currentTimeMillis, currentTimeMillis3 - currentTimeMillis2);
        if (t > 0) {
            ((lpe) ((lpe) ilj.a.f()).j("com/google/android/libraries/micore/superpacks/Superpacks", "collectGarbage", 1285, "Superpacks.java")).t("GC deleted %d files", t);
        }
        ilh.a();
        return null;
    }
}
