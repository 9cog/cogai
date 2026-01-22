package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: lnm  reason: default package */
/* loaded from: classes.dex */
abstract class lnm implements lnk {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lnk) {
            lnk lnkVar = (lnk) obj;
            if (a.m(b(), lnkVar.b()) && a.m(a(), lnkVar.a()) && a.m(c(), lnkVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a(), c()});
    }

    public final String toString() {
        String valueOf = String.valueOf(b());
        String valueOf2 = String.valueOf(a());
        String valueOf3 = String.valueOf(c());
        return "(" + valueOf + "," + valueOf2 + ")=" + valueOf3;
    }
}
