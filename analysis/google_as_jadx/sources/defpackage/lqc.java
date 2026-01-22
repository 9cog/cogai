package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: lqc  reason: default package */
/* loaded from: classes.dex */
final class lqc implements lpy {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lpy
    public final /* synthetic */ void a(lot lotVar, Iterator it, Object obj) {
        lre.k(lotVar.b, "non repeating key");
        if (lotVar.c && lqn.a() > 20) {
            while (it.hasNext()) {
                obj.a(lotVar.a, it.next());
            }
            return;
        }
        lotVar.a(it, obj);
    }
}
