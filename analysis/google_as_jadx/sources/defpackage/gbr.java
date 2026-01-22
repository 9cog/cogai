package defpackage;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.ZonedDateTime;
import j$.time.format.DateTimeFormatter;
import java.text.Normalizer;
/* compiled from: PG */
/* renamed from: gbr  reason: default package */
/* loaded from: classes.dex */
public final class gbr {
    public static String a(fow fowVar) {
        return Normalizer.normalize(fowVar.d, Normalizer.Form.NFD).replaceAll("[^\\p{ASCII}]", "");
    }

    public static String b(fnp fnpVar) {
        StringBuilder sb = new StringBuilder();
        int i = -1;
        for (fow fowVar : fnpVar.c) {
            String a = a(fowVar);
            if (!a.isEmpty()) {
                if (i != -1 && i != fowVar.f) {
                    sb.append('\n');
                }
                i = fowVar.f;
                sb.append(a);
            }
        }
        if (sb.length() > 0) {
            sb.append('\n');
        }
        return sb.toString();
    }

    public static mlx c(mgw mgwVar) {
        if ((mgwVar.b & 1) != 0) {
            mlw mlwVar = mgwVar.c;
            if (mlwVar == null) {
                mlwVar = mlw.a;
            }
            if (mlwVar.d.size() != 0) {
                return (mlx) mlwVar.d.get(0);
            }
            return null;
        }
        return null;
    }

    public static LocalDate d(mgw mgwVar, mlx mlxVar, LocalDate localDate) {
        int i;
        if ((mgwVar.b & 8) != 0) {
            i = mgwVar.f;
        } else {
            int year = localDate.getYear();
            int i2 = i(mlxVar);
            int monthValue = localDate.getMonthValue();
            if (i2 <= 31 && monthValue == 12) {
                i = year + 1;
            } else if (i2 > 334 && monthValue == 1) {
                i = year - 1;
            } else {
                i = year;
            }
        }
        int i3 = mgwVar.b;
        if ((i3 & 16) != 0 && (i3 & 32) != 0) {
            return LocalDate.of(i, mgwVar.g, mgwVar.h);
        }
        return LocalDate.ofYearDay(i, i(mlxVar));
    }

    public static LocalTime e(mgw mgwVar) {
        return LocalTime.parse(j(mgwVar.j, ZoneOffset.UTC));
    }

    public static LocalTime f(mgw mgwVar) {
        return LocalTime.parse(j(mgwVar.i, ZoneOffset.UTC));
    }

    public static String g(LocalDate localDate, LocalTime localTime) {
        return localDate.E(localTime).format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"));
    }

    public static final /* synthetic */ ftc h(mns mnsVar) {
        ogo.e(mnsVar, "builder");
        return new ftc(mnsVar);
    }

    private static int i(mlx mlxVar) {
        if ((mlxVar.b & 32) != 0) {
            try {
                return Integer.parseInt(mlxVar.h);
            } catch (NumberFormatException e) {
                throw new IllegalStateException("Failed to parse Julian date.", e);
            }
        }
        throw new IllegalArgumentException("Boarding pass has no Julian date of flight");
    }

    private static String j(long j, ZoneId zoneId) {
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
        return String.format("%02d:%02d", Integer.valueOf(atZone.getHour()), Integer.valueOf(atZone.getMinute()));
    }
}
