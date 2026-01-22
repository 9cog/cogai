package defpackage;
/* compiled from: PG */
/* renamed from: cex  reason: default package */
/* loaded from: classes.dex */
public final class cex {
    public final int a;
    public final int b;

    public cex() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cex) {
            cex cexVar = (cex) obj;
            if (this.a == cexVar.a && this.b == cexVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AudioRecordingInfo{clientAudioSource=" + this.a + ", clientUid=" + this.b + "}";
    }

    public cex(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
