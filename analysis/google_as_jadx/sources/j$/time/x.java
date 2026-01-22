package j$.time;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.chrono.AbstractC0035h;
import j$.time.format.G;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalUnit;
import j$.util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
/* loaded from: classes2.dex */
public final class x implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    public static final /* synthetic */ int c = 0;
    private static final long serialVersionUID = 4183400860270640070L;
    private final int a;
    private final int b;

    static {
        j$.time.format.v vVar = new j$.time.format.v();
        vVar.p(j$.time.temporal.a.YEAR, 4, 10, G.EXCEEDS_PAD);
        vVar.e('-');
        vVar.o(j$.time.temporal.a.MONTH_OF_YEAR, 2);
        vVar.x();
    }

    private x(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    private long d0() {
        return ((this.a * 12) + this.b) - 1;
    }

    public static x e0(int i, int i2) {
        j$.time.temporal.a.YEAR.e0(i);
        j$.time.temporal.a.MONTH_OF_YEAR.e0(i2);
        return new x(i, i2);
    }

    private x i0(int i, int i2) {
        if (this.a == i && this.b == i2) {
            return this;
        }
        return new x(i, i2);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 12, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = w.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    int i3 = this.a;
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                if (i3 < 1) {
                                    i2 = 0;
                                }
                                return i2;
                            }
                            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                        }
                        return i3;
                    }
                    if (i3 < 1) {
                        i3 = 1 - i3;
                    }
                    return i3;
                }
                return d0();
            }
            return this.b;
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.e()) {
            return j$.time.chrono.t.d;
        }
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.MONTHS;
        }
        return j$.time.temporal.k.c(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        if (AbstractC0035h.p(temporal).equals(j$.time.chrono.t.d)) {
            return temporal.d(d0(), j$.time.temporal.a.PROLEPTIC_MONTH);
        }
        throw new RuntimeException("Adjustment only supported on ISO date-time");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        x xVar = (x) obj;
        int i = this.a - xVar.a;
        if (i == 0) {
            return this.b - xVar.b;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.a == xVar.a && this.b == xVar.b) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        x e0;
        if (temporal instanceof x) {
            e0 = (x) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.t.d.equals(AbstractC0035h.p(temporal))) {
                    temporal = LocalDate.f0(temporal);
                }
                e0 = e0(temporal.r(j$.time.temporal.a.YEAR), temporal.r(j$.time.temporal.a.MONTH_OF_YEAR));
            } catch (c e) {
                throw new RuntimeException(f.d("Unable to obtain YearMonth from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long d0 = e0.d0() - d0();
            switch (w.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return d0;
                case 2:
                    return d0 / 12;
                case 3:
                    return d0 / 120;
                case 4:
                    return d0 / 1200;
                case Barcode.PRODUCT /* 5 */:
                    return d0 / 12000;
                case Barcode.SMS /* 6 */:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return e0.A(aVar) - A(aVar);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return temporalUnit.o(this, e0);
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: f0 */
    public final x e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (w.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return g0(j);
                case 2:
                    return h0(j);
                case 3:
                    return h0(j$.nio.channels.c.l(j, 10));
                case 4:
                    return h0(j$.nio.channels.c.l(j, 100));
                case Barcode.PRODUCT /* 5 */:
                    return h0(j$.nio.channels.c.l(j, 1000));
                case Barcode.SMS /* 6 */:
                    j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                    return d(j$.nio.channels.c.h(A(aVar), j), aVar);
                default:
                    throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
            }
        }
        return (x) temporalUnit.r(this, j);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.YEAR || oVar == j$.time.temporal.a.MONTH_OF_YEAR || oVar == j$.time.temporal.a.PROLEPTIC_MONTH || oVar == j$.time.temporal.a.YEAR_OF_ERA || oVar == j$.time.temporal.a.ERA) {
                return true;
            }
            return false;
        } else if (oVar != null && oVar.w(this)) {
            return true;
        } else {
            return false;
        }
    }

    public final x g0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.a * 12) + (this.b - 1) + j;
        long j3 = 12;
        return i0(j$.time.temporal.a.YEAR.d0(j$.nio.file.attribute.p.f(j2, j3)), ((int) j$.nio.file.attribute.p.g(j2, j3)) + 1);
    }

    public final x h0(long j) {
        if (j == 0) {
            return this;
        }
        return i0(j$.time.temporal.a.YEAR.d0(this.a + j), this.b);
    }

    public final int hashCode() {
        return (this.b << 27) ^ this.a;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: j0 */
    public final x d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            aVar.e0(j);
            int i = w.a[aVar.ordinal()];
            int i2 = this.a;
            if (i != 1) {
                if (i != 2) {
                    int i3 = this.b;
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                if (A(j$.time.temporal.a.ERA) == j) {
                                    return this;
                                }
                                int i4 = 1 - i2;
                                j$.time.temporal.a.YEAR.e0(i4);
                                return i0(i4, i3);
                            }
                            throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                        }
                        int i5 = (int) j;
                        j$.time.temporal.a.YEAR.e0(i5);
                        return i0(i5, i3);
                    }
                    if (i2 < 1) {
                        j = 1 - j;
                    }
                    int i6 = (int) j;
                    j$.time.temporal.a.YEAR.e0(i6);
                    return i0(i6, i3);
                }
                return g0(j - d0());
            }
            int i7 = (int) j;
            j$.time.temporal.a.MONTH_OF_YEAR.e0(i7);
            return i0(i2, i7);
        }
        return (x) oVar.A(this, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k0(DataOutput dataOutput) {
        dataOutput.writeInt(this.a);
        dataOutput.writeByte(this.b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal o(long j, ChronoUnit chronoUnit) {
        if (j == Long.MIN_VALUE) {
            return e(Long.MAX_VALUE, chronoUnit).e(1L, chronoUnit);
        }
        return e(-j, chronoUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int r(j$.time.temporal.o oVar) {
        return w(oVar).a(A(oVar), oVar);
    }

    public final String toString() {
        String str;
        int i = this.a;
        int abs = Math.abs(i);
        StringBuilder sb = new StringBuilder(9);
        if (abs < 1000) {
            if (i < 0) {
                sb.append(i - 10000);
                sb.deleteCharAt(1);
            } else {
                sb.append(i + 10000);
                sb.deleteCharAt(0);
            }
        } else {
            sb.append(i);
        }
        int i2 = this.b;
        if (i2 < 10) {
            str = "-0";
        } else {
            str = "-";
        }
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        localDate.getClass();
        return (x) AbstractC0035h.a(localDate, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.r w(j$.time.temporal.o oVar) {
        long j;
        if (oVar == j$.time.temporal.a.YEAR_OF_ERA) {
            if (this.a <= 0) {
                j = 1000000000;
            } else {
                j = 999999999;
            }
            return j$.time.temporal.r.j(1L, j);
        }
        return j$.time.temporal.k.d(this, oVar);
    }
}
