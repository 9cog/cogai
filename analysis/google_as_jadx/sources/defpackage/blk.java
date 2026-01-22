package defpackage;
/* compiled from: PG */
/* renamed from: blk  reason: default package */
/* loaded from: classes.dex */
public final class blk {
    public final String a;
    public final long b;

    public blk(String str, long j) {
        ogo.e(str, "tableName");
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof blk)) {
            return false;
        }
        blk blkVar = (blk) obj;
        if (ogo.i(this.a, blkVar.a) && this.b == blkVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + a.l(this.b);
    }

    public final String toString() {
        return "ActionInvocationMeta(tableName=" + this.a + ", lastUpdatedTimeInMillis=" + this.b + ")";
    }
}
