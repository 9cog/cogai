package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: fzf  reason: default package */
/* loaded from: classes.dex */
public final class fzf implements odf {
    final /* synthetic */ Iterable a;

    public fzf(Iterable iterable) {
        this.a = iterable;
    }

    @Override // defpackage.odf
    public final Object a(Object obj) {
        return (Class) obj;
    }

    @Override // defpackage.odf
    public final Iterator b() {
        return this.a.iterator();
    }
}
