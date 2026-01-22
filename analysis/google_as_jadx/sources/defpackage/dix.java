package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: dix  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dix implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((cpa) obj).a();
                return;
            case 1:
                ((cxc) obj).m();
                return;
            case 2:
                ((cpa) obj).b();
                return;
            case 3:
                ((dme) obj).f();
                return;
            case 4:
                ((dme) obj).d();
                return;
            case Barcode.PRODUCT /* 5 */:
                ((dme) obj).e();
                return;
            case Barcode.SMS /* 6 */:
                ((cxc) obj).e();
                return;
            case Barcode.TEXT /* 7 */:
                ((cxc) obj).h();
                return;
            default:
                ((dme) obj).g();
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
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }
}
