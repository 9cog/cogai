package defpackage;

import j$.util.Objects;
import java.util.Iterator;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lhh  reason: default package */
/* loaded from: classes.dex */
public final class lhh extends lnq {
    final Iterator a;
    Object b = null;
    Iterator c = lio.a;
    final /* synthetic */ lhp d;

    public lhh(lhp lhpVar) {
        this.d = lhpVar;
        this.a = lhpVar.map.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.c.hasNext() && !this.a.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.a.next();
            this.b = entry.getKey();
            this.c = ((lgh) entry.getValue()).iterator();
        }
        return new lgi(Objects.requireNonNull(this.b), this.c.next());
    }
}
