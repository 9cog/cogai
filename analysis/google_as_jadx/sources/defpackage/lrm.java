package defpackage;

import java.util.Collections;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: lrm  reason: default package */
/* loaded from: classes.dex */
public final class lrm {
    public static final Comparator a = new lrh(1);
    public static final lrm b = new lrm(new lrk(Collections.emptyList()));
    public final lrk c;

    public lrm(lrk lrkVar) {
        this.c = lrkVar;
    }

    public final boolean a() {
        return this.c.isEmpty();
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof lrm) && ((lrm) obj).c.equals(this.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ~this.c.hashCode();
    }

    public final String toString() {
        return this.c.toString();
    }
}
