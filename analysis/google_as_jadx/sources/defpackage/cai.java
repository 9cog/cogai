package defpackage;

import java.util.Map;
/* compiled from: PG */
/* renamed from: cai  reason: default package */
/* loaded from: classes.dex */
public final class cai {
    public final Map a;
    public final Map b;

    public cai(Map map, Map map2) {
        this.a = map;
        this.b = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cai)) {
            return false;
        }
        cai caiVar = (cai) obj;
        if (ogo.i(this.a, caiVar.a) && ogo.i(this.b, caiVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "CandidateProviderModelStatus(providerToStatus=" + this.a + ", providerToUnsafeCandidateCount=" + this.b + ")";
    }
}
