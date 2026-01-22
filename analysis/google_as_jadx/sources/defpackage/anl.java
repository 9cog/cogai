package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: anl  reason: default package */
/* loaded from: classes.dex */
final class anl extends ogp implements oft {
    final /* synthetic */ anp a;
    final /* synthetic */ anm b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anl(anp anpVar, anm anmVar) {
        super(1);
        this.a = anpVar;
        this.b = anmVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        List list = (List) obj;
        ogo.e(list, "values");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (ame$$ExternalSyntheticApiModelOutline0.m$4(obj2)) {
                arrayList.add(obj2);
            }
        }
        anp anpVar = this.a;
        ((amt) this.b.b).a(arrayList);
        anpVar.b();
        return ocn.a;
    }
}
