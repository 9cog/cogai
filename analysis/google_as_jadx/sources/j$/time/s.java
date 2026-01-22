package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class s implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;
    private byte a;
    private Object b;

    public s() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Serializable a(ObjectInput objectInput) {
        return b(objectInput.readByte(), objectInput);
    }

    private static Serializable b(byte b, ObjectInput objectInput) {
        switch (b) {
            case 1:
                Duration duration = Duration.ZERO;
                return Duration.ofSeconds(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.EPOCH;
                return Instant.g0(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.d;
                return LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return LocalTime.t0(objectInput);
            case Barcode.PRODUCT /* 5 */:
                LocalDateTime localDateTime = LocalDateTime.c;
                LocalDate localDate2 = LocalDate.d;
                return LocalDateTime.i0(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), LocalTime.t0(objectInput));
            case Barcode.SMS /* 6 */:
                return ZonedDateTime.m0(objectInput);
            case Barcode.TEXT /* 7 */:
                int i = y.d;
                return ZoneId.f0(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.q0(objectInput);
            case Barcode.WIFI /* 9 */:
                return q.f0(objectInput);
            case Barcode.GEO /* 10 */:
                return o.g0(objectInput);
            case Barcode.CALENDAR_EVENT /* 11 */:
                int i2 = v.b;
                return v.d0(objectInput.readInt());
            case Barcode.DRIVER_LICENSE /* 12 */:
                int i3 = x.c;
                return x.e0(objectInput.readInt(), objectInput.readByte());
            case Barcode.BOARDING_PASS /* 13 */:
                return m.d0(objectInput);
            case 14:
                return r.c(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        byte readByte = objectInput.readByte();
        this.a = readByte;
        this.b = b(readByte, objectInput);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                ((Duration) obj).writeExternal(objectOutput);
                return;
            case 2:
                ((Instant) obj).k0(objectOutput);
                return;
            case 3:
                ((LocalDate) obj).z0(objectOutput);
                return;
            case 4:
                ((LocalTime) obj).y0(objectOutput);
                return;
            case Barcode.PRODUCT /* 5 */:
                ((LocalDateTime) obj).r0(objectOutput);
                return;
            case Barcode.SMS /* 6 */:
                ((ZonedDateTime) obj).o0(objectOutput);
                return;
            case Barcode.TEXT /* 7 */:
                ((y) obj).k0(objectOutput);
                return;
            case 8:
                ((ZoneOffset) obj).r0(objectOutput);
                return;
            case Barcode.WIFI /* 9 */:
                ((q) obj).writeExternal(objectOutput);
                return;
            case Barcode.GEO /* 10 */:
                ((o) obj).writeExternal(objectOutput);
                return;
            case Barcode.CALENDAR_EVENT /* 11 */:
                ((v) obj).h0(objectOutput);
                return;
            case Barcode.DRIVER_LICENSE /* 12 */:
                ((x) obj).k0(objectOutput);
                return;
            case Barcode.BOARDING_PASS /* 13 */:
                ((m) obj).e0(objectOutput);
                return;
            case 14:
                ((r) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }
}
