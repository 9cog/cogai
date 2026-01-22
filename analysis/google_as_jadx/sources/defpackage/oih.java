package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oih  reason: default package */
/* loaded from: classes.dex */
public final class oih implements Iterable, ogz {
    final /* synthetic */ oib a;

    public oih(oib oibVar) {
        this.a = oibVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new oio((oip) this.a);
    }
}
