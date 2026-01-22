package defpackage;

import j$.util.Objects;
/* compiled from: PG */
/* renamed from: ozu  reason: default package */
/* loaded from: classes.dex */
public final class ozu {
    public final ozv a;
    public final ozv b;
    public final ozv c;

    public ozu() {
        ozv ozvVar = new ozv();
        ozv ozvVar2 = new ozv();
        ozv ozvVar3 = new ozv();
        this.a = ozvVar;
        this.b = ozvVar2;
        this.c = ozvVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozu)) {
            return false;
        }
        ozu ozuVar = (ozu) obj;
        if (Objects.equals(this.a, ozuVar.a) && Objects.equals(this.b, ozuVar.b) && Objects.equals(this.c, ozuVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }

    public final String toString() {
        return String.format("%,d files, %,d directories, %,d bytes", Long.valueOf(this.c.a), Long.valueOf(this.b.a), Long.valueOf(this.a.a));
    }
}
