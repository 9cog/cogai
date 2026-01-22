package defpackage;
/* compiled from: PG */
/* renamed from: brh  reason: default package */
/* loaded from: classes.dex */
public final class brh extends brg {
    private volatile transient int d;
    private volatile transient boolean e;

    public brh(bre breVar, bql bqlVar, brf brfVar) {
        super(breVar, bqlVar, brfVar);
    }

    @Override // defpackage.brg
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof brh) && hashCode() == obj.hashCode()) {
            if (this != obj) {
                if (obj instanceof brg) {
                    brg brgVar = (brg) obj;
                    if (!this.a.equals(brgVar.a) || !this.b.equals(brgVar.b) || !this.c.equals(brgVar.c)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.brg
    public final int hashCode() {
        if (!this.e) {
            synchronized (this) {
                if (!this.e) {
                    this.d = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
                    this.e = true;
                }
            }
        }
        return this.d;
    }
}
