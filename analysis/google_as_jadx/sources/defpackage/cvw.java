package defpackage;
/* compiled from: PG */
/* renamed from: cvw  reason: default package */
/* loaded from: classes.dex */
public final class cvw {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final float d;

    public cvw() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cvw) {
            cvw cvwVar = (cvw) obj;
            if (this.a == cvwVar.a && this.b == cvwVar.b && this.c == cvwVar.c) {
                if (Float.floatToIntBits(this.d) == Float.floatToIntBits(cvwVar.d)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 1237;
        if (true != this.a) {
            i = 1237;
        } else {
            i = 1231;
        }
        if (true != this.b) {
            i2 = 1237;
        } else {
            i2 = 1231;
        }
        int i4 = i ^ 1000003;
        if (true == this.c) {
            i3 = 1231;
        }
        return Float.floatToIntBits(this.d) ^ (((((i4 * 1000003) ^ i2) * 1000003) ^ i3) * 1000003);
    }

    public final String toString() {
        return "TimelineFuserConfigParams{vocalBurstStyleEnabled=" + this.a + ", ambientSoundLabelEnabled=" + this.b + ", emotionIntensityEnabled=" + this.c + ", emotionIntensityThreshold=" + this.d + "}";
    }

    public cvw(boolean z, boolean z2, boolean z3, float f) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = f;
    }
}
