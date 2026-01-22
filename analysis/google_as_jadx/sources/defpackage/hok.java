package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: hok  reason: default package */
/* loaded from: classes.dex */
public final class hok implements hjn {
    public static final hok b = new hok();
    private final boolean c = false;
    private final boolean d = false;
    private final String e = null;
    private final boolean f = false;
    private final boolean i = false;
    private final String g = null;
    private final String h = null;
    private final Long j = null;
    private final Long k = null;

    private hok() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hok)) {
            return false;
        }
        hok hokVar = (hok) obj;
        boolean z = hokVar.c;
        boolean z2 = hokVar.d;
        String str = hokVar.e;
        if (a.m(null, null)) {
            boolean z3 = hokVar.f;
            boolean z4 = hokVar.i;
            String str2 = hokVar.g;
            if (a.m(null, null)) {
                String str3 = hokVar.h;
                if (a.m(null, null)) {
                    Long l = hokVar.j;
                    if (a.m(null, null)) {
                        Long l2 = hokVar.k;
                        if (a.m(null, null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{false, false, null, false, false, null, null, null, null});
    }
}
