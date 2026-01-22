package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: izm  reason: default package */
/* loaded from: classes.dex */
public final class izm extends hie {
    private final String c;
    private final List d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public izm(String str, List list) {
        super(null);
        ogo.e(list, "possibleValues");
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof izm)) {
            return false;
        }
        izm izmVar = (izm) obj;
        if (ogo.i(this.c, izmVar.c) && ogo.i(this.d, izmVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "Enum(name=" + this.c + ", possibleValues=" + this.d + ")";
    }
}
