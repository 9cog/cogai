package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lga  reason: default package */
/* loaded from: classes.dex */
final class lga implements Serializable {
    private static final long serialVersionUID = 0;
    final lgh a;

    public lga(lgh lghVar) {
        this.a = lghVar;
    }

    Object readResolve() {
        return this.a.w();
    }
}
