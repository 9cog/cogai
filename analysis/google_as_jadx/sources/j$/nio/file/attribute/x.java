package j$.nio.file.attribute;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.util.Objects;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public final class x implements Comparable {
    private final TimeUnit a;
    private final long b;
    private Instant c = null;
    private String d;

    private x(long j, TimeUnit timeUnit) {
        this.b = j;
        this.a = timeUnit;
    }

    private static long A(long j, long j2, long j3) {
        if (j > j3) {
            return Long.MAX_VALUE;
        }
        if (j < (-j3)) {
            return Long.MIN_VALUE;
        }
        return j * j2;
    }

    private long J(long j) {
        TimeUnit timeUnit = this.a;
        if (timeUnit != null) {
            return timeUnit.toNanos(this.b - timeUnit.convert(j, TimeUnit.DAYS));
        }
        return TimeUnit.SECONDS.toNanos(d0().getEpochSecond() - TimeUnit.DAYS.toSeconds(j));
    }

    private static void o(StringBuilder sb, int i, int i2) {
        while (i > 0) {
            sb.append((char) ((i2 / i) + 48));
            i2 %= i;
            i /= 10;
        }
    }

    public static x v(long j, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        return new x(j, timeUnit);
    }

    public static x w(long j) {
        return new x(j, TimeUnit.MILLISECONDS);
    }

    public final long G(TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "unit");
        TimeUnit timeUnit2 = this.a;
        if (timeUnit2 != null) {
            return timeUnit.convert(this.b, timeUnit2);
        }
        long convert = timeUnit.convert(this.c.getEpochSecond(), TimeUnit.SECONDS);
        if (convert != Long.MIN_VALUE && convert != Long.MAX_VALUE) {
            long convert2 = timeUnit.convert(this.c.getNano(), TimeUnit.NANOSECONDS);
            long j = convert + convert2;
            if (((convert2 ^ j) & (convert ^ j)) < 0) {
                if (convert < 0) {
                    return Long.MIN_VALUE;
                }
                return Long.MAX_VALUE;
            }
            return j;
        }
        return convert;
    }

    public final Instant d0() {
        long f;
        if (this.c == null) {
            int i = w.a[this.a.ordinal()];
            long j = this.b;
            int i2 = 0;
            switch (i) {
                case 1:
                    j = A(this.b, 86400L, 106751991167300L);
                    break;
                case 2:
                    j = A(this.b, 3600L, 2562047788015215L);
                    break;
                case 3:
                    j = A(this.b, 60L, 153722867280912930L);
                    break;
                case 4:
                    break;
                case Barcode.PRODUCT /* 5 */:
                    f = p.f(j, 1000L);
                    i2 = ((int) p.g(j, 1000L)) * 1000000;
                    j = f;
                    break;
                case Barcode.SMS /* 6 */:
                    f = p.f(j, 1000000L);
                    i2 = ((int) p.g(j, 1000000L)) * 1000;
                    j = f;
                    break;
                case Barcode.TEXT /* 7 */:
                    f = p.f(j, 1000000000L);
                    i2 = (int) p.g(j, 1000000000L);
                    j = f;
                    break;
                default:
                    throw new AssertionError("Unit not handled");
            }
            if (j <= -31557014167219200L) {
                this.c = Instant.c;
            } else if (j >= 31556889864403199L) {
                this.c = Instant.MAX;
            } else {
                this.c = Instant.g0(j, i2);
            }
        }
        return this.c;
    }

    public final long e0() {
        TimeUnit timeUnit = this.a;
        if (timeUnit != null) {
            return timeUnit.toMillis(this.b);
        }
        long epochSecond = this.c.getEpochSecond();
        int nano = this.c.getNano();
        long j = epochSecond * 1000;
        if (((Math.abs(epochSecond) | 1000) >>> 31) != 0 && j / 1000 != epochSecond) {
            if (epochSecond < 0) {
                return Long.MIN_VALUE;
            }
            return Long.MAX_VALUE;
        }
        return j + (nano / 1000000);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x) || compareTo((x) obj) != 0) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return d0().hashCode();
    }

    @Override // java.lang.Comparable
    /* renamed from: r */
    public final int compareTo(x xVar) {
        long days;
        long days2;
        long j = this.b;
        TimeUnit timeUnit = this.a;
        if (timeUnit != null && timeUnit == xVar.a) {
            return Long.compare(j, xVar.b);
        }
        long epochSecond = d0().getEpochSecond();
        int compare = Long.compare(epochSecond, xVar.d0().getEpochSecond());
        if (compare != 0) {
            return compare;
        }
        int compare2 = Long.compare(d0().getNano(), xVar.d0().getNano());
        if (compare2 != 0) {
            return compare2;
        }
        if (epochSecond != 31556889864403199L && epochSecond != -31557014167219200L) {
            return 0;
        }
        if (timeUnit != null) {
            days = timeUnit.toDays(j);
        } else {
            days = TimeUnit.SECONDS.toDays(d0().getEpochSecond());
        }
        TimeUnit timeUnit2 = xVar.a;
        if (timeUnit2 != null) {
            days2 = timeUnit2.toDays(xVar.b);
        } else {
            days2 = TimeUnit.SECONDS.toDays(xVar.d0().getEpochSecond());
        }
        if (days == days2) {
            return Long.compare(J(days), xVar.J(days2));
        }
        return Long.compare(days, days2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        long epochSecond;
        int nano;
        long j;
        LocalDateTime j0;
        int year;
        int i;
        int nano2;
        String str;
        int abs;
        if (this.d == null) {
            if (this.c == null) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                TimeUnit timeUnit2 = this.a;
                if (timeUnit2.compareTo(timeUnit) >= 0) {
                    epochSecond = timeUnit2.toSeconds(this.b);
                    nano = 0;
                    if (epochSecond < -62167219200L) {
                        long j2 = epochSecond - 253402300800L;
                        j = p.f(j2, 315569520000L) + 1;
                        j0 = LocalDateTime.j0(p.g(j2, 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                        year = j0.getYear();
                    } else {
                        long j3 = epochSecond + 62167219200L;
                        j = j3 / 315569520000L;
                        j0 = LocalDateTime.j0((j3 % 315569520000L) - 62167219200L, nano, ZoneOffset.UTC);
                        year = j0.getYear();
                    }
                    i = (((int) j) * 10000) + year;
                    if (i <= 0) {
                        i--;
                    }
                    nano2 = j0.getNano();
                    StringBuilder sb = new StringBuilder(64);
                    if (i >= 0) {
                        str = "-";
                    } else {
                        str = "";
                    }
                    sb.append(str);
                    abs = Math.abs(i);
                    if (abs >= 10000) {
                        o(sb, 1000, Math.abs(abs));
                    } else {
                        sb.append(String.valueOf(abs));
                    }
                    sb.append('-');
                    o(sb, 10, j0.getMonthValue());
                    sb.append('-');
                    o(sb, 10, j0.getDayOfMonth());
                    sb.append('T');
                    o(sb, 10, j0.getHour());
                    sb.append(':');
                    o(sb, 10, j0.getMinute());
                    sb.append(':');
                    o(sb, 10, j0.getSecond());
                    if (nano2 != 0) {
                        sb.append('.');
                        int i2 = 100000000;
                        while (nano2 % 10 == 0) {
                            nano2 /= 10;
                            i2 /= 10;
                        }
                        o(sb, i2, nano2);
                    }
                    sb.append('Z');
                    this.d = sb.toString();
                }
            }
            epochSecond = d0().getEpochSecond();
            nano = d0().getNano();
            if (epochSecond < -62167219200L) {
            }
            i = (((int) j) * 10000) + year;
            if (i <= 0) {
            }
            nano2 = j0.getNano();
            StringBuilder sb2 = new StringBuilder(64);
            if (i >= 0) {
            }
            sb2.append(str);
            abs = Math.abs(i);
            if (abs >= 10000) {
            }
            sb2.append('-');
            o(sb2, 10, j0.getMonthValue());
            sb2.append('-');
            o(sb2, 10, j0.getDayOfMonth());
            sb2.append('T');
            o(sb2, 10, j0.getHour());
            sb2.append(':');
            o(sb2, 10, j0.getMinute());
            sb2.append(':');
            o(sb2, 10, j0.getSecond());
            if (nano2 != 0) {
            }
            sb2.append('Z');
            this.d = sb2.toString();
        }
        return this.d;
    }
}
