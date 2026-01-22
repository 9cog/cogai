package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: lhd  reason: default package */
/* loaded from: classes.dex */
final class lhd extends lnq {
    final lnq a;
    final /* synthetic */ lhg b;

    public lhd(lhg lhgVar) {
        this.b = lhgVar;
        this.a = lhgVar.a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((Map.Entry) this.a.next()).getValue();
    }
}
