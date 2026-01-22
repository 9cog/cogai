package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.barhopper.BarhopperV2;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: geb  reason: default package */
/* loaded from: classes.dex */
public final class geb implements gdy {
    private static final lph a = flx.a;
    private final hdy b;
    private final hdy c;
    private BarhopperV2 d;
    private boolean e;

    public geb(hdy hdyVar, hdy hdyVar2) {
        this.b = hdyVar;
        this.c = hdyVar2;
    }

    private final void d() {
        if (this.d == null) {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl", "createBarHopperIfNecessary", 81, "BarcodeReaderImpl.java")).s("Loading Barhopper.");
            BarhopperV2 barhopperV2 = new BarhopperV2();
            this.d = barhopperV2;
            barhopperV2.create();
        }
    }

    private final void e() {
        BarhopperV2 barhopperV2 = this.d;
        if (barhopperV2 != null) {
            barhopperV2.close();
            this.d = null;
        }
    }

    private final boolean f() {
        if (((fte) this.c.f()).a && ((fte) this.c.f()).l) {
            return false;
        }
        return ((gem) this.b.f()).h;
    }

    @Override // defpackage.gdy
    public final synchronized lgq a(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (!this.e) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl", "process", 44, "BarcodeReaderImpl.java")).s("--BarcodeReaderImpl#process: Engine is not initialized.");
            int i = lgq.d;
            return lmc.a;
        }
        d();
        Barcode[] recognize = this.d.recognize(bitmap, recognitionOptions);
        if (f()) {
            e();
        }
        if (recognize == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl", "process", 57, "BarcodeReaderImpl.java")).s("--BarcodeReaderImpl#process: Invalid input for barcode reader.");
            int i2 = lgq.d;
            return lmc.a;
        }
        Stream map = DesugarArrays.stream(recognize).map(new Function() { // from class: gea
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i3;
                Point[] pointArr;
                Barcode.FlightSegment[] flightSegmentArr;
                Barcode barcode = (Barcode) obj;
                mns createBuilder = mlu.a.createBuilder();
                int i4 = barcode.format;
                int i5 = 10;
                if (i4 != 1) {
                    if (i4 != 2) {
                        switch (i4) {
                            case 4:
                                i3 = 4;
                                break;
                            case 8:
                                i3 = 5;
                                break;
                            case 16:
                                i3 = 6;
                                break;
                            case 32:
                                i3 = 7;
                                break;
                            case 64:
                                i3 = 8;
                                break;
                            case 128:
                                i3 = 9;
                                break;
                            case 256:
                                i3 = 10;
                                break;
                            case 512:
                                i3 = 11;
                                break;
                            case 1024:
                                i3 = 12;
                                break;
                            case 2048:
                                i3 = 13;
                                break;
                            case 4096:
                                i3 = 14;
                                break;
                            default:
                                throw new IllegalArgumentException(a.ak(i4, "Unknown barcode format: "));
                        }
                    } else {
                        i3 = 3;
                    }
                } else {
                    i3 = 2;
                }
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mlu mluVar = (mlu) createBuilder.b;
                mluVar.c = i3 - 1;
                mluVar.b |= 1;
                mmy q = mmy.q(barcode.rawValue.getBytes());
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar = createBuilder.b;
                mlu mluVar2 = (mlu) mnzVar;
                mluVar2.b |= 2;
                mluVar2.d = q;
                String str = barcode.displayValue;
                if (!mnzVar.isMutable()) {
                    createBuilder.o();
                }
                mnz mnzVar2 = createBuilder.b;
                mlu mluVar3 = (mlu) mnzVar2;
                str.getClass();
                mluVar3.b |= 4;
                mluVar3.e = str;
                int i6 = barcode.valueFormat;
                switch (i6) {
                    case 1:
                        i5 = 2;
                        break;
                    case 2:
                        i5 = 3;
                        break;
                    case 3:
                        i5 = 4;
                        break;
                    case 4:
                        i5 = 5;
                        break;
                    case Barcode.PRODUCT /* 5 */:
                        i5 = 6;
                        break;
                    case Barcode.SMS /* 6 */:
                        i5 = 7;
                        break;
                    case Barcode.TEXT /* 7 */:
                        i5 = 8;
                        break;
                    case 8:
                        i5 = 9;
                        break;
                    case Barcode.WIFI /* 9 */:
                        break;
                    case Barcode.GEO /* 10 */:
                        i5 = 11;
                        break;
                    case Barcode.CALENDAR_EVENT /* 11 */:
                        i5 = 12;
                        break;
                    case Barcode.DRIVER_LICENSE /* 12 */:
                        i5 = 13;
                        break;
                    case Barcode.BOARDING_PASS /* 13 */:
                        i5 = 14;
                        break;
                    default:
                        throw new IllegalArgumentException(a.ak(i6, "Unknown value format: "));
                }
                if (!mnzVar2.isMutable()) {
                    createBuilder.o();
                }
                mlu mluVar4 = (mlu) createBuilder.b;
                mluVar4.f = i5 - 1;
                mluVar4.b |= 16;
                for (Point point : barcode.cornerPoints) {
                    mns createBuilder2 = mlz.a.createBuilder();
                    int i7 = point.x;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mlz mlzVar = (mlz) createBuilder2.b;
                    mlzVar.b |= 1;
                    mlzVar.c = i7;
                    int i8 = point.y;
                    if (!createBuilder2.b.isMutable()) {
                        createBuilder2.o();
                    }
                    mlz mlzVar2 = (mlz) createBuilder2.b;
                    mlzVar2.b |= 2;
                    mlzVar2.d = i8;
                    mlz mlzVar3 = (mlz) createBuilder2.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mlu mluVar5 = (mlu) createBuilder.b;
                    mlzVar3.getClass();
                    moo mooVar = mluVar5.h;
                    if (!mooVar.c()) {
                        mluVar5.h = mnz.mutableCopy(mooVar);
                    }
                    mluVar5.h.add(mlzVar3);
                }
                Barcode.BoardingPass boardingPass = barcode.boardingPass;
                if (boardingPass != null) {
                    mns createBuilder3 = mlw.a.createBuilder();
                    String str2 = boardingPass.passengerName;
                    if (!createBuilder3.b.isMutable()) {
                        createBuilder3.o();
                    }
                    mlw mlwVar = (mlw) createBuilder3.b;
                    str2.getClass();
                    mlwVar.b |= 1;
                    mlwVar.c = str2;
                    for (Barcode.FlightSegment flightSegment : boardingPass.flightSegment) {
                        mns createBuilder4 = mlx.a.createBuilder();
                        String str3 = flightSegment.pnrCode;
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar3 = createBuilder4.b;
                        mlx mlxVar = (mlx) mnzVar3;
                        str3.getClass();
                        mlxVar.b |= 1;
                        mlxVar.c = str3;
                        String str4 = flightSegment.origin;
                        if (!mnzVar3.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar4 = createBuilder4.b;
                        mlx mlxVar2 = (mlx) mnzVar4;
                        str4.getClass();
                        mlxVar2.b |= 2;
                        mlxVar2.d = str4;
                        String str5 = flightSegment.destination;
                        if (!mnzVar4.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar5 = createBuilder4.b;
                        mlx mlxVar3 = (mlx) mnzVar5;
                        str5.getClass();
                        mlxVar3.b |= 4;
                        mlxVar3.e = str5;
                        String str6 = flightSegment.carrier;
                        if (!mnzVar5.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar6 = createBuilder4.b;
                        mlx mlxVar4 = (mlx) mnzVar6;
                        str6.getClass();
                        mlxVar4.b |= 8;
                        mlxVar4.f = str6;
                        String str7 = flightSegment.flightNumber;
                        if (!mnzVar6.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar7 = createBuilder4.b;
                        mlx mlxVar5 = (mlx) mnzVar7;
                        str7.getClass();
                        mlxVar5.b |= 16;
                        mlxVar5.g = str7;
                        String str8 = flightSegment.dateOfFlightJulian;
                        if (!mnzVar7.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar8 = createBuilder4.b;
                        mlx mlxVar6 = (mlx) mnzVar8;
                        str8.getClass();
                        mlxVar6.b |= 32;
                        mlxVar6.h = str8;
                        String str9 = flightSegment.compartmentCode;
                        if (!mnzVar8.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar9 = createBuilder4.b;
                        mlx mlxVar7 = (mlx) mnzVar9;
                        str9.getClass();
                        mlxVar7.b |= 64;
                        mlxVar7.i = str9;
                        String str10 = flightSegment.seatNumber;
                        if (!mnzVar9.isMutable()) {
                            createBuilder4.o();
                        }
                        mnz mnzVar10 = createBuilder4.b;
                        mlx mlxVar8 = (mlx) mnzVar10;
                        str10.getClass();
                        mlxVar8.b |= 128;
                        mlxVar8.j = str10;
                        String str11 = flightSegment.selecteeIndicator;
                        if (!mnzVar10.isMutable()) {
                            createBuilder4.o();
                        }
                        mlx mlxVar9 = (mlx) createBuilder4.b;
                        str11.getClass();
                        mlxVar9.b |= 256;
                        mlxVar9.k = str11;
                        mlx mlxVar10 = (mlx) createBuilder4.m();
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        mlw mlwVar2 = (mlw) createBuilder3.b;
                        mlxVar10.getClass();
                        moo mooVar2 = mlwVar2.d;
                        if (!mooVar2.c()) {
                            mlwVar2.d = mnz.mutableCopy(mooVar2);
                        }
                        mlwVar2.d.add(mlxVar10);
                    }
                    mlw mlwVar3 = (mlw) createBuilder3.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mlu mluVar6 = (mlu) createBuilder.b;
                    mlwVar3.getClass();
                    mluVar6.g = mlwVar3;
                    mluVar6.b |= 16384;
                }
                return (mlu) createBuilder.m();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i3 = lgq.d;
        return (lgq) map.collect(led.a);
    }

    public final synchronized void b() {
        this.e = true;
        if (!f()) {
            d();
        } else {
            ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/screenshot/barcode/impl/BarcodeReaderImpl", "initialize", 74, "BarcodeReaderImpl.java")).s("Skip loading Barhopper in BarcodeReaderImpl#initialize()");
        }
    }

    public final synchronized void c() {
        this.e = false;
        e();
    }
}
