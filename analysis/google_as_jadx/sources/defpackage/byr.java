package defpackage;
/* compiled from: PG */
/* renamed from: byr  reason: default package */
/* loaded from: classes.dex */
public final class byr {
    public final boolean a;

    public byr() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof byr) && this.a == ((byr) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        return i ^ 1000003;
    }

    public final String toString() {
        return "UserInteractionInfo{userInteractionDetected=" + this.a + "}";
    }

    public byr(boolean z) {
        this.a = z;
    }
}
