package j$.time;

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
public final class v implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    public static final /* synthetic */ int b = 0;
    private static final long serialVersionUID = -23038383694477807L;
    private final int a;

    static {
        j$.time.format.v vVar = new j$.time.format.v();
        vVar.p(j$.time.temporal.a.YEAR, 4, 10, G.EXCEEDS_PAD);
        vVar.x();
    }

    private v(int i) {
        this.a = i;
    }

    public static v d0(int i) {
        j$.time.temporal.a.YEAR.e0(i);
        return new v(i);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new s((byte) 11, this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long A(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            int i = u.a[((j$.time.temporal.a) oVar).ordinal()];
            int i2 = this.a;
            int i3 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (i2 < 1) {
                            i3 = 0;
                        }
                        return i3;
                    }
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                }
                return i2;
            }
            if (i2 < 1) {
                i2 = 1 - i2;
            }
            return i2;
        }
        return oVar.v(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object G(j$.time.temporal.p pVar) {
        if (pVar == j$.time.temporal.k.e()) {
            return j$.time.chrono.t.d;
        }
        if (pVar == j$.time.temporal.k.j()) {
            return ChronoUnit.YEARS;
        }
        return j$.time.temporal.k.c(this, pVar);
    }

    @Override // j$.time.temporal.l
    public final Temporal J(Temporal temporal) {
        if (AbstractC0035h.p(temporal).equals(j$.time.chrono.t.d)) {
            return temporal.d(this.a, j$.time.temporal.a.YEAR);
        }
        throw new RuntimeException("Adjustment only supported on ISO date-time");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.a - ((v) obj).a;
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: e0 */
    public final v e(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            int i = u.b[((ChronoUnit) temporalUnit).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                                return d(j$.nio.channels.c.h(A(aVar), j), aVar);
                            }
                            throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
                        }
                        return f0(j$.nio.channels.c.l(j, 1000));
                    }
                    return f0(j$.nio.channels.c.l(j, 100));
                }
                return f0(j$.nio.channels.c.l(j, 10));
            }
            return f0(j);
        }
        return (v) temporalUnit.r(this, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        if (this.a == ((v) obj).a) {
            return true;
        }
        return false;
    }

    @Override // j$.time.temporal.Temporal
    public final long f(Temporal temporal, TemporalUnit temporalUnit) {
        v d0;
        if (temporal instanceof v) {
            d0 = (v) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.t.d.equals(AbstractC0035h.p(temporal))) {
                    temporal = LocalDate.f0(temporal);
                }
                d0 = d0(temporal.r(j$.time.temporal.a.YEAR));
            } catch (c e) {
                throw new RuntimeException(f.d("Unable to obtain Year from TemporalAccessor: ", String.valueOf(temporal), " of type ", temporal.getClass().getName()), e);
            }
        }
        if (temporalUnit instanceof ChronoUnit) {
            long j = d0.a - this.a;
            int i = u.b[((ChronoUnit) temporalUnit).ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                                return d0.A(aVar) - A(aVar);
                            }
                            throw new RuntimeException("Unsupported unit: ".concat(String.valueOf(temporalUnit)));
                        }
                        return j / 1000;
                    }
                    return j / 100;
                }
                return j / 10;
            }
            return j;
        }
        return temporalUnit.o(this, d0);
    }

    public final v f0(long j) {
        if (j == 0) {
            return this;
        }
        return d0(j$.time.temporal.a.YEAR.d0(this.a + j));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            if (oVar == j$.time.temporal.a.YEAR || oVar == j$.time.temporal.a.YEAR_OF_ERA || oVar == j$.time.temporal.a.ERA) {
                return true;
            }
            return false;
        } else if (oVar != null && oVar.w(this)) {
            return true;
        } else {
            return false;
        }
    }

    @Override // j$.time.temporal.Temporal
    /* renamed from: g0 */
    public final v d(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
            aVar.e0(j);
            int i = u.a[aVar.ordinal()];
            int i2 = this.a;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (A(j$.time.temporal.a.ERA) == j) {
                            return this;
                        }
                        return d0(1 - i2);
                    }
                    throw new RuntimeException("Unsupported field: ".concat(String.valueOf(oVar)));
                }
                return d0((int) j);
            }
            if (i2 < 1) {
                j = 1 - j;
            }
            return d0((int) j);
        }
        return (v) oVar.A(this, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h0(DataOutput dataOutput) {
        dataOutput.writeInt(this.a);
    }

    public final int hashCode() {
        return this.a;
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
        return Integer.toString(this.a);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal v(LocalDate localDate) {
        localDate.getClass();
        return (v) AbstractC0035h.a(localDate, this);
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
