package defpackage;

import java.util.Arrays;
/* compiled from: PG */
/* renamed from: bql  reason: default package */
/* loaded from: classes.dex */
public final class bql {
    public final lgq a;

    public bql() {
        throw null;
    }

    public static bql a(dyt... dytVarArr) {
        lgq j = lgq.j(Arrays.asList(dytVarArr));
        if (j != null) {
            return new bql(j);
        }
        throw new IllegalStateException("Missing required properties: annotatorTriggers");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bql) {
            return hie.T(this.a, ((bql) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return "AnnotatorTrigger{annotatorTriggers=" + valueOf + "}";
    }

    public bql(lgq lgqVar) {
        this.a = lgqVar;
    }
}
