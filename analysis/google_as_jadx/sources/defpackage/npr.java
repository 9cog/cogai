package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: npr  reason: default package */
/* loaded from: classes.dex */
final class npr extends npp {
    final /* synthetic */ npy a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npr(npz npzVar, npy npyVar) {
        super(npzVar.a);
        this.a = npyVar;
    }

    @Override // defpackage.npp
    public final void a() {
        List<Runnable> list;
        List arrayList = new ArrayList();
        while (true) {
            npy npyVar = this.a;
            synchronized (npyVar) {
                if (npyVar.b.isEmpty()) {
                    npyVar.b = null;
                    npyVar.a = true;
                    return;
                }
                list = npyVar.b;
                npyVar.b = arrayList;
            }
            for (Runnable runnable : list) {
                runnable.run();
            }
            list.clear();
            arrayList = list;
        }
    }
}
