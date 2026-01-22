package j$.time.temporal;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
/* loaded from: classes2.dex */
public final /* synthetic */ class n implements p, l {
    public final /* synthetic */ int a;

    public /* synthetic */ n(int i) {
        this.a = i;
    }

    @Override // j$.time.temporal.l
    public Temporal J(Temporal temporal) {
        a aVar = a.DAY_OF_MONTH;
        return temporal.d(temporal.w(aVar).d(), aVar);
    }

    @Override // j$.time.temporal.p
    public Object h(TemporalAccessor temporalAccessor) {
        switch (this.a) {
            case 1:
                return (ZoneId) temporalAccessor.G(k.a);
            case 2:
                return (j$.time.chrono.m) temporalAccessor.G(k.b);
            case 3:
                return (TemporalUnit) temporalAccessor.G(k.c);
            case 4:
                a aVar = a.OFFSET_SECONDS;
                if (temporalAccessor.g(aVar)) {
                    return ZoneOffset.o0(temporalAccessor.r(aVar));
                }
                return null;
            case Barcode.PRODUCT /* 5 */:
                ZoneId zoneId = (ZoneId) temporalAccessor.G(k.a);
                if (zoneId == null) {
                    return (ZoneId) temporalAccessor.G(k.d);
                }
                return zoneId;
            case Barcode.SMS /* 6 */:
                a aVar2 = a.EPOCH_DAY;
                if (temporalAccessor.g(aVar2)) {
                    return LocalDate.p0(temporalAccessor.A(aVar2));
                }
                return null;
            default:
                a aVar3 = a.NANO_OF_DAY;
                if (temporalAccessor.g(aVar3)) {
                    return LocalTime.m0(temporalAccessor.A(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "ZoneId";
            case 2:
                return "Chronology";
            case 3:
                return "Precision";
            case 4:
                return "ZoneOffset";
            case Barcode.PRODUCT /* 5 */:
                return "Zone";
            case Barcode.SMS /* 6 */:
                return "LocalDate";
            case Barcode.TEXT /* 7 */:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
