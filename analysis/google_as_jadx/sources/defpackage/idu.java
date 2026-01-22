package defpackage;

import android.content.Context;
import android.net.Uri;
/* compiled from: PG */
/* renamed from: idu  reason: default package */
/* loaded from: classes.dex */
public final class idu implements ned {
    private final idq a;
    private final obt b;
    private final obt c;
    private final obt d;
    private final obt e;
    private final obt f;
    private final obt g;

    public idu(idq idqVar, obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5, obt obtVar6) {
        this.a = idqVar;
        this.b = obtVar;
        this.c = obtVar2;
        this.d = obtVar3;
        this.e = obtVar4;
        this.f = obtVar5;
        this.g = obtVar6;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, maq] */
    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        Context a = ((icp) this.b).a();
        nzn nznVar = (nzn) this.d.a();
        jzj a2 = jzk.a();
        a2.e((Uri) this.c.a());
        a2.d(hwa.a);
        a2.f(false);
        idq idqVar = this.a;
        a2.b(hjl.d(a, idqVar.a, (iet) this.e.a(), ((ibh) this.f).a(), (kzi) this.g.a()));
        return ((jzm) idqVar.b).a(a2.a());
    }
}
