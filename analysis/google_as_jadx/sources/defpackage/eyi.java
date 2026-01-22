package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eyi  reason: default package */
/* loaded from: classes.dex */
public final class eyi extends eyk {
    public final Instant a;
    private final String c;

    public eyi(String str, Instant instant) {
        ogo.e(str, "deviceAddress");
        ogo.e(instant, "triggerTime");
        this.c = str;
        this.a = instant;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        int i;
        eyk eykVar = (eyk) obj;
        ogo.e(eykVar, "other");
        if (eykVar instanceof eyi) {
            i = this.c.compareTo(((eyi) eykVar).c);
        } else {
            i = 1;
        }
        if (i == 0) {
            return this.a.compareTo(eykVar.b());
        }
        return i;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgn.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        String str = this.c;
        mnz mnzVar = createBuilder.b;
        fgn fgnVar = (fgn) mnzVar;
        str.getClass();
        fgnVar.b |= 2;
        fgnVar.d = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        fgn fgnVar2 = (fgn) createBuilder.b;
        fgnVar2.b |= 1;
        fgnVar2.c = true;
        long epochMilli = this.a.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgn fgnVar3 = (fgn) createBuilder.b;
        fgnVar3.b |= 4;
        fgnVar3.e = epochMilli;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgn) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyi)) {
            return false;
        }
        eyi eyiVar = (eyi) obj;
        if (ogo.i(this.c, eyiVar.c) && ogo.i(this.a, eyiVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "Connected(deviceAddress=" + this.c + ", triggerTime=" + this.a + ")";
    }
}
