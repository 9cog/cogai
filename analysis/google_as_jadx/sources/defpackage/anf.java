package defpackage;
/* compiled from: PG */
/* renamed from: anf  reason: default package */
/* loaded from: classes.dex */
public class anf {
    public static final anf b = new ane(1.0f);
    public static final anf c = new anf("hinge");
    private final String a;

    public anf(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof anf)) {
            return false;
        }
        return ogo.i(this.a, ((anf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }

    public anf() {
        this("hinge");
    }
}
