package defpackage;
/* compiled from: PG */
/* renamed from: hik  reason: default package */
/* loaded from: classes.dex */
public final class hik {
    public final boolean a;

    public hik() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof hik) && this.a == ((hik) obj).a) {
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
        return "PcsSurveyConfig{enableSurvey=" + this.a + "}";
    }

    public hik(boolean z) {
        this.a = z;
    }
}
