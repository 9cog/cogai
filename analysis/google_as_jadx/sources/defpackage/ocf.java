package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ocf  reason: default package */
/* loaded from: classes.dex */
public final class ocf implements Serializable, obx {
    private ofi a;
    private volatile Object b = ock.a;
    private final Object c = this;

    public /* synthetic */ ocf(ofi ofiVar) {
        this.a = ofiVar;
    }

    private final Object writeReplace() {
        return new obv(a());
    }

    @Override // defpackage.obx
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        if (obj2 != ock.a) {
            return obj2;
        }
        synchronized (this.c) {
            obj = this.b;
            if (obj == ock.a) {
                ofi ofiVar = this.a;
                ogo.b(ofiVar);
                obj = ofiVar.a();
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }

    @Override // defpackage.obx
    public final boolean b() {
        if (this.b != ock.a) {
            return true;
        }
        return false;
    }

    public final String toString() {
        if (b()) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
