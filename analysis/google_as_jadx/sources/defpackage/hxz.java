package defpackage;
/* compiled from: PG */
/* renamed from: hxz  reason: default package */
/* loaded from: classes.dex */
public final class hxz extends hyc {
    private final hug a;

    public hxz(hug hugVar) {
        this.a = hugVar;
    }

    @Override // defpackage.hyc, defpackage.hyd
    public final hug a() {
        return this.a;
    }

    @Override // defpackage.hyd
    public final int b() {
        return 3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hyd) {
            hyd hydVar = (hyd) obj;
            if (hydVar.b() == 3 && this.a.equals(hydVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
