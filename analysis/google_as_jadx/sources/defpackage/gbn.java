package defpackage;

import java.util.Set;
/* compiled from: PG */
/* renamed from: gbn  reason: default package */
/* loaded from: classes.dex */
public final class gbn {
    private final gbk a;
    private final Set b;

    public gbn(gbk gbkVar, Set set) {
        ogo.e(gbkVar, "clientId");
        ogo.e(set, "desiredAffinityLabels");
        this.a = gbkVar;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gbn)) {
            return false;
        }
        gbn gbnVar = (gbn) obj;
        if (this.a == gbnVar.a && ogo.i(this.b, gbnVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + ((lmi) this.b).c;
    }

    public final String toString() {
        return "Options(clientId=" + this.a + ", desiredAffinityLabels=" + this.b + ")";
    }
}
