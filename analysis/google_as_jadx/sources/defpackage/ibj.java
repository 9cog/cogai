package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: ibj  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class ibj implements kza {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ ibj(ibn ibnVar, Object obj, int i) {
        this.c = i;
        this.b = ibnVar;
        this.a = obj;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                hwa hwaVar = (hwa) obj;
                ArrayList arrayList = new ArrayList();
                mns builder = hwaVar.toBuilder();
                Object obj2 = this.b;
                for (String str : DesugarCollections.unmodifiableMap(hwaVar.b).keySet()) {
                    try {
                        arrayList.add(gsc.D(str, ((ibn) obj2).a));
                    } catch (ign e) {
                        builder.W(str);
                        iey.k(e, "Failed to deserialize newFileKey:".concat(String.valueOf(str)));
                        mjx.f("|").c(str).size();
                    }
                }
                ((AtomicReference) this.a).set(arrayList);
                return (hwa) builder.m();
            }
            hwa hwaVar2 = (hwa) obj;
            lgu lguVar = new lgu();
            lnq it = ((lhz) this.a).iterator();
            while (it.hasNext()) {
                Object obj3 = this.b;
                hvw hvwVar = (hvw) it.next();
                hvy hvyVar = (hvy) DesugarCollections.unmodifiableMap(hwaVar2.b).get(gsc.E(hvwVar, ((ibn) obj3).a));
                if (hvyVar != null) {
                    lguVar.h(hvwVar, hvyVar);
                }
            }
            return lguVar.d();
        }
        mns builder2 = ((hwa) obj).toBuilder();
        builder2.V((String) this.a, (hvy) this.b);
        return (hwa) builder2.m();
    }

    public /* synthetic */ ibj(String str, hvy hvyVar, int i) {
        this.c = i;
        this.a = str;
        this.b = hvyVar;
    }
}
