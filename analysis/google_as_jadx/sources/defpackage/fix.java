package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: fix  reason: default package */
/* loaded from: classes.dex */
final class fix extends ogp implements ofx {
    final /* synthetic */ List a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fix(List list) {
        super(2);
        this.a = list;
    }

    @Override // defpackage.ofx
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        ((fip) this.a.get(((Number) obj).intValue())).f = ((Boolean) obj2).booleanValue();
        return ocn.a;
    }
}
