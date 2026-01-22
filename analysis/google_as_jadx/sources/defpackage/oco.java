package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: oco  reason: default package */
/* loaded from: classes.dex */
public final class oco implements Serializable, obx {
    private ofi a;
    private Object b = ock.a;

    public oco(ofi ofiVar) {
        this.a = ofiVar;
    }

    private final Object writeReplace() {
        return new obv(a());
    }

    @Override // defpackage.obx
    public final Object a() {
        if (this.b == ock.a) {
            ofi ofiVar = this.a;
            ogo.b(ofiVar);
            this.b = ofiVar.a();
            this.a = null;
        }
        return this.b;
    }

    @Override // defpackage.obx
    public final boolean b() {
        throw null;
    }

    public final String toString() {
        if (this.b != ock.a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
