package defpackage;
/* compiled from: PG */
/* renamed from: gyq  reason: default package */
/* loaded from: classes.dex */
public final class gyq {
    public final boolean a;
    public final boolean b;

    public gyq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gyq) {
            gyq gyqVar = (gyq) obj;
            if (this.a == gyqVar.a && this.b == gyqVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true == this.b) {
            i2 = 1231;
        }
        return ((i ^ 1000003) * 1000003) ^ i2;
    }

    public final String toString() {
        return "NewMessageFlags{hasNewMessage=" + this.a + ", isScroll=" + this.b + "}";
    }

    public gyq(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
