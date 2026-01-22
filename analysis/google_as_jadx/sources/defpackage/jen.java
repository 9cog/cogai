package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: jen  reason: default package */
/* loaded from: classes.dex */
public final class jen extends ogp implements ofi {
    final /* synthetic */ oft a;
    final /* synthetic */ ico b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jen(ico icoVar, oft oftVar) {
        super(0);
        this.b = icoVar;
        this.a = oftVar;
    }

    @Override // defpackage.ofi
    public final /* bridge */ /* synthetic */ Object a() {
        ojc ojcVar;
        Object obj;
        LinkedHashSet linkedHashSet;
        do {
            ojcVar = (ojc) this.b.a;
            obj = ojcVar.a;
            Set set = (Set) obj;
            ogo.e(set, "<this>");
            linkedHashSet = new LinkedHashSet(obr.B(set.size()));
            boolean z = false;
            for (Object obj2 : set) {
                boolean z2 = true;
                if (!z && ogo.i(obj2, this.a)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    linkedHashSet.add(obj2);
                }
            }
        } while (!ojcVar.d(obj, linkedHashSet));
        return ocn.a;
    }
}
