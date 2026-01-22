package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lgz  reason: default package */
/* loaded from: classes.dex */
final class lgz implements Serializable {
    private static final long serialVersionUID = 0;
    final lgy a;

    public lgz(lgy lgyVar) {
        this.a = lgyVar;
    }

    Object readResolve() {
        return this.a.entrySet();
    }
}
