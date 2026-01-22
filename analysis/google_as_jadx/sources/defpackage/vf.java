package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: vf  reason: default package */
/* loaded from: classes.dex */
public final class vf implements vp {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public vf(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.vp
    public final /* synthetic */ void a(Object obj) {
        if (this.b != 0) {
            kpr kprVar = (kpr) obj;
            if (kprVar == null) {
                kprVar = new kpr(-3, (byte[]) null);
            }
            ((abs) this.a).f(kprVar);
            return;
        }
        kpr kprVar2 = (kpr) obj;
        synchronized (vg.c) {
            ArrayList arrayList = (ArrayList) vg.d.get(this.a);
            if (arrayList == null) {
                return;
            }
            vg.d.remove(this.a);
            for (int i = 0; i < arrayList.size(); i++) {
                ((vp) arrayList.get(i)).a(kprVar2);
            }
        }
    }
}
