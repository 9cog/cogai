package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: lhv  reason: default package */
/* loaded from: classes.dex */
final class lhv implements Serializable {
    private final lgq a;

    public lhv(lgq lgqVar) {
        this.a = lgqVar;
    }

    Object readResolve() {
        if (this.a.isEmpty()) {
            return lhw.a;
        }
        if (hie.T(this.a, lgq.m(llu.a))) {
            return lhw.b;
        }
        return new lhw(this.a);
    }
}
