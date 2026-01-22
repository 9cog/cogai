package defpackage;
/* compiled from: PG */
/* renamed from: ant  reason: default package */
/* loaded from: classes.dex */
public final class ant {
    public final ang a;

    public ant(ang angVar) {
        ogo.e(angVar, "bounds");
        this.a = angVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ant)) {
            return false;
        }
        return ogo.i(this.a, ((ant) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ant: {bounds=" + this.a + '}';
    }

    public ant() {
        this(ang.a);
    }
}
