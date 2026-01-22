package defpackage;
/* compiled from: PG */
/* renamed from: ohj  reason: default package */
/* loaded from: classes.dex */
public final class ohj extends ohi {
    public static final ohj d = new ohj(1, 0);

    public ohj(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.ohi
    public final boolean a() {
        if (this.a > this.b) {
            return true;
        }
        return false;
    }

    public final Integer b() {
        return Integer.valueOf(this.b);
    }

    public final Integer c() {
        return Integer.valueOf(this.a);
    }

    @Override // defpackage.ohi
    public final boolean equals(Object obj) {
        if (!(obj instanceof ohj)) {
            return false;
        }
        if (a() && ((ohj) obj).a()) {
            return true;
        }
        ohj ohjVar = (ohj) obj;
        if (this.a != ohjVar.a || this.b != ohjVar.b) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ohi
    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    @Override // defpackage.ohi
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
