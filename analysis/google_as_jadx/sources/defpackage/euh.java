package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: euh  reason: default package */
/* loaded from: classes.dex */
public final class euh extends ogp implements oft {
    final /* synthetic */ euj a;
    final /* synthetic */ List b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public euh(euj eujVar, List list, int i) {
        super(1);
        this.c = i;
        this.a = eujVar;
        this.b = list;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            bdx bdxVar = (bdx) obj;
            ogo.e(bdxVar, "_connection");
            this.a.c.c(bdxVar, this.b);
            return ocn.a;
        }
        bdx bdxVar2 = (bdx) obj;
        ogo.e(bdxVar2, "_connection");
        this.a.b.c(bdxVar2, this.b);
        return ocn.a;
    }
}
