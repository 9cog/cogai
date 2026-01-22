package defpackage;

import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lhi  reason: default package */
/* loaded from: classes.dex */
public final class lhi extends lnq {
    final Iterator a;
    Iterator b = lio.a;
    final /* synthetic */ lhp c;

    public lhi(lhp lhpVar) {
        this.c = lhpVar;
        this.a = lhpVar.map.values().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.b.hasNext() && !this.a.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.b.hasNext()) {
            this.b = ((lgh) this.a.next()).iterator();
        }
        return this.b.next();
    }
}
