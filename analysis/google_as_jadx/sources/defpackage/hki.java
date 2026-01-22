package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hki  reason: default package */
/* loaded from: classes.dex */
public final class hki {
    public final icq a;
    private final int b;
    private final hjn c;
    private final String d;

    public hki(icq icqVar, hjn hjnVar, String str) {
        this.a = icqVar;
        this.c = hjnVar;
        this.d = str;
        this.b = Arrays.hashCode(new Object[]{icqVar, hjnVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hki)) {
            return false;
        }
        hki hkiVar = (hki) obj;
        if (!a.m(this.a, hkiVar.a) || !a.m(this.c, hkiVar.c) || !a.m(this.d, hkiVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b;
    }
}
