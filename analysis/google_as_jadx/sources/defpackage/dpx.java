package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: dpx  reason: default package */
/* loaded from: classes.dex */
final class dpx implements dpt {
    final /* synthetic */ dpz a;

    public dpx(dpz dpzVar) {
        this.a = dpzVar;
    }

    @Override // defpackage.dpt
    public final ofi a(oft oftVar) {
        ico icoVar;
        ojc ojcVar;
        Object obj;
        do {
            icoVar = this.a.a;
            ojcVar = (ojc) icoVar.a;
            obj = ojcVar.a;
        } while (!ojcVar.d(obj, obr.A((Set) obj, oftVar)));
        return new jen(icoVar, oftVar);
    }
}
