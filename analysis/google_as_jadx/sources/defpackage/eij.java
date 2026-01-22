package defpackage;
/* compiled from: PG */
/* renamed from: eij  reason: default package */
/* loaded from: classes.dex */
public final class eij {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;

    public eij() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eij) {
            eij eijVar = (eij) obj;
            if (this.a == eijVar.a && this.b == eijVar.b && this.c == eijVar.c && this.d == eijVar.d) {
                return true;
            }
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
        return this.d ^ ((((((i ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        return "MddConfig{enableScheduledTasks=" + this.a + ", defaultLogSampleInterval=" + this.b + ", groupStatsLogSampleInterval=" + this.c + ", storageStatsLogSampleInterval=" + this.d + "}";
    }

    public eij(boolean z, int i, int i2, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }
}
