package defpackage;
/* compiled from: PG */
/* renamed from: hyb  reason: default package */
/* loaded from: classes.dex */
public final class hyb extends hyc {
    private final hvj a;

    public hyb(hvj hvjVar) {
        this.a = hvjVar;
    }

    @Override // defpackage.hyd
    public final int b() {
        return 1;
    }

    @Override // defpackage.hyc, defpackage.hyd
    public final hvj d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hyd) {
            hyd hydVar = (hyd) obj;
            if (hydVar.b() == 1 && this.a.equals(hydVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
