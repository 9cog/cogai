package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lhb  reason: default package */
/* loaded from: classes.dex */
final class lhb implements Serializable {
    private static final long serialVersionUID = 0;
    final lgy a;

    public lhb(lgy lgyVar) {
        this.a = lgyVar;
    }

    Object readResolve() {
        return this.a.keySet();
    }
}
