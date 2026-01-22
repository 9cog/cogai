package j$.time;

import j$.time.temporal.Temporal;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
/* loaded from: classes2.dex */
public abstract class ZoneId implements Serializable {
    public static final Map a;
    private static final long serialVersionUID = 8352817235686L;

    static {
        Map.Entry[] entryArr = {j$.nio.channels.c.i("ACT", "Australia/Darwin"), j$.nio.channels.c.i("AET", "Australia/Sydney"), j$.nio.channels.c.i("AGT", "America/Argentina/Buenos_Aires"), j$.nio.channels.c.i("ART", "Africa/Cairo"), j$.nio.channels.c.i("AST", "America/Anchorage"), j$.nio.channels.c.i("BET", "America/Sao_Paulo"), j$.nio.channels.c.i("BST", "Asia/Dhaka"), j$.nio.channels.c.i("CAT", "Africa/Harare"), j$.nio.channels.c.i("CNT", "America/St_Johns"), j$.nio.channels.c.i("CST", "America/Chicago"), j$.nio.channels.c.i("CTT", "Asia/Shanghai"), j$.nio.channels.c.i("EAT", "Africa/Addis_Ababa"), j$.nio.channels.c.i("ECT", "Europe/Paris"), j$.nio.channels.c.i("IET", "America/Indiana/Indianapolis"), j$.nio.channels.c.i("IST", "Asia/Kolkata"), j$.nio.channels.c.i("JST", "Asia/Tokyo"), j$.nio.channels.c.i("MIT", "Pacific/Apia"), j$.nio.channels.c.i("NET", "Asia/Yerevan"), j$.nio.channels.c.i("NST", "Pacific/Auckland"), j$.nio.channels.c.i("PLT", "Asia/Karachi"), j$.nio.channels.c.i("PNT", "America/Phoenix"), j$.nio.channels.c.i("PRT", "America/Puerto_Rico"), j$.nio.channels.c.i("PST", "America/Los_Angeles"), j$.nio.channels.c.i("SST", "Pacific/Guadalcanal"), j$.nio.channels.c.i("VST", "Asia/Ho_Chi_Minh"), j$.nio.channels.c.i("EST", "-05:00"), j$.nio.channels.c.i("MST", "-07:00"), j$.nio.channels.c.i("HST", "-10:00")};
        HashMap hashMap = new HashMap(28);
        for (int i = 0; i < 28; i++) {
            Map.Entry entry = entryArr[i];
            Object requireNonNull = Objects.requireNonNull(entry.getKey());
            if (hashMap.put(requireNonNull, Objects.requireNonNull(entry.getValue())) != null) {
                throw new IllegalArgumentException("duplicate key: " + requireNonNull);
            }
        }
        a = Collections.unmodifiableMap(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZoneId() {
        if (getClass() != ZoneOffset.class && getClass() != y.class) {
            throw new AssertionError("Invalid subclass");
        }
    }

    public static ZoneId d0(Temporal temporal) {
        ZoneId zoneId = (ZoneId) temporal.G(j$.time.temporal.k.k());
        if (zoneId != null) {
            return zoneId;
        }
        throw new RuntimeException(f.d("Unable to obtain ZoneId from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ZoneId f0(String str, boolean z) {
        Objects.requireNonNull(str, "zoneId");
        if (str.length() > 1 && !str.startsWith("+") && !str.startsWith("-")) {
            if (!str.startsWith("UTC") && !str.startsWith("GMT")) {
                if (str.startsWith("UT")) {
                    return h0(str, 2, z);
                }
                return y.j0(str, z);
            }
            return h0(str, 3, z);
        }
        return ZoneOffset.m0(str);
    }

    public static ZoneId g0(String str, ZoneOffset zoneOffset) {
        Objects.requireNonNull(str, "prefix");
        Objects.requireNonNull(zoneOffset, "offset");
        if (str.isEmpty()) {
            return zoneOffset;
        }
        if (!str.equals("GMT") && !str.equals("UTC") && !str.equals("UT")) {
            throw new IllegalArgumentException("prefix should be GMT, UTC or UT, is: ".concat(str));
        }
        if (zoneOffset.l0() != 0) {
            str = str.concat(zoneOffset.n());
        }
        return new y(str, j$.time.zone.e.j(zoneOffset));
    }

    private static ZoneId h0(String str, int i, boolean z) {
        String substring = str.substring(0, i);
        if (str.length() == i) {
            return g0(substring, ZoneOffset.UTC);
        }
        if (str.charAt(i) != '+' && str.charAt(i) != '-') {
            return y.j0(str, z);
        }
        try {
            ZoneOffset m0 = ZoneOffset.m0(str.substring(i));
            if (m0 == ZoneOffset.UTC) {
                return g0(substring, m0);
            }
            return g0(substring, m0);
        } catch (c e) {
            throw new RuntimeException("Invalid ID for offset-based ZoneId: ".concat(str), e);
        }
    }

    public static ZoneId of(String str) {
        return f0(str, true);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static ZoneId systemDefault() {
        String id = TimeZone.getDefault().getID();
        Objects.requireNonNull(id, "zoneId");
        Map map = a;
        Objects.requireNonNull(map, "aliasMap");
        Object obj = (String) map.get(id);
        if (obj == null) {
            obj = Objects.requireNonNull(id, "defaultObj");
        }
        return of((String) obj);
    }

    private Object writeReplace() {
        return new s((byte) 7, this);
    }

    public abstract j$.time.zone.e e0();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZoneId) {
            return n().equals(((ZoneId) obj).n());
        }
        return false;
    }

    public int hashCode() {
        return n().hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void i0(ObjectOutput objectOutput);

    public abstract String n();

    public String toString() {
        return n();
    }
}
