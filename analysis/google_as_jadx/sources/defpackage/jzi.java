package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jzi  reason: default package */
/* loaded from: classes.dex */
public final class jzi implements lzc {
    public final List a;
    public final Executor b;

    public jzi(List list, Executor executor) {
        this.a = list;
        this.b = executor;
    }

    @Override // defpackage.lzc
    public final /* bridge */ /* synthetic */ man a(Object obj) {
        pac pacVar = (pac) obj;
        int i = ((lmc) this.a).c;
        ArrayList arrayList = new ArrayList(i);
        lnr listIterator = ((lgq) this.a).listIterator();
        while (listIterator.hasNext()) {
            kac kacVar = (kac) listIterator.next();
            arrayList.add(mgb.M(new jzy(kacVar, 0), kacVar.b));
        }
        lzc c = kwy.c(new jzh(this, arrayList, i, 1));
        return lys.h(hfc.z(lys.h(mgb.J(((kas) pacVar.a).c.c()), kwy.c(new kar(pacVar, c, lzj.a, 0)), lzj.a)), kwy.c(new jzh(this, i, arrayList, 0)), lzj.a);
    }
}
