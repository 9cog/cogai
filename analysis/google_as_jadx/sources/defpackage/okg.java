package defpackage;
/* compiled from: PG */
/* renamed from: okg  reason: default package */
/* loaded from: classes.dex */
public final class okg extends oec {
    public static final omn b = new omn();
    public final String a;

    public okg(String str) {
        super(b);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof okg) && ogo.i(this.a, ((okg) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CoroutineName(" + this.a + ")";
    }
}
