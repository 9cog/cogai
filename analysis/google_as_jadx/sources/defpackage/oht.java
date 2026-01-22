package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: oht  reason: default package */
/* loaded from: classes.dex */
public final class oht implements oib {
    private final AtomicReference a;

    public oht(oib oibVar) {
        this.a = new AtomicReference(oibVar);
    }

    @Override // defpackage.oib
    public final Iterator a() {
        oib oibVar = (oib) this.a.getAndSet(null);
        if (oibVar != null) {
            return oibVar.a();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
