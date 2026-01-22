package defpackage;
/* compiled from: PG */
/* renamed from: hya  reason: default package */
/* loaded from: classes.dex */
public final class hya extends hyc {
    private final man a;

    public hya(man manVar) {
        this.a = manVar;
    }

    @Override // defpackage.hyd
    public final int b() {
        return 2;
    }

    @Override // defpackage.hyc, defpackage.hyd
    public final man c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hyd) {
            hyd hydVar = (hyd) obj;
            if (hydVar.b() == 2 && this.a.equals(hydVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
