package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: fwo  reason: default package */
/* loaded from: classes.dex */
public final class fwo implements odf {
    final /* synthetic */ Iterable a;
    private final /* synthetic */ int b;

    public fwo(Iterable iterable, int i) {
        this.b = i;
        this.a = iterable;
    }

    @Override // defpackage.odf
    public final Object a(Object obj) {
        if (this.b != 0) {
            return (String) obj;
        }
        return (String) obj;
    }

    @Override // defpackage.odf
    public final Iterator b() {
        int i = this.b;
        Iterable iterable = this.a;
        if (i != 0) {
            return iterable.iterator();
        }
        return iterable.iterator();
    }
}
