package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: eti  reason: default package */
/* loaded from: classes.dex */
public final class eti extends ogp implements oft {
    final /* synthetic */ etk a;
    final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eti(etk etkVar, List list) {
        super(1);
        this.a = etkVar;
        this.b = list;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        this.a.b.c(bdxVar, this.b);
        return ocn.a;
    }
}
