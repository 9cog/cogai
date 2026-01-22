package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: jbi  reason: default package */
/* loaded from: classes.dex */
public final class jbi extends hjl {
    public final String b;
    private final List c;

    public jbi(List list) {
        ogo.e(list, "failingChecks");
        this.c = list;
        this.b = list.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jbi) && ogo.i(this.c, ((jbi) obj).c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "Fail(failingChecks=" + this.c + ")";
    }
}
