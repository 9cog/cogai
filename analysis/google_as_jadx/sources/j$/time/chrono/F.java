package j$.time.chrono;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
/* loaded from: classes2.dex */
final class F implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;
    private byte a;
    private Object b;

    public F() {
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object v;
        byte readByte = objectInput.readByte();
        this.a = readByte;
        switch (readByte) {
            case 1:
                int i = AbstractC0028a.c;
                v = AbstractC0028a.v(objectInput.readUTF());
                break;
            case 2:
                v = ((ChronoLocalDate) objectInput.readObject()).E((LocalTime) objectInput.readObject());
                break;
            case 3:
                v = ((InterfaceC0031d) objectInput.readObject()).q((ZoneOffset) objectInput.readObject()).k((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = y.d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                w.d.getClass();
                v = new y(LocalDate.of(readInt, readByte2, readByte3));
                break;
            case Barcode.PRODUCT /* 5 */:
                z zVar = z.d;
                v = z.s(objectInput.readByte());
                break;
            case Barcode.SMS /* 6 */:
                p pVar = (p) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                pVar.getClass();
                v = r.j0(pVar, readInt2, readByte4, readByte5);
                break;
            case Barcode.TEXT /* 7 */:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                B.d.getClass();
                v = new D(LocalDate.of(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                H.d.getClass();
                v = new J(LocalDate.of(readInt4 - 543, readByte8, readByte9));
                break;
            case Barcode.WIFI /* 9 */:
                int i2 = C0034g.e;
                v = new C0034g(AbstractC0028a.v(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.b = v;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                objectOutput.writeUTF(((AbstractC0028a) obj).n());
                return;
            case 2:
                ((C0033f) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((l) obj).writeExternal(objectOutput);
                return;
            case 4:
                y yVar = (y) obj;
                yVar.getClass();
                objectOutput.writeInt(j$.time.temporal.k.a(yVar, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(yVar, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(yVar, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case Barcode.PRODUCT /* 5 */:
                ((z) obj).z(objectOutput);
                return;
            case Barcode.SMS /* 6 */:
                ((r) obj).writeExternal(objectOutput);
                return;
            case Barcode.TEXT /* 7 */:
                D d = (D) obj;
                d.getClass();
                objectOutput.writeInt(j$.time.temporal.k.a(d, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(d, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(d, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                J j = (J) obj;
                j.getClass();
                objectOutput.writeInt(j$.time.temporal.k.a(j, j$.time.temporal.a.YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(j, j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(j$.time.temporal.k.a(j, j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case Barcode.WIFI /* 9 */:
                ((C0034g) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public F(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }
}
