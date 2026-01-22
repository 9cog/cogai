package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hkt  reason: default package */
/* loaded from: classes.dex */
public final class hkt {
    public final hki a;
    public final hiv b;

    public hkt(hki hkiVar, hiv hivVar) {
        this.a = hkiVar;
        this.b = hivVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof hkt)) {
            hkt hktVar = (hkt) obj;
            if (a.m(this.a, hktVar.a) && a.m(this.b, hktVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        grx.p("key", this.a, arrayList);
        grx.p("feature", this.b, arrayList);
        return grx.o(arrayList, this);
    }
}
