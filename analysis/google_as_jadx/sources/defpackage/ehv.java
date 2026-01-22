package defpackage;
/* compiled from: PG */
/* renamed from: ehv  reason: default package */
/* loaded from: classes.dex */
public final class ehv {
    public final int a;
    public final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;

    public ehv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ehv) {
            ehv ehvVar = (ehv) obj;
            if (this.a == ehvVar.a && this.b == ehvVar.b && this.c == ehvVar.c && this.d == ehvVar.d && this.e == ehvVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 1237;
        if (true != this.b) {
            i = 1237;
        } else {
            i = 1231;
        }
        int i5 = this.a;
        if (true != this.c) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i6 = i ^ ((i5 ^ 1000003) * 1000003);
        if (true != this.d) {
            i3 = 1237;
        } else {
            i3 = 1231;
        }
        int i7 = ((((i6 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003;
        if (true == this.e) {
            i4 = 1231;
        }
        return i7 ^ i4;
    }

    public final String toString() {
        return "FeedbackConfig{silentFeedbackCrashRate=" + this.a + ", enableUncaughtExceptionCounter=" + this.b + ", enableGmsSilentFeedback=" + this.c + ", enableGmsSilentFeedbackAsDefaultExceptionHandler=" + this.d + ", enableDebugHprofDumps=" + this.e + "}";
    }

    public ehv(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }
}
