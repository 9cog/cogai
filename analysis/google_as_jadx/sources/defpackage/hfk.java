package defpackage;
/* compiled from: PG */
/* renamed from: hfk  reason: default package */
/* loaded from: classes.dex */
public final class hfk {
    public final boolean a;
    private final boolean b;
    private final int c;

    public hfk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hfk) {
            hfk hfkVar = (hfk) obj;
            if (this.b == hfkVar.b && this.c == hfkVar.c && this.a == hfkVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 1237;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i3 = this.c;
        if (true == this.a) {
            i2 = 1231;
        }
        return ((((i ^ 1000003) * 1000003) ^ i3) * 1000003) ^ i2;
    }

    public final String toString() {
        return "PcsHttpConfig{onReadyHandlerEnabled=" + this.b + ", ipcStreamingThrottleMs=" + this.c + ", writeToPfd=" + this.a + "}";
    }

    public hfk(boolean z, int i, boolean z2) {
        this.b = z;
        this.c = i;
        this.a = z2;
    }
}
