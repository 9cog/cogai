package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: fyq  reason: default package */
/* loaded from: classes.dex */
final class fyq extends ogp implements oft {
    final /* synthetic */ Map a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyq(Map map) {
        super(1);
        this.a = map;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        fxk fxkVar = (fxk) obj;
        ogo.e(fxkVar, "it");
        return Boolean.valueOf(!this.a.containsKey(fxkVar.a));
    }
}
