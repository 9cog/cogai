package defpackage;
/* compiled from: PG */
/* renamed from: gxc  reason: default package */
/* loaded from: classes.dex */
final class gxc {
    public final boolean a;
    public final boolean b;

    public gxc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gxc) {
            gxc gxcVar = (gxc) obj;
            if (this.a == gxcVar.a && this.b == gxcVar.b) {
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
        return "IndividualChatPair{individualChat=" + this.a + ", receivedOnly=" + this.b + "}";
    }

    public gxc(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
