package defpackage;
/* compiled from: PG */
/* renamed from: ohl  reason: default package */
/* loaded from: classes.dex */
public final class ohl extends ohk {
    public ohl(long j) {
        super(j);
    }

    @Override // defpackage.ohk
    public final boolean a() {
        if (this.b < 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.ohk
    public final boolean equals(Object obj) {
        if (!(obj instanceof ohl)) {
            return false;
        }
        if (a() && ((ohl) obj).a()) {
            return true;
        }
        ohl ohlVar = (ohl) obj;
        long j = ohlVar.a;
        if (this.b != ohlVar.b) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ohk
    public final int hashCode() {
        if (a()) {
            return -1;
        }
        long j = this.b;
        return (int) (j ^ (j >>> 32));
    }

    @Override // defpackage.ohk
    public final String toString() {
        return "0.." + this.b;
    }
}
