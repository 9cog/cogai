package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.util.List;
import java.util.Map;
/* loaded from: classes2.dex */
public interface m extends Comparable {
    ChronoLocalDate D(int i, int i2);

    InterfaceC0037j F(Temporal temporal);

    InterfaceC0031d I(Temporal temporal);

    ChronoLocalDate P(int i, int i2, int i3);

    ChronoLocalDate S(Map map, j$.time.format.F f);

    j$.time.temporal.r T(j$.time.temporal.a aVar);

    InterfaceC0037j U(Instant instant, ZoneId zoneId);

    List W();

    boolean Z(long j);

    n a0(int i);

    boolean equals(Object obj);

    int h(n nVar, int i);

    int hashCode();

    ChronoLocalDate m(long j);

    String n();

    ChronoLocalDate s(TemporalAccessor temporalAccessor);

    String toString();

    String z();
}
