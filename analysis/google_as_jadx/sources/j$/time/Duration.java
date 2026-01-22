package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
/* loaded from: classes2.dex */
public final class Duration implements TemporalAmount, Comparable<Duration>, Serializable {
    public static final Duration ZERO = new Duration(0, 0);
    private static final BigInteger c = BigInteger.valueOf(1000000000);
    private static final long serialVersionUID = 3078945930695997490L;
    private final long a;
    private final int b;

    private Duration(long j, int i) {
        this.a = j;
        this.b = i;
    }

    public static Duration between(Temporal temporal, Temporal temporal2) {
        try {
            return ofNanos(temporal.f(temporal2, ChronoUnit.NANOS));
        } catch (c | ArithmeticException unused) {
            long f = temporal.f(temporal2, ChronoUnit.SECONDS);
            long j = 0;
            try {
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
                long A = temporal2.A(aVar) - temporal.A(aVar);
                int i = (f > 0L ? 1 : (f == 0L ? 0 : -1));
                if (i > 0 && A < 0) {
                    f++;
                } else if (i < 0 && A > 0) {
                    f--;
                }
                j = A;
            } catch (c unused2) {
            }
            return ofSeconds(f, j);
        }
    }

    public static Duration of(long j, TemporalUnit temporalUnit) {
        Duration duration = ZERO;
        duration.getClass();
        Objects.requireNonNull(temporalUnit, "unit");
        if (temporalUnit == ChronoUnit.DAYS) {
            return duration.w(j$.nio.channels.c.l(j, 86400), 0L);
        }
        if (!temporalUnit.v()) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0) {
                if (temporalUnit instanceof ChronoUnit) {
                    int i2 = e.a[((ChronoUnit) temporalUnit).ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    return duration.w(j$.nio.channels.c.l(temporalUnit.w().a, j), 0L);
                                }
                                return duration.w(j, 0L);
                            }
                            return duration.plusMillis(j);
                        }
                        return duration.w((j / 1000000000) * 1000, 0L).w(0L, (j % 1000000000) * 1000);
                    }
                    return duration.w(0L, j);
                }
                Duration w = temporalUnit.w();
                w.getClass();
                if (i == 0) {
                    w = duration;
                } else if (j != 1) {
                    BigInteger bigIntegerExact = BigDecimal.valueOf(w.a).add(BigDecimal.valueOf(w.b, 9)).multiply(BigDecimal.valueOf(j)).movePointRight(9).toBigIntegerExact();
                    BigInteger[] divideAndRemainder = bigIntegerExact.divideAndRemainder(c);
                    if (divideAndRemainder[0].bitLength() <= 63) {
                        w = ofSeconds(divideAndRemainder[0].longValue(), divideAndRemainder[1].intValue());
                    } else {
                        throw new ArithmeticException("Exceeds capacity of Duration: ".concat(String.valueOf(bigIntegerExact)));
                    }
                }
                return duration.w(w.getSeconds(), 0L).w(0L, w.getNano());
            }
            return duration;
        }
        throw new RuntimeException("Unit must not have an estimated duration");
    }

    public static Duration ofDays(long j) {
        return v(j$.nio.channels.c.l(j, 86400), 0);
    }

    public static Duration ofHours(long j) {
        return v(j$.nio.channels.c.l(j, 3600), 0);
    }

    public static Duration ofMillis(long j) {
        long j2 = j / 1000;
        int i = (int) (j % 1000);
        if (i < 0) {
            i += 1000;
            j2--;
        }
        return v(j2, i * 1000000);
    }

    public static Duration ofMinutes(long j) {
        return v(j$.nio.channels.c.l(j, 60), 0);
    }

    public static Duration ofNanos(long j) {
        long j2 = j / 1000000000;
        int i = (int) (j % 1000000000);
        if (i < 0) {
            i = (int) (i + 1000000000);
            j2--;
        }
        return v(j2, i);
    }

    public static Duration ofSeconds(long j) {
        return v(j, 0);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private static Duration v(long j, int i) {
        if ((i | j) == 0) {
            return ZERO;
        }
        return new Duration(j, i);
    }

    private Duration w(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return ofSeconds(j$.nio.channels.c.h(j$.nio.channels.c.h(this.a, j), j2 / 1000000000), this.b + (j2 % 1000000000));
    }

    private Object writeReplace() {
        return new s((byte) 1, this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Duration)) {
            return false;
        }
        Duration duration = (Duration) obj;
        if (this.a == duration.a && this.b == duration.b) {
            return true;
        }
        return false;
    }

    public int getNano() {
        return this.b;
    }

    public long getSeconds() {
        return this.a;
    }

    public int hashCode() {
        long j = this.a;
        return (this.b * 51) + ((int) (j ^ (j >>> 32)));
    }

    public boolean isNegative() {
        if (this.a < 0) {
            return true;
        }
        return false;
    }

    public boolean isZero() {
        if ((this.b | this.a) == 0) {
            return true;
        }
        return false;
    }

    public Duration minus(Duration duration) {
        long seconds = duration.getSeconds();
        int nano = duration.getNano();
        if (seconds == Long.MIN_VALUE) {
            return w(Long.MAX_VALUE, -nano).w(1L, 0L);
        }
        return w(-seconds, -nano);
    }

    @Override // j$.time.temporal.TemporalAmount
    public final Temporal o(Temporal temporal) {
        long j = this.a;
        if (j != 0) {
            temporal = temporal.e(j, ChronoUnit.SECONDS);
        }
        int i = this.b;
        if (i != 0) {
            return temporal.e(i, ChronoUnit.NANOS);
        }
        return temporal;
    }

    public Duration plus(Duration duration) {
        return w(duration.getSeconds(), duration.getNano());
    }

    public Duration plusMillis(long j) {
        return w(j / 1000, (j % 1000) * 1000000);
    }

    @Override // j$.time.temporal.TemporalAmount
    public final Temporal r(Instant instant) {
        long j = this.a;
        if (j != 0) {
            instant = instant.o(j, ChronoUnit.SECONDS);
        }
        int i = this.b;
        if (i != 0) {
            return instant.o(i, ChronoUnit.NANOS);
        }
        return instant;
    }

    public long toDays() {
        return this.a / 86400;
    }

    public long toMillis() {
        long j = this.b;
        long j2 = this.a;
        if (j2 < 0) {
            j2++;
            j -= 1000000000;
        }
        return j$.nio.channels.c.h(j$.nio.channels.c.l(j2, 1000), j / 1000000);
    }

    public long toNanos() {
        long j = this.b;
        long j2 = this.a;
        if (j2 < 0) {
            j2++;
            j -= 1000000000;
        }
        return j$.nio.channels.c.h(j$.nio.channels.c.l(j2, 1000000000L), j);
    }

    public long toSeconds() {
        return this.a;
    }

    public final String toString() {
        long j;
        if (this == ZERO) {
            return "PT0S";
        }
        long j2 = this.a;
        int i = this.b;
        if (j2 < 0 && i > 0) {
            j = 1 + j2;
        } else {
            j = j2;
        }
        long j3 = j / 3600;
        int i2 = (int) ((j % 3600) / 60);
        int i3 = (int) (j % 60);
        StringBuilder sb = new StringBuilder(24);
        sb.append("PT");
        if (j3 != 0) {
            sb.append(j3);
            sb.append('H');
        }
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        if (i3 == 0 && i == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (j2 < 0 && i > 0) {
            if (i3 == 0) {
                sb.append("-0");
            } else {
                sb.append(i3);
            }
        } else {
            sb.append(i3);
        }
        if (i > 0) {
            int length = sb.length();
            if (j2 < 0) {
                sb.append(2000000000 - i);
            } else {
                sb.append(i + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, '.');
        }
        sb.append('S');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeLong(this.a);
        objectOutput.writeInt(this.b);
    }

    public static Duration ofSeconds(long j, long j2) {
        return v(j$.nio.channels.c.h(j, j$.nio.file.attribute.p.f(j2, 1000000000L)), (int) j$.nio.file.attribute.p.g(j2, 1000000000L));
    }

    @Override // java.lang.Comparable
    public int compareTo(Duration duration) {
        int compare = Long.compare(this.a, duration.a);
        return compare != 0 ? compare : this.b - duration.b;
    }
}
