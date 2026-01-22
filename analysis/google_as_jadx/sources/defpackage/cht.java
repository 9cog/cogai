package defpackage;
/* compiled from: PG */
/* renamed from: cht  reason: default package */
/* loaded from: classes.dex */
public final class cht {
    public final chz a;
    public final int b;
    public final boolean c;

    public cht() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cht) {
            cht chtVar = (cht) obj;
            if (this.a.equals(chtVar.a) && this.b == chtVar.b && this.c == chtVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() ^ 1000003;
        if (true != this.c) {
            i = 1237;
        } else {
            i = 1231;
        }
        return ((this.b ^ (hashCode * 1000003)) * 1000003) ^ i;
    }

    public final String toString() {
        String obj = this.a.toString();
        return "VocalBurstPosition{soundEventLabel=" + obj + ", position=" + this.b + ", isPlural=" + this.c + "}";
    }

    public cht(chz chzVar, int i, boolean z) {
        if (chzVar == null) {
            throw new NullPointerException("Null soundEventLabel");
        }
        this.a = chzVar;
        this.b = i;
        this.c = z;
    }
}
