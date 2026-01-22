package defpackage;
/* compiled from: PG */
/* renamed from: cei  reason: default package */
/* loaded from: classes.dex */
public final class cei {
    public final chz a;
    public final int b;
    public final float c;

    public cei() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cei) {
            cei ceiVar = (cei) obj;
            if (this.a.equals(ceiVar.a) && this.b == ceiVar.b) {
                if (Float.floatToIntBits(this.c) == Float.floatToIntBits(ceiVar.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        float f = this.c;
        return ((this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003)) * 1000003) ^ Float.floatToIntBits(f);
    }

    public final String toString() {
        String obj = this.a.toString();
        return "LabelMetadata{label=" + obj + ", index=" + this.b + ", confidenceThreshold=" + this.c + "}";
    }

    public cei(chz chzVar, int i, float f) {
        if (chzVar == null) {
            throw new NullPointerException("Null label");
        }
        this.a = chzVar;
        this.b = i;
        this.c = f;
    }
}
