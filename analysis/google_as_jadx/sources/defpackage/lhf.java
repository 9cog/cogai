package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lhf  reason: default package */
/* loaded from: classes.dex */
final class lhf implements Serializable {
    private static final long serialVersionUID = 0;
    final lgy a;

    public lhf(lgy lgyVar) {
        this.a = lgyVar;
    }

    Object readResolve() {
        return this.a.values();
    }
}
