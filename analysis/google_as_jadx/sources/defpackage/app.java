package defpackage;
/* compiled from: PG */
/* renamed from: app  reason: default package */
/* loaded from: classes.dex */
public final class app extends yf {
    public final apa a = apa.a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.a.equals(((app) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return 3000831 + this.a.hashCode();
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
