package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: ohk  reason: default package */
/* loaded from: classes.dex */
public class ohk implements Iterable, ogz {
    public final long b;
    public final long a = 0;
    private final long c = 1;

    public ohk(long j) {
        this.b = j;
    }

    public boolean a() {
        if (this.b < 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ohk)) {
            return false;
        }
        if (a() && ((ohk) obj).a()) {
            return true;
        }
        ohk ohkVar = (ohk) obj;
        long j = ohkVar.a;
        if (this.b != ohkVar.b) {
            return false;
        }
        long j2 = ohkVar.c;
        return true;
    }

    public int hashCode() {
        if (a()) {
            return -1;
        }
        long j = this.b;
        return (int) (((j ^ (j >>> 32)) * 31) + 1);
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new odi(this.b);
    }

    public String toString() {
        return "0.." + this.b + " step 1";
    }
}
