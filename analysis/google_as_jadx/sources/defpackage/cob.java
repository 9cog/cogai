package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cob  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cob implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((cnt) obj).m();
                return;
            case 1:
                ((cnt) obj).q();
                return;
            case 2:
                ((cnt) obj).n();
                return;
            case 3:
                ((cnt) obj).y();
                return;
            case 4:
                ((cnt) obj).A();
                return;
            case Barcode.PRODUCT /* 5 */:
                ((cnt) obj).s();
                return;
            case Barcode.SMS /* 6 */:
                ((cnt) obj).t();
                return;
            case Barcode.TEXT /* 7 */:
                ((cnt) obj).a();
                return;
            case 8:
                ((cnt) obj).z();
                return;
            case Barcode.WIFI /* 9 */:
                ((cnt) obj).v();
                return;
            case Barcode.GEO /* 10 */:
                ((cnt) obj).e();
                return;
            case Barcode.CALENDAR_EVENT /* 11 */:
                ((cnt) obj).d();
                return;
            case Barcode.DRIVER_LICENSE /* 12 */:
                ((cnt) obj).l();
                return;
            case Barcode.BOARDING_PASS /* 13 */:
                ((cnt) obj).f();
                return;
            case 14:
                ((cnt) obj).o();
                return;
            case 15:
                ((cnt) obj).i();
                return;
            case 16:
                ((cnt) obj).g();
                return;
            default:
                ((cnt) obj).p();
                return;
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        switch (this.a) {
            case 0:
                return Consumer$CC.$default$andThen(this, consumer);
            case 1:
                return Consumer$CC.$default$andThen(this, consumer);
            case 2:
                return Consumer$CC.$default$andThen(this, consumer);
            case 3:
                return Consumer$CC.$default$andThen(this, consumer);
            case 4:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.PRODUCT /* 5 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.SMS /* 6 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.TEXT /* 7 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case 8:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.WIFI /* 9 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.GEO /* 10 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case Barcode.BOARDING_PASS /* 13 */:
                return Consumer$CC.$default$andThen(this, consumer);
            case 14:
                return Consumer$CC.$default$andThen(this, consumer);
            case 15:
                return Consumer$CC.$default$andThen(this, consumer);
            case 16:
                return Consumer$CC.$default$andThen(this, consumer);
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }
}
