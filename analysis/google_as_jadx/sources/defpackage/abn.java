package defpackage;

import java.util.List;
/* compiled from: PG */
@Deprecated
/* renamed from: abn  reason: default package */
/* loaded from: classes.dex */
public final class abn implements aba {
    private final Object a;
    private final aam b;

    public abn(Object obj) {
        this.a = obj;
        this.b = aao.a.b(obj.getClass());
    }

    @Override // defpackage.aba
    public final void a(abc abcVar, aax aaxVar) {
        aam aamVar = this.b;
        Object obj = this.a;
        aam.a((List) aamVar.a.get(aaxVar), abcVar, aaxVar, obj);
        aam.a((List) aamVar.a.get(aax.ON_ANY), abcVar, aaxVar, obj);
    }
}
