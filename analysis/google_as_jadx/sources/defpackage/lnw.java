package defpackage;

import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: lnw  reason: default package */
/* loaded from: classes.dex */
final class lnw {
    public final int a;
    public final TimeUnit b;

    public lnw(int i, TimeUnit timeUnit) {
        this.a = i;
        lre.m(timeUnit, "time unit");
        this.b = timeUnit;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lnw) {
            lnw lnwVar = (lnw) obj;
            if (this.a == lnwVar.a && this.b == lnwVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        return this.b.hashCode() ^ (i * 37);
    }

    public final String toString() {
        String obj = this.b.toString();
        return this.a + " " + obj;
    }
}
