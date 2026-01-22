package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: bmq  reason: default package */
/* loaded from: classes.dex */
public final class bmq implements odf {
    final /* synthetic */ Iterable a;

    public bmq(Iterable iterable) {
        this.a = iterable;
    }

    @Override // defpackage.odf
    public final Object a(Object obj) {
        return (ocb) obj;
    }

    @Override // defpackage.odf
    public final Iterator b() {
        return this.a.iterator();
    }
}
