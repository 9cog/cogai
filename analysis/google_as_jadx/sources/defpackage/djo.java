package defpackage;
/* compiled from: PG */
/* renamed from: djo  reason: default package */
/* loaded from: classes.dex */
final class djo {
    public final int a;
    public final int b;

    public djo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof djo) {
            djo djoVar = (djo) obj;
            if (this.a == djoVar.a && this.b == djoVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SplitTranscriptionInfo{aggregateWordCount=" + this.a + ", itemIndex=" + this.b + "}";
    }

    public djo(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
