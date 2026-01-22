package defpackage;
/* compiled from: PG */
/* renamed from: exa  reason: default package */
/* loaded from: classes.dex */
public final class exa {
    private final int a;
    private final int b;

    public exa(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof exa)) {
            return false;
        }
        exa exaVar = (exa) obj;
        if (this.a == exaVar.a && this.b == exaVar.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return "Span(xSpan=" + this.a + ", ySpan=" + this.b + ")";
    }
}
