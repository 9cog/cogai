package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lhn  reason: default package */
/* loaded from: classes.dex */
final class lhn implements Serializable {
    final lhp a;

    public lhn(lhp lhpVar) {
        this.a = lhpVar;
    }

    Object readResolve() {
        return this.a.c();
    }
}
