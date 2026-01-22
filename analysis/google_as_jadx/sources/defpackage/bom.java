package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: bom  reason: default package */
/* loaded from: classes.dex */
public final class bom {
    public final Set a;

    public bom(Set set) {
        ogo.e(set, "slots");
        this.a = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bom) && ogo.i(this.a, ((bom) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TargetSlots(slots=" + this.a + ")";
    }
}
