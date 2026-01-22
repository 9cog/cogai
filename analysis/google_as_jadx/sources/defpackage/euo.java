package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: euo  reason: default package */
/* loaded from: classes.dex */
public final class euo extends ogp implements oft {
    final /* synthetic */ euq a;
    final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public euo(euq euqVar, List list) {
        super(1);
        this.a = euqVar;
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
