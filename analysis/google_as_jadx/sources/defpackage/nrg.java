package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: nrg  reason: default package */
/* loaded from: classes.dex */
final class nrg implements nir {
    @Override // defpackage.nir
    public final /* bridge */ /* synthetic */ Object a(String str) {
        boolean z;
        boolean z2 = true;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "empty timeout");
        if (str.length() > 9) {
            z2 = false;
        }
        hgz.ab(z2, "bad timeout format");
        long parseLong = Long.parseLong(str.substring(0, str.length() - 1));
        char charAt = str.charAt(str.length() - 1);
        if (charAt != 'H') {
            if (charAt != 'M') {
                if (charAt != 'S') {
                    if (charAt != 'u') {
                        if (charAt != 'm') {
                            if (charAt == 'n') {
                                return Long.valueOf(parseLong);
                            }
                            throw new IllegalArgumentException(String.format("Invalid timeout unit: %s", Character.valueOf(charAt)));
                        }
                        return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(parseLong));
                    }
                    return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(parseLong));
                }
                return Long.valueOf(TimeUnit.SECONDS.toNanos(parseLong));
            }
            return Long.valueOf(TimeUnit.MINUTES.toNanos(parseLong));
        }
        return Long.valueOf(TimeUnit.HOURS.toNanos(parseLong));
    }

    @Override // defpackage.nir
    public final /* bridge */ /* synthetic */ String b(Object obj) {
        Long l = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l.longValue() >= 0) {
            if (l.longValue() < 100000000) {
                Objects.toString(l);
                return String.valueOf(l).concat("n");
            } else if (l.longValue() < 100000000000L) {
                long micros = timeUnit.toMicros(l.longValue());
                return micros + "u";
            } else if (l.longValue() < 100000000000000L) {
                long millis = timeUnit.toMillis(l.longValue());
                return millis + "m";
            } else if (l.longValue() < 100000000000000000L) {
                long seconds = timeUnit.toSeconds(l.longValue());
                return seconds + "S";
            } else if (l.longValue() < 6000000000000000000L) {
                long minutes = timeUnit.toMinutes(l.longValue());
                return minutes + "M";
            } else {
                long hours = timeUnit.toHours(l.longValue());
                return hours + "H";
            }
        }
        throw new IllegalArgumentException("Timeout too small");
    }
}
