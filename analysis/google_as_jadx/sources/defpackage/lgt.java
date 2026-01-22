package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lgt  reason: default package */
/* loaded from: classes.dex */
final class lgt extends lnq {
    final /* synthetic */ lnq a;

    public lgt(lnq lnqVar) {
        this.a = lnqVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.a.next()).getKey();
    }
}
