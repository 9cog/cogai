package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lhs  reason: default package */
/* loaded from: classes.dex */
final class lhs implements Serializable {
    final lht a;

    public lhs(lht lhtVar) {
        this.a = lhtVar;
    }

    Object readResolve() {
        return this.a.f();
    }
}
