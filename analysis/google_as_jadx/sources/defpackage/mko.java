package defpackage;
/* compiled from: PG */
/* renamed from: mko  reason: default package */
/* loaded from: classes.dex */
public final class mko {
    private final int a;

    public mko() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof mko) && this.a == ((mko) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a ^ 1000003;
    }

    public final String toString() {
        return "Permissions{readContacts=" + this.a + "}";
    }

    public mko(int i) {
        this.a = i;
    }
}
