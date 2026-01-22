package j$.time.format;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.TemporalAccessor;
import j$.util.Objects;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class z {
    private TemporalAccessor a;
    private DateTimeFormatter b;
    private int c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z(TemporalAccessor temporalAccessor, DateTimeFormatter dateTimeFormatter) {
        j$.time.chrono.m mVar;
        j$.time.temporal.a[] values;
        ZoneOffset zoneOffset;
        j$.time.zone.e e0;
        j$.time.chrono.m a = dateTimeFormatter.a();
        ZoneId d = dateTimeFormatter.d();
        if (a != null || d != null) {
            j$.time.chrono.m mVar2 = (j$.time.chrono.m) temporalAccessor.G(j$.time.temporal.k.e());
            ZoneId zoneId = (ZoneId) temporalAccessor.G(j$.time.temporal.k.l());
            ChronoLocalDate chronoLocalDate = null;
            a = Objects.equals(a, mVar2) ? null : a;
            d = Objects.equals(d, zoneId) ? null : d;
            if (a != null || d != null) {
                if (a != null) {
                    mVar = a;
                } else {
                    mVar = mVar2;
                }
                if (d != null) {
                    if (temporalAccessor.g(j$.time.temporal.a.INSTANT_SECONDS)) {
                        temporalAccessor = ((j$.time.chrono.m) (mVar == null ? Objects.requireNonNull(j$.time.chrono.t.d, "defaultObj") : mVar)).U(Instant.e0(temporalAccessor), d);
                    } else {
                        try {
                            e0 = d.e0();
                        } catch (j$.time.zone.f unused) {
                        }
                        if (e0.i()) {
                            zoneOffset = e0.d(Instant.EPOCH);
                            if (zoneOffset instanceof ZoneOffset) {
                                j$.time.temporal.a aVar = j$.time.temporal.a.OFFSET_SECONDS;
                                if (temporalAccessor.g(aVar) && temporalAccessor.r(aVar) != d.e0().d(Instant.EPOCH).l0()) {
                                    throw new RuntimeException(j$.time.f.d("Unable to apply override zone '", String.valueOf(d), "' because the temporal object being formatted has a different offset but does not represent an instant: ", String.valueOf(temporalAccessor)));
                                }
                            }
                        }
                        zoneOffset = d;
                        if (zoneOffset instanceof ZoneOffset) {
                        }
                    }
                }
                zoneId = d != null ? d : zoneId;
                if (a != null) {
                    if (temporalAccessor.g(j$.time.temporal.a.EPOCH_DAY)) {
                        chronoLocalDate = mVar.s(temporalAccessor);
                    } else if (a != j$.time.chrono.t.d || mVar2 != null) {
                        for (j$.time.temporal.a aVar2 : j$.time.temporal.a.values()) {
                            if (aVar2.J() && temporalAccessor.g(aVar2)) {
                                throw new RuntimeException(j$.time.f.d("Unable to apply override chronology '", String.valueOf(a), "' because the temporal object being formatted contains date fields but does not represent a whole date: ", String.valueOf(temporalAccessor)));
                            }
                        }
                    }
                }
                temporalAccessor = new y(chronoLocalDate, temporalAccessor, mVar, zoneId);
            }
        }
        this.a = temporalAccessor;
        this.b = dateTimeFormatter;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.c--;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final D b() {
        return this.b.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Locale c() {
        return this.b.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final TemporalAccessor d() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Long e(j$.time.temporal.o oVar) {
        int i = this.c;
        TemporalAccessor temporalAccessor = this.a;
        if (i > 0 && !temporalAccessor.g(oVar)) {
            return null;
        }
        return Long.valueOf(temporalAccessor.A(oVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object f(j$.time.temporal.p pVar) {
        TemporalAccessor temporalAccessor = this.a;
        Object G = temporalAccessor.G(pVar);
        if (G == null && this.c == 0) {
            throw new RuntimeException(j$.time.f.d("Unable to extract ", String.valueOf(pVar), " from temporal ", String.valueOf(temporalAccessor)));
        }
        return G;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        this.c++;
    }

    public final String toString() {
        return this.a.toString();
    }
}
