package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cme  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cme implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                lph lphVar = cmw.a;
                ((gsb) obj).b();
                return;
            case 1:
                ((ckc) obj).d();
                return;
            case 2:
                lph lphVar2 = cmw.a;
                ((ckc) obj).a(Optional.empty());
                return;
            case 3:
                ((clp) obj).a();
                return;
            case 4:
                ((ckc) obj).e();
                return;
            case Barcode.PRODUCT /* 5 */:
                ((clm) obj).a(3);
                return;
            case Barcode.SMS /* 6 */:
                ((clm) obj).a(2);
                return;
            default:
                ((clm) obj).a(1);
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
            default:
                return Consumer$CC.$default$andThen(this, consumer);
        }
    }
}
