package j$.time.temporal;

import j$.time.LocalDate;
/* loaded from: classes2.dex */
public interface Temporal extends TemporalAccessor {
    Temporal d(long j, o oVar);

    Temporal e(long j, TemporalUnit temporalUnit);

    long f(Temporal temporal, TemporalUnit temporalUnit);

    Temporal o(long j, ChronoUnit chronoUnit);

    Temporal v(LocalDate localDate);
}
