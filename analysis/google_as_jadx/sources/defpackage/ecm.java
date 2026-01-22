package defpackage;

import java.util.Collection;
/* compiled from: PG */
/* renamed from: ecm  reason: default package */
/* loaded from: classes.dex */
public final class ecm {
    public static final ecm a;
    public final lhz b;
    public final lhz c;

    static {
        lmi lmiVar = lmi.a;
        a = b(lmiVar, lmiVar);
    }

    public ecm() {
        throw null;
    }

    public static ecm a(Collection collection) {
        return b(collection, lmi.a);
    }

    public static ecm b(Collection collection, Collection collection2) {
        return new ecm(lhz.G(collection), lhz.G(collection2));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ecm) {
            ecm ecmVar = (ecm) obj;
            if (this.b.equals(ecmVar.b) && this.c.equals(ecmVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        lhz lhzVar = this.c;
        String obj = this.b.toString();
        String obj2 = lhzVar.toString();
        return "AllowlistSpec{packages=" + obj + ", components=" + obj2 + "}";
    }

    public ecm(lhz lhzVar, lhz lhzVar2) {
        if (lhzVar == null) {
            throw new NullPointerException("Null packages");
        }
        this.b = lhzVar;
        if (lhzVar2 != null) {
            this.c = lhzVar2;
            return;
        }
        throw new NullPointerException("Null components");
    }
}
