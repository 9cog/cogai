package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: obv  reason: default package */
/* loaded from: classes.dex */
public final class obv implements Serializable, obx {
    private final Object a;

    public obv(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.obx
    public final Object a() {
        return this.a;
    }

    @Override // defpackage.obx
    public final boolean b() {
        throw null;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
