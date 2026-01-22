package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: oce  reason: default package */
/* loaded from: classes.dex */
public final class oce implements Serializable, obx {
    private static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(oce.class, Object.class, "c");
    private volatile ofi b;
    private volatile Object c = ock.a;

    public oce(ofi ofiVar) {
        this.b = ofiVar;
    }

    private final Object writeReplace() {
        return new obv(a());
    }

    @Override // defpackage.obx
    public final Object a() {
        Object obj = this.c;
        if (obj != ock.a) {
            return obj;
        }
        ofi ofiVar = this.b;
        if (ofiVar != null) {
            Object a2 = ofiVar.a();
            if (a.h(a, this, ock.a, a2)) {
                this.b = null;
                return a2;
            }
        }
        return this.c;
    }

    @Override // defpackage.obx
    public final boolean b() {
        throw null;
    }

    public final String toString() {
        if (this.c != ock.a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
