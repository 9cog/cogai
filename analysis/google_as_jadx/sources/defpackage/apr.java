package defpackage;
/* compiled from: PG */
/* renamed from: apr  reason: default package */
/* loaded from: classes.dex */
public final class apr extends yf {
    public final apa a;

    public apr(apa apaVar) {
        this.a = apaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.a.equals(((apr) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return 3000893 + this.a.hashCode();
    }

    public final String toString() {
        return "Success {mOutputData=" + this.a + '}';
    }

    public apr() {
        this(apa.a);
    }
}
