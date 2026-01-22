package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: iwh  reason: default package */
/* loaded from: classes.dex */
public final class iwh {
    public final inq a;
    public final Set b;

    public iwh(inq inqVar, Set set) {
        this.a = inqVar;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwh)) {
            return false;
        }
        iwh iwhVar = (iwh) obj;
        if (ogo.i(this.a, iwhVar.a) && ogo.i(this.b, iwhVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "PackSetWithClientIds(packSet=" + this.a + ", clientIds=" + this.b + ")";
    }
}
