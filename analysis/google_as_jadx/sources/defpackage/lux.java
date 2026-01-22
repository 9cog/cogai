package defpackage;
/* compiled from: PG */
/* renamed from: lux  reason: default package */
/* loaded from: classes.dex */
class lux extends luy {
    final int a;

    public lux(int i) {
        this.a = luy.i(i);
    }

    @Override // defpackage.luy
    public final boolean bx(int i) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aj(z, "%s (%s) must be >= 0", "tries", i);
        if (i < this.a) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lux) || this.a != ((lux) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
