package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: jlh  reason: default package */
/* loaded from: classes.dex */
public final class jlh implements odf {
    final /* synthetic */ Iterable a;

    public jlh(Iterable iterable) {
        this.a = iterable;
    }

    @Override // defpackage.odf
    public final Object a(Object obj) {
        return ((jkw) obj).a;
    }

    @Override // defpackage.odf
    public final Iterator b() {
        return this.a.iterator();
    }
}
