package defpackage;
/* compiled from: PG */
/* renamed from: hsz  reason: default package */
/* loaded from: classes.dex */
public final class hsz {
    public final float a;
    public final float b;

    public hsz() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsz) {
            hsz hszVar = (hsz) obj;
            if (Float.floatToIntBits(0.0f) == Float.floatToIntBits(0.0f) && Float.floatToIntBits(0.0f) == Float.floatToIntBits(0.0f)) {
                if (Float.floatToIntBits(this.a) == Float.floatToIntBits(hszVar.a)) {
                    if (Float.floatToIntBits(this.b) == Float.floatToIntBits(hszVar.b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int floatToIntBits = Float.floatToIntBits(0.0f) ^ ((Float.floatToIntBits(0.0f) ^ 1000003) * 1000003);
        return Float.floatToIntBits(this.b) ^ (((floatToIntBits * 1000003) ^ Float.floatToIntBits(this.a)) * 1000003);
    }

    public final String toString() {
        return "Calibration{biasXCm=0.0, biasYCm=0.0, scaleX=" + this.a + ", scaleY=" + this.b + "}";
    }

    public hsz(byte[] bArr) {
        this.a = 1.0f;
        this.b = 1.0f;
    }
}
