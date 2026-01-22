package defpackage;

import j$.time.Instant;
/* compiled from: PG */
/* renamed from: eyj  reason: default package */
/* loaded from: classes.dex */
public final class eyj extends eyk {
    private final Instant a;

    public eyj(Instant instant) {
        ogo.e(instant, "triggerTime");
        this.a = instant;
    }

    @Override // defpackage.ewl
    public final Instant b() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        eyk eykVar = (eyk) obj;
        ogo.e(eykVar, "other");
        if (eykVar instanceof eyj) {
            return this.a.compareTo(((eyj) eykVar).a);
        }
        return -1;
    }

    @Override // defpackage.ewl
    public final byte[] d() {
        mns createBuilder = fgn.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgn fgnVar = (fgn) createBuilder.b;
        fgnVar.b |= 1;
        fgnVar.c = false;
        long epochMilli = this.a.toEpochMilli();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fgn fgnVar2 = (fgn) createBuilder.b;
        fgnVar2.b |= 4;
        fgnVar2.e = epochMilli;
        mnz m = createBuilder.m();
        ogo.d(m, "build(...)");
        return ((fgn) m).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eyj) && ogo.i(this.a, ((eyj) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Disconnected(triggerTime=" + this.a + ")";
    }
}
