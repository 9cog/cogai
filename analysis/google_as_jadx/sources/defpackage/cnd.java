package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cnd  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cnd implements Consumer {
    private final /* synthetic */ int a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((clp) obj).a();
                return;
            case 1:
                ((clw) obj).a();
                return;
            case 2:
                ((dzk) obj).c();
                return;
            case 3:
                ((clm) obj).a(2);
                return;
            case 4:
                ((clm) obj).a(2);
                return;
            case Barcode.PRODUCT /* 5 */:
                ((clw) obj).f();
                return;
            case Barcode.SMS /* 6 */:
                ((clw) obj).i();
                return;
            default:
                ((clw) obj).g();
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
