package defpackage;
/* compiled from: PG */
/* renamed from: dfg  reason: default package */
/* loaded from: classes.dex */
final class dfg {
    public final int a;
    public final int b;

    public dfg() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dfg) {
            dfg dfgVar = (dfg) obj;
            if (this.a == dfgVar.a && this.b == dfgVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AudioDataStats{audioBufferSize=" + this.a + ", audioBufferZerosCount=" + this.b + "}";
    }

    public dfg(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
