package defpackage;
/* compiled from: PG */
/* renamed from: fvi  reason: default package */
/* loaded from: classes.dex */
public final class fvi extends fvj {
    public final String a;

    public fvi(String str) {
        this.a = str;
    }

    @Override // defpackage.fvj
    public final String a() {
        return this.a;
    }

    @Override // defpackage.fvj
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof fvi) && ogo.i(this.a, ((fvi) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LocusId(id=" + this.a + ")";
    }
}
