package defpackage;

import j$.util.Objects;
import java.util.Iterator;
import java.util.Map;
/* compiled from: PG */
/* renamed from: lnc  reason: default package */
/* loaded from: classes.dex */
final class lnc implements Iterator {
    final Iterator a;
    Map.Entry b;
    Iterator c = liq.a;
    final /* synthetic */ lnj d;

    public lnc(lnj lnjVar) {
        this.d = lnjVar;
        this.a = lnjVar.b.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (!this.a.hasNext() && !this.c.hasNext()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (!this.c.hasNext()) {
            Map.Entry entry = (Map.Entry) this.a.next();
            this.b = entry;
            this.c = ((Map) entry.getValue()).entrySet().iterator();
        }
        Objects.requireNonNull(this.b);
        Map.Entry entry2 = (Map.Entry) this.c.next();
        return new lnn(this.b.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.c.remove();
        if (((Map) ((Map.Entry) Objects.requireNonNull(this.b)).getValue()).isEmpty()) {
            this.a.remove();
            this.b = null;
        }
    }
}
