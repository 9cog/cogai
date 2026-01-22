package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ltn  reason: default package */
/* loaded from: classes.dex */
public final class ltn extends lsq implements Serializable {
    public static final lta a = new ltn(ltd.a);
    private static final long serialVersionUID = 0;
    private final int b;

    public ltn(int i) {
        this.b = i;
    }

    @Override // defpackage.lsq, defpackage.lta
    public final ltb c() {
        return new ltm(this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ltn) || this.b != ((ltn) obj).b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b ^ getClass().hashCode();
    }

    public final String toString() {
        return "Hashing.murmur3_128(" + this.b + ")";
    }
}
