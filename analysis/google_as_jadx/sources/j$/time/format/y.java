package j$.time.format;

import j$.time.ZoneId;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.TemporalAccessor;
/* loaded from: classes2.dex */
final class y implements TemporalAccessor {
    final /* synthetic */ ChronoLocalDate a;
    final /* synthetic */ TemporalAccessor b;
    final /* synthetic */ j$.time.chrono.m c;
    final /* synthetic */ ZoneId d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(ChronoLocalDate chronoLocalDate, TemporalAccessor temporalAccessor, j$.time.chrono.m mVar, ZoneId zoneId) {
        this.a = chronoLocalDate;
        this.b = temporalAccessor;
        this.c = mVar;
        this.d = zoneId;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.a;
        if (chronoLocalDate != null && oVar.J()) {
            return chronoLocalDate.A(oVar);
        }
        return this.b.A(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.e()) {
            return this.c;
        }
        if (pVar == j$.time.temporal.k.l()) {
            return this.d;
        }
        if (pVar == j$.time.temporal.k.j()) {
            return this.b.G(pVar);
        }
        return pVar.h(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.a;
        if (chronoLocalDate != null && oVar.J()) {
            return chronoLocalDate.g(oVar);
        }
        return this.b.g(oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ int r(j$.time.temporal.o oVar) {
        return j$.time.temporal.k.a(this, oVar);
    }

    public final String toString() {
        String str;
        String valueOf = String.valueOf(this.b);
        String str2 = "";
        j$.time.chrono.m mVar = this.c;
        if (mVar == null) {
            str = "";
        } else {
            str = " with chronology ".concat(String.valueOf(mVar));
        }
        ZoneId zoneId = this.d;
        if (zoneId != null) {
            str2 = " with zone ".concat(String.valueOf(zoneId));
        }
        return valueOf + str + str2;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        ChronoLocalDate chronoLocalDate = this.a;
        if (chronoLocalDate != null && oVar.J()) {
            return chronoLocalDate.w(oVar);
        }
        return this.b.w(oVar);
    }
}
