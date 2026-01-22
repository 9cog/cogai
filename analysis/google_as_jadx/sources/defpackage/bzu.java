package defpackage;
/* compiled from: PG */
/* renamed from: bzu  reason: default package */
/* loaded from: classes.dex */
public final class bzu {
    public final boolean a;
    public final boolean b;

    public bzu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bzu) {
            bzu bzuVar = (bzu) obj;
            if (this.a == bzuVar.a && this.b == bzuVar.b) {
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
        return "AutofillSettings{autofillEnabled=" + this.a + ", smartReplyEnabled=" + this.b + "}";
    }

    public bzu(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
