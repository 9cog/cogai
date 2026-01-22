package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.Temporal;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class z implements n, Serializable {
    public static final z d;
    private static final z[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    private final transient int a;
    private final transient LocalDate b;
    private final transient String c;

    static {
        z zVar = new z(-1, LocalDate.of(1868, 1, 1), "Meiji");
        d = zVar;
        z zVar2 = new z(0, LocalDate.of(1912, 7, 30), "Taisho");
        z zVar3 = new z(1, LocalDate.of(1926, 12, 25), "Showa");
        z zVar4 = new z(2, LocalDate.of(1989, 1, 8), "Heisei");
        z zVar5 = new z(3, LocalDate.of(2019, 5, 1), "Reiwa");
        e = r8;
        z[] zVarArr = {zVar, zVar2, zVar3, zVar4, zVar5};
    }

    private z(int i, LocalDate localDate, String str) {
        this.a = i;
        this.b = localDate;
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z h(LocalDate localDate) {
        if (!localDate.isBefore(y.d)) {
            z[] zVarArr = e;
            for (int length = zVarArr.length - 1; length >= 0; length--) {
                z zVar = zVarArr[length];
                if (localDate.compareTo(zVar.b) >= 0) {
                    return zVar;
                }
            }
            return null;
        }
        throw new RuntimeException("JapaneseDate before Meiji 6 are not supported");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z m() {
        z[] zVarArr = e;
        return zVarArr[zVarArr.length - 1];
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    public static z s(int i) {
        int i2 = i + 1;
        if (i2 >= 0) {
            z[] zVarArr = e;
            if (i2 < zVarArr.length) {
                return zVarArr[i2];
            }
        }
        throw new RuntimeException("Invalid era: " + i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long t() {
        z[] zVarArr;
        long f = j$.time.temporal.a.DAY_OF_YEAR.o().f();
        for (z zVar : e) {
            f = Math.min(f, (zVar.b.X() - zVar.b.i0()) + 1);
            if (zVar.p() != null) {
                f = Math.min(f, zVar.p().b.i0() - 1);
            }
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long u() {
        int year = 1000000000 - m().b.getYear();
        z[] zVarArr = e;
        int year2 = zVarArr[0].b.getYear();
        for (int i = 1; i < zVarArr.length; i++) {
            z zVar = zVarArr[i];
            year = Math.min(year, (zVar.b.getYear() - year2) + 1);
            year2 = zVar.b.getYear();
        }
        return year;
    }

    private Object writeReplace() {
        return new F((byte) 5, this);
    }

    public static z[] x() {
        z[] zVarArr = e;
        return (z[]) Arrays.copyOf(zVarArr, zVarArr.length);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ long A(j$.time.temporal.o oVar) {
        return AbstractC0035h.g(this, oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ Object G(j$.time.temporal.p pVar) {
        return AbstractC0035h.m(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        return temporal.d(getValue(), j$.time.temporal.a.ERA);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ boolean g(j$.time.temporal.o oVar) {
        return AbstractC0035h.i(this, oVar);
    }

    @Override // j$.time.chrono.n
    public final int getValue() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final LocalDate n() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final z p() {
        if (this == m()) {
            return null;
        }
        return s(this.a + 1);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final /* synthetic */ int r(j$.time.temporal.o oVar) {
        return AbstractC0035h.f(this, (j$.time.temporal.a) oVar);
    }

    public final String toString() {
        return this.c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (oVar == aVar) {
            return w.d.T(aVar);
        }
        return j$.time.temporal.k.d(this, oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(DataOutput dataOutput) {
        dataOutput.writeByte(this.a);
    }
}
