package j$.time.zone;

import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneOffset;
import j$.time.chrono.t;
import j$.time.k;
import j$.time.temporal.m;
import j$.util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class d implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;
    private final k a;
    private final byte b;
    private final j$.time.d c;
    private final LocalTime d;
    private final boolean e;
    private final c f;
    private final ZoneOffset g;
    private final ZoneOffset h;
    private final ZoneOffset i;

    d(k kVar, int i, j$.time.d dVar, LocalTime localTime, boolean z, c cVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.a = kVar;
        this.b = (byte) i;
        this.c = dVar;
        this.d = localTime;
        this.e = z;
        this.f = cVar;
        this.g = zoneOffset;
        this.h = zoneOffset2;
        this.i = zoneOffset3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d b(ObjectInput objectInput) {
        j$.time.d d0;
        LocalTime k0;
        int i;
        ZoneOffset o0;
        ZoneOffset o02;
        boolean z;
        int readInt = objectInput.readInt();
        k g0 = k.g0(readInt >>> 28);
        int i2 = ((264241152 & readInt) >>> 22) - 32;
        int i3 = (3670016 & readInt) >>> 19;
        if (i3 == 0) {
            d0 = null;
        } else {
            d0 = j$.time.d.d0(i3);
        }
        j$.time.d dVar = d0;
        int i4 = (507904 & readInt) >>> 14;
        c cVar = c.values()[(readInt & 12288) >>> 12];
        int i5 = (readInt & 4080) >>> 4;
        int i6 = (readInt & 12) >>> 2;
        int i7 = readInt & 3;
        if (i4 == 31) {
            k0 = LocalTime.n0(objectInput.readInt());
        } else {
            k0 = LocalTime.k0(i4 % 24);
        }
        if (i5 == 255) {
            i = objectInput.readInt();
        } else {
            i = (i5 - 128) * 900;
        }
        ZoneOffset o03 = ZoneOffset.o0(i);
        if (i6 == 3) {
            o0 = ZoneOffset.o0(objectInput.readInt());
        } else {
            o0 = ZoneOffset.o0((i6 * 1800) + o03.l0());
        }
        ZoneOffset zoneOffset = o0;
        if (i7 == 3) {
            o02 = ZoneOffset.o0(objectInput.readInt());
        } else {
            o02 = ZoneOffset.o0((i7 * 1800) + o03.l0());
        }
        if (i4 == 24) {
            z = true;
        } else {
            z = false;
        }
        Objects.requireNonNull(g0, "month");
        Objects.requireNonNull(k0, "time");
        Objects.requireNonNull(cVar, "timeDefnition");
        Objects.requireNonNull(o03, "standardOffset");
        Objects.requireNonNull(zoneOffset, "offsetBefore");
        Objects.requireNonNull(o02, "offsetAfter");
        if (i2 >= -28 && i2 <= 31 && i2 != 0) {
            if (z && !k0.equals(LocalTime.g)) {
                throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
            }
            if (k0.i0() == 0) {
                return new d(g0, i2, dVar, k0, z, cVar, o03, zoneOffset, o02);
            }
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final b a(int i) {
        LocalDate o0;
        j$.time.d dVar = this.c;
        k kVar = this.a;
        byte b = this.b;
        if (b < 0) {
            o0 = LocalDate.o0(i, kVar, kVar.e0(t.d.Z(i)) + 1 + b);
            if (dVar != null) {
                o0 = o0.v(new m(dVar.getValue(), 1));
            }
        } else {
            o0 = LocalDate.o0(i, kVar, b);
            if (dVar != null) {
                o0 = o0.v(new m(dVar.getValue(), 0));
            }
        }
        if (this.e) {
            o0 = o0.plusDays(1L);
        }
        LocalDateTime i0 = LocalDateTime.i0(o0, this.d);
        int ordinal = this.f.ordinal();
        ZoneOffset zoneOffset = this.h;
        if (ordinal != 0) {
            if (ordinal == 2) {
                i0 = i0.m0(zoneOffset.l0() - this.g.l0());
            }
        } else {
            i0 = i0.m0(zoneOffset.l0() - ZoneOffset.UTC.l0());
        }
        return new b(i0, zoneOffset, this.i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.a == dVar.a && this.b == dVar.b && this.c == dVar.c && this.f == dVar.f && this.d.equals(dVar.d) && this.e == dVar.e && this.g.equals(dVar.g) && this.h.equals(dVar.h) && this.i.equals(dVar.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int ordinal;
        int v0 = ((this.d.v0() + (this.e ? 1 : 0)) << 15) + (this.a.ordinal() << 11) + ((this.b + 32) << 5);
        j$.time.d dVar = this.c;
        if (dVar == null) {
            ordinal = 7;
        } else {
            ordinal = dVar.ordinal();
        }
        return ((this.g.hashCode() ^ (this.f.ordinal() + (v0 + (ordinal << 2)))) ^ this.h.hashCode()) ^ this.i.hashCode();
    }

    public final String toString() {
        String str;
        String localTime;
        StringBuilder sb = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.h;
        ZoneOffset zoneOffset2 = this.i;
        if (zoneOffset.compareTo(zoneOffset2) > 0) {
            str = "Gap ";
        } else {
            str = "Overlap ";
        }
        sb.append(str);
        sb.append(zoneOffset);
        sb.append(" to ");
        sb.append(zoneOffset2);
        sb.append(", ");
        k kVar = this.a;
        byte b = this.b;
        j$.time.d dVar = this.c;
        if (dVar != null) {
            if (b == -1) {
                sb.append(dVar.name());
                sb.append(" on or before last day of ");
                sb.append(kVar.name());
            } else if (b < 0) {
                sb.append(dVar.name());
                sb.append(" on or before last day minus ");
                sb.append((-b) - 1);
                sb.append(" of ");
                sb.append(kVar.name());
            } else {
                sb.append(dVar.name());
                sb.append(" on or after ");
                sb.append(kVar.name());
                sb.append(' ');
                sb.append((int) b);
            }
        } else {
            sb.append(kVar.name());
            sb.append(' ');
            sb.append((int) b);
        }
        sb.append(" at ");
        if (this.e) {
            localTime = "24:00";
        } else {
            localTime = this.d.toString();
        }
        sb.append(localTime);
        sb.append(" ");
        sb.append(this.f);
        sb.append(", standard offset ");
        sb.append(this.g);
        sb.append(']');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void writeExternal(ObjectOutput objectOutput) {
        int v0;
        int i;
        int i2;
        int i3;
        int i4;
        int value;
        LocalTime localTime = this.d;
        boolean z = this.e;
        if (z) {
            v0 = 86400;
        } else {
            v0 = localTime.v0();
        }
        int l0 = this.g.l0();
        ZoneOffset zoneOffset = this.h;
        int l02 = zoneOffset.l0() - l0;
        ZoneOffset zoneOffset2 = this.i;
        int l03 = zoneOffset2.l0() - l0;
        if (v0 % 3600 == 0) {
            if (z) {
                i = 24;
            } else {
                i = localTime.getHour();
            }
        } else {
            i = 31;
        }
        if (l0 % 900 == 0) {
            i2 = (l0 / 900) + 128;
        } else {
            i2 = 255;
        }
        if (l02 != 0 && l02 != 1800 && l02 != 3600) {
            i3 = 3;
        } else {
            i3 = l02 / 1800;
        }
        if (l03 != 0 && l03 != 1800 && l03 != 3600) {
            i4 = 3;
        } else {
            i4 = l03 / 1800;
        }
        j$.time.d dVar = this.c;
        if (dVar == null) {
            value = 0;
        } else {
            value = dVar.getValue();
        }
        objectOutput.writeInt((this.a.getValue() << 28) + ((this.b + 32) << 22) + (value << 19) + (i << 14) + (this.f.ordinal() << 12) + (i2 << 4) + (i3 << 2) + i4);
        if (i == 31) {
            objectOutput.writeInt(v0);
        }
        if (i2 == 255) {
            objectOutput.writeInt(l0);
        }
        if (i3 == 3) {
            objectOutput.writeInt(zoneOffset.l0());
        }
        if (i4 == 3) {
            objectOutput.writeInt(zoneOffset2.l0());
        }
    }
}
