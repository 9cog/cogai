package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cwo  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cwo implements Function {
    private final /* synthetic */ int a;

    @Override // java.util.function.Function
    /* renamed from: andThen */
    public final /* synthetic */ Function mo39andThen(Function function) {
        switch (this.a) {
            case 0:
                return Function$CC.$default$andThen(this, function);
            case 1:
                return Function$CC.$default$andThen(this, function);
            case 2:
                return Function$CC.$default$andThen(this, function);
            case 3:
                return Function$CC.$default$andThen(this, function);
            case 4:
                return Function$CC.$default$andThen(this, function);
            case Barcode.PRODUCT /* 5 */:
                return Function$CC.$default$andThen(this, function);
            case Barcode.SMS /* 6 */:
                return Function$CC.$default$andThen(this, function);
            default:
                return Function$CC.$default$andThen(this, function);
        }
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(((clx) obj).g());
            case 1:
                lph lphVar = cxb.a;
                return Integer.valueOf(((clx) obj).h());
            case 2:
                lph lphVar2 = cxb.a;
                return Integer.valueOf(((clx) obj).h());
            case 3:
                lph lphVar3 = cxb.a;
                ((clx) obj).r();
                return 0;
            case 4:
                lph lphVar4 = cxb.a;
                return Integer.valueOf(((clx) obj).g());
            case Barcode.PRODUCT /* 5 */:
                lph lphVar5 = cxb.a;
                ((clx) obj).r();
                return 0;
            case Barcode.SMS /* 6 */:
                return Boolean.valueOf(((clx) obj).q());
            default:
                return ((clx) obj).i();
        }
    }

    public final /* synthetic */ Function compose(Function function) {
        switch (this.a) {
            case 0:
                return Function$CC.$default$compose(this, function);
            case 1:
                return Function$CC.$default$compose(this, function);
            case 2:
                return Function$CC.$default$compose(this, function);
            case 3:
                return Function$CC.$default$compose(this, function);
            case 4:
                return Function$CC.$default$compose(this, function);
            case Barcode.PRODUCT /* 5 */:
                return Function$CC.$default$compose(this, function);
            case Barcode.SMS /* 6 */:
                return Function$CC.$default$compose(this, function);
            default:
                return Function$CC.$default$compose(this, function);
        }
    }
}
